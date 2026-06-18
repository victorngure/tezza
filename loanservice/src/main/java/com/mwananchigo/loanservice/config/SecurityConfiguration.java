package com.mwananchigo.loanservice.config;

import com.mwananchigo.loanservice.security.AuthTokenFilter;
import com.mwananchigo.loanservice.security.JwtUtil;
import com.mwananchigo.loanservice.security.UserDetailsServiceImpl;
import com.mwananchigo.loanservice.shared.exceptions.DeniedAccessHandler;
import com.mwananchigo.loanservice.shared.exceptions.UnauthorizedHandler;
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
    private final DeniedAccessHandler deniedAccessHandler;
    private final UnauthorizedHandler unauthorizedHandler;

    @Bean
    public AuthTokenFilter authTokenFilter() {
        return new AuthTokenFilter(jwtUtil, userDetailsService);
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
                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/activate").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/loan-applications/claim-disbursement").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/otp").permitAll()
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
                .addFilterBefore(authTokenFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
