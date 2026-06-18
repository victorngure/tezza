package com.tezza.userservice.security;

import com.tezza.userservice.service.UserDetailsServiceImpl;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class AuthTokenFilter extends OncePerRequestFilter {
    private static final Logger LOG = LoggerFactory.getLogger(AuthTokenFilter.class);

    private final JwtUtil jwtUtil;
    private final UserDetailsServiceImpl userDetailsServiceImpl;

    public AuthTokenFilter(JwtUtil jwtUtil, UserDetailsServiceImpl userDetailsServiceImpl) {
        this.jwtUtil = jwtUtil;
        this.userDetailsServiceImpl = userDetailsServiceImpl;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
                FilterChain filterChain) throws ServletException, IOException {
        try {
            String jwt = parseJwt(request);
            String requestURI = request.getRequestURI();

            if (jwt != null) {
                String tokenType = jwtUtil.getTokenType(jwt);
                String username = jwtUtil.extractUsername(jwt);

                UserDetails userDetails = userDetailsServiceImpl.loadUserByUsername(username);

                if ("TOTP_CHALLENGE".equals(tokenType)) {
                    if ("/api/auth/totp/verify".equals(requestURI) && jwtUtil.validateToken(jwt, userDetails)) {
                        setSecurityContextUser(jwt, request);
                    }
                } else if (requestURI.equals("/api/users/change-password")) {
                    if (jwtUtil.validateToken(jwt, userDetails)) {
                        setTempSecurityContextUser(jwt, request);
                    }
                } else if (jwtUtil.validateToken(jwt, userDetails)) {
                    setSecurityContextUser(jwt, request);
                }
            }
        } catch (JwtException e) {
            logger.error("Cannot set user authentication: {}", e);
        }

        filterChain.doFilter(request, response);
    }

    private void setTempSecurityContextUser(String jwt, HttpServletRequest request) {
        String username = jwtUtil.extractUsername(jwt);
        UserDetails userDetails = userDetailsServiceImpl.loadUserByUsername(username);

        if (userDetails != null) {
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        else {
            logger.error("AuthTokenFilter::doFilterInternal::userDetails is null");
        }
    }

    private void setSecurityContextUser(String jwt, HttpServletRequest request) {
        String username = jwtUtil.extractUsername(jwt);
        UserDetails userDetails = null;

        try {
            userDetails = userDetailsServiceImpl.loadUserByUsername(username);
        } catch (UsernameNotFoundException e) {
            logger.error("Could not authenticate using systemUserDetailsServiceImpl", e);
        }

        if (userDetails == null) {
            userDetails = userDetailsServiceImpl.loadUserByUsername(username);
        }

        if (userDetails != null) {
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
    }

    private String parseJwt(HttpServletRequest request) {
        String headerAuth = request.getHeader("Authorization");

        if (StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7);
        }

        return null;
    }
}
