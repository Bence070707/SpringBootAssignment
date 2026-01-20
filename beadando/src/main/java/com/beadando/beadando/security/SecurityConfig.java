package com.beadando.beadando.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/showmyloginpage", "/register").anonymous()
                        .requestMatchers("/editcar").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers("/managecars").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers("/addcar").hasRole("ADMIN")
                        .requestMatchers("/deletecar").hasRole("ADMIN")
                        .anyRequest().authenticated())

                .formLogin(form -> form
                        .loginPage("/showmyloginpage")
                        .loginProcessingUrl("/authenticateduser")
                        .defaultSuccessUrl("/?login=success", true)
                        .failureUrl("/showmyloginpage?login=failed")
                        .permitAll())

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/showmyloginpage?logout=success"))
                .build();
    }

}
