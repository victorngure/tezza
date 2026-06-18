package com.tezza.gatewayservice.saga.gatewayservice.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return UserDetailsImpl.build(username);
    }

    public UserDetails loadUserByUsername(String username, String jwt) {
        UserDetails userDetails = loadUserByUsername(username);
        userDetails = loadUserAuthorities(userDetails, jwt);
        return userDetails;
    }

    private UserDetails loadUserAuthorities(UserDetails userDetails, String jwt) {

        //TODO: extract authorities from jwt token
        Collection<? extends GrantedAuthority> currentAuthorities = userDetails.getAuthorities();
        List<GrantedAuthority> updatedAuthorities = new ArrayList<>(currentAuthorities != null ? currentAuthorities : new ArrayList<>());
        updatedAuthorities.addAll(new ArrayList<>());

        return new UserDetailsImpl(userDetails.getUsername(), jwt, updatedAuthorities);
    }
}
