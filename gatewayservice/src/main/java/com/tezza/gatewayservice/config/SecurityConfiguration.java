package com.tezza.gatewayservice.config;

import com.tezza.gatewayservice.security.AuthTokenFilter;
import com.tezza.gatewayservice.security.ClientVerificationFilter;
import com.tezza.gatewayservice.security.JwtUtil;
import com.tezza.gatewayservice.security.TokenVerificationService;
import com.tezza.gatewayservice.saga.gatewayservice.service.UserDetailsServiceImpl;
import com.tezza.gatewayservice.shared.exceptions.DeniedAccessHandler;
import com.tezza.gatewayservice.shared.exceptions.UnauthorizedHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfiguration {
    private final JwtUtil jwtUtil;
    private final CorsConfig corsConfigurationSource;
    private final RequestCachingFilter requestCachingFilter;
    private final UserDetailsServiceImpl userDetailsService;
    private final TokenVerificationService tokenVerificationService;
    private final ClientVerificationFilter clientVerificationFilter;
    private final DeniedAccessHandler deniedAccessHandler;
    private final UnauthorizedHandler unauthorizedHandler;

    @Bean
    public AuthTokenFilter authTokenFilter() {
        return new AuthTokenFilter(jwtUtil, userDetailsService, tokenVerificationService);
    }

    @Bean
    public CorsFilter corsFilter() {
        return new CorsFilter(corsConfigurationSource);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/auth").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/admin").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/activate").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/ussd").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/ussd/test").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding/validate").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/otp").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/b2c-transactions/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/c2b-transactions").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/c2b-transactions/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/account-balance-requests/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password/verify-otp").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password/complete").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/user-security-questions/reset").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/user-security-questions/configured-for-reset").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/user-security-questions/validate-for-reset").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/leads").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/messages/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/init").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint(unauthorizedHandler)
                        .accessDeniedHandler(deniedAccessHandler)
                )
                .addFilterBefore(requestCachingFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(corsFilter(), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(clientVerificationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(authTokenFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
