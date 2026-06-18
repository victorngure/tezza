package com.tezza.gatewayservice.network;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tezza.gatewayservice.shared.exceptions.HttpRequestException;
import com.tezza.gatewayservice.shared.utils.RestHeader;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class HttpUtility {
    private static final Logger log = LoggerFactory.getLogger(HttpUtility.class);

    public static final HttpStatus HTTP_ERROR = HttpStatus.BAD_REQUEST;

    private WebClient webClient;

    public HttpUtility(WebClient webClient) {
        this.webClient = webClient;
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    @Retry(name = "default")
    public <T> T sendSyncGetRequest(String baseUrl, Map<String, Object> queryParams, Class<T> responseType) {
        String url = buildUrl(baseUrl, queryParams);
        return executeSync(webClient.get().uri(url), responseType, null);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureAsync")
    @Retry(name = "default")
    public <T> Mono<T> sendAsyncGetRequest(String baseUrl, Map<String, Object> queryParams, Class<T> responseType) {
        String url = buildUrl(baseUrl, queryParams);
        return executeAsync(webClient.get().uri(url), responseType);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    //@Retry(name = "default")
    public <T> T sendSyncPostRequest(String url, Object body, Class<T> responseType) {
        return executeSync(webClient.post().uri(url).bodyValue(body), responseType, null);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    public <T> T sendSyncPostRequest(String url, Object body, Class<T> responseType, Map<String, String> headers) {
        return executeSync(
                webClient.post()
                        .uri(url)
                        .bodyValue(body),
                responseType,
                headers
        );
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureAsync")
    @Retry(name = "default")
    public <T> Mono<T> sendAsyncPostRequest(String url, Object body, Class<T> responseType) {
        return executeAsync(webClient.post().uri(url).bodyValue(body), responseType);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    @Retry(name = "default")
    public <T> T sendSyncPutRequest(String url, Object body, Class<T> responseType) {
        return executeSync(webClient.put().uri(url).bodyValue(body), responseType, null);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureAsync")
    @Retry(name = "default")
    public <T> Mono<T> sendAsyncPutRequest(String url, Object body, Class<T> responseType) {
        return executeAsync(webClient.put().uri(url).bodyValue(body), responseType);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    @Retry(name = "default")
    public <T> T sendSyncPatchRequest(String url, Object body, Class<T> responseType) {
        return executeSync(webClient.patch().uri(url).bodyValue(body), responseType, null);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureAsync")
    @Retry(name = "default")
    public <T> Mono<T> sendAsyncPatchRequest(String url, Object body, Class<T> responseType) {
        return executeAsync(webClient.patch().uri(url).bodyValue(body), responseType);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureSync")
    @Retry(name = "default")
    public <T> T sendSyncDeleteRequest(String url, Class<T> responseType) {
        return executeSync(webClient.delete().uri(url), responseType, null);
    }

    @CircuitBreaker(name = "default", fallbackMethod = "handleFailureAsync")
    @Retry(name = "default")
    public <T> Mono<T> sendAsyncDeleteRequest(String url, Class<T> responseType) {
        return executeAsync(webClient.delete().uri(url), responseType);
    }

    private <T> T executeSync(WebClient.RequestHeadersSpec<?> requestSpec, Class<T> responseType, Map<String, String> headers) {
        try {
            WebClient.RequestHeadersSpec<?> specWithAuth = applyAuthHeader(requestSpec);

            if (headers != null && !headers.isEmpty()) {
                specWithAuth = specWithAuth.headers(httpHeaders -> headers.forEach(httpHeaders::set));
            }

            String responseBody = specWithAuth
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            log.info("Response Body: {}", responseBody);

            if (responseType.equals(String.class)) {
                return responseType.cast(responseBody);
            }

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(responseBody, responseType);

        } catch (WebClientResponseException e) {
            log.error("Remote error: status={}, body={}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new HttpRequestException(HttpStatus.valueOf(e.getRawStatusCode()), e.getResponseBodyAsString());

        } catch (ResourceAccessException e) {
            throw new HttpRequestException(HttpStatus.SERVICE_UNAVAILABLE,
                    "{\"responseCode\":503,\"status\":\"error\",\"message\":\"Service unavailable\",\"data\":null}");

        } catch (Exception e) {
            throw new HttpRequestException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "{\"responseCode\":500,\"status\":\"error\",\"message\":\"Unexpected error\",\"data\":null}");
        }
    }

    private <T> Mono<T> executeAsync(WebClient.RequestHeadersSpec<?> requestSpec, Class<T> responseType) {
        return applyAuthHeader(requestSpec)
                .retrieve()
                .bodyToMono(responseType)
                .onErrorResume(e -> {
                    if (e instanceof WebClientResponseException wce) {
                        return Mono.error(new HttpRequestException(resolveHttpStatus(wce), wce.getResponseBodyAsString()));
                    }
                    if (e instanceof ResourceAccessException rae) {
                        return Mono.error(new HttpRequestException(HttpStatus.SERVICE_UNAVAILABLE, "Service unavailable: " + rae.getMessage()));
                    }
                    return Mono.error(new HttpRequestException(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error: " + e.getMessage()));
                });
    }

    private WebClient.RequestHeadersSpec<?> applyAuthHeader(WebClient.RequestHeadersSpec<?> spec) {
        String token = SecurityUtils.getCurrentUserJWT().orElse("");
        log.info("Applying Auth Header with token");

        return (token != null && !token.equals(""))
                ? spec.header(RestHeader.AUTHORIZATION_HEADER, RestHeader.BEARER + token)
                : spec;
    }

    private String buildUrl(String baseUrl, Map<String, Object> queryParams) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl);
        if (queryParams != null) {
            queryParams.forEach((key, value) -> {
                if (value != null) {
                    builder.queryParam(key, value);
                }
            });
        }
        return builder.toUriString();
    }

    private static HttpStatus resolveHttpStatus(WebClientResponseException e) {
        return HttpStatus.resolve(e.getStatusCode().value()) != null
                ? HttpStatus.valueOf(e.getStatusCode().value())
                : HttpStatus.INTERNAL_SERVER_ERROR;
    }

    private static HttpStatus resolveHttpStatus(HttpRequestException e) {
        return e.getStatus() != null ? e.getStatus() : HttpStatus.INTERNAL_SERVER_ERROR;
    }

    // ----------- Resilience Fallbacks -------------

    private <T> T handleFailureSync(String url, Object body, Class<T> responseType, Throwable t) {
        log.warn("Fallback Sync: {}, {}, {}", url, responseType, t.getMessage());
        throw createHttpRequestException(t);
    }

    private <T> Mono<T> handleFailureAsync(String url, Object body, Class<T> responseType, Throwable t) {
        log.warn("Fallback Async: {}, {}, {}", url, responseType, t.getMessage());
        return Mono.error(createHttpRequestException(t));
    }

    private <T> T handleFailureSync(String url, Map<String,Object> qp, Class<T> responseType, Throwable t) {
        log.warn("Fallback Sync GET: {}, {}, {}", url, responseType, t.getMessage());
        throw createHttpRequestException(t);
    }

    private <T> Mono<T> handleFailureAsync(String url, Map<String,Object> qp, Class<T> responseType, Throwable t) {
        log.warn("Fallback Async GET: {}, {}, {}", url, responseType, t.getMessage());
        return Mono.error(createHttpRequestException(t));
    }

    private HttpRequestException createHttpRequestException(Throwable t) {
        if (t instanceof WebClientResponseException wce) return new HttpRequestException(resolveHttpStatus(wce), wce.getResponseBodyAsString());
        if (t instanceof ResourceAccessException rae) return new HttpRequestException(HttpStatus.SERVICE_UNAVAILABLE, rae.getMessage());
        if (t instanceof HttpRequestException hre) return new HttpRequestException(resolveHttpStatus(hre), hre.getMessage());
        return new HttpRequestException(HttpStatus.INTERNAL_SERVER_ERROR, t.getMessage());
    }
}
