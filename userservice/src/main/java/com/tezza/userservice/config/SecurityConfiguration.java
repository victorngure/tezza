package com.tezza.userservice.config;

import com.tezza.userservice.security.AuthEntryPointJwt;
import com.tezza.userservice.security.AuthTokenFilter;
import com.tezza.userservice.security.DeniedAccessHandler;
import com.tezza.userservice.security.JwtUtil;
import com.tezza.userservice.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
    private final JwtUtil jwtUtil;
    private final CorsConfig corsConfigurationSource;
    private final RequestCachingFilter requestCachingFilter;
    private final UserDetailsServiceImpl userDetailsService;
    private final AuthEntryPointJwt unauthorizedHandler;
    private final DeniedAccessHandler deniedAccessHandler;

    public SecurityConfiguration(
            CorsConfig corsConfigurationSource,
            RequestCachingFilter requestCachingFilter,
            UserDetailsServiceImpl userDetailsService,
            AuthEntryPointJwt unauthorizedHandler,
            DeniedAccessHandler deniedAccessHandler,
            JwtUtil jwtUtil) {
        this.corsConfigurationSource = corsConfigurationSource;
        this.requestCachingFilter = requestCachingFilter;
        this.userDetailsService = userDetailsService;
        this.unauthorizedHandler = unauthorizedHandler;
        this.deniedAccessHandler = deniedAccessHandler;
        this.jwtUtil = jwtUtil;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthTokenFilter authTokenFilter() {
        return new AuthTokenFilter(
                jwtUtil,
                userDetailsService
        );
    }

    @Bean
    public CorsFilter corsFilter() {
        return new CorsFilter(corsConfigurationSource);
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new org.springframework.security.authentication.ProviderManager(authenticationProvider());
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/auth").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/admin").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/activate").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/onboarding/validate").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/otp").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password/verify-otp").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/user-security-questions/reset").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/reset-password/complete").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/user-security-questions/configured-for-reset").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/user-security-questions/validate-for-reset").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/token-introspect").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/leads").permitAll()
                        .requestMatchers(HttpMethod.GET, "/swagger-ui/**").permitAll()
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
