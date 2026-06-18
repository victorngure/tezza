package com.mwananchigo.communicationservice.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;

@Component
public class RequestCachingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        if (request instanceof ContentCachingRequestWrapper || shouldNotWrap(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request);
        filterChain.doFilter(wrappedRequest, response);
    }

    private boolean shouldNotWrap(HttpServletRequest request) {
        String contentType = request.getContentType();

        if (contentType == null) {
            return false;
        }

        String normalized = contentType.toLowerCase();
        return normalized.startsWith("multipart/")
                || normalized.startsWith("application/octet-stream")
                || normalized.startsWith("image/")
                || normalized.startsWith("video/")
                || normalized.startsWith("audio/");
    }
}
