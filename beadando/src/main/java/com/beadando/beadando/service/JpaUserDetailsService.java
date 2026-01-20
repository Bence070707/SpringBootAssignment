package com.beadando.beadando.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.beadando.beadando.dao.UserRepository;
import com.beadando.beadando.entity.AppUser;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    private final UserRepository repo;

    


    public JpaUserDetailsService(UserRepository repo) {
        this.repo = repo;
    }




    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser u = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        

        var authorities = u.getRoles().stream()
        .map(r -> new SimpleGrantedAuthority("ROLE_" + r.name()))
        .toList();
        
        return org.springframework.security.core.userdetails.User
        .withUsername(u.getUsername())
        .password(u.getPassword())
        .authorities(authorities)
        .build();
    }
    
}
