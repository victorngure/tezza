package com.mwananchigo.dispatcher.config;

import com.mwananchigo.dispatcher.security.AuthTokenFilter;
import com.mwananchigo.dispatcher.security.JwtUtil;
import com.mwananchigo.dispatcher.security.UserDetailsServiceImpl;
import com.mwananchigo.dispatcher.shared.exceptions.DeniedAccessHandler;
import com.mwananchigo.dispatcher.shared.exceptions.UnauthorizedHandler;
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
                        .requestMatchers(HttpMethod.GET, "/api/register-url").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/b2c-transactions").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/b2c-transactions/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/c2b-transactions").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/c2b-transactions/results").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/account-balance-requests/results").permitAll()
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
