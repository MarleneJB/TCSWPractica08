/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.TCSWPractica08;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import static org.uv.TCSWPractica08.SecurityConfig.passwordEncoder;

/**
 *
 * @author meli
 */
public class CustomUserDetailsService implements UserDetailsService{

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        
        UserDetails user = User.builder()
                .username("marlene")
                .password(passwordEncoder().encode("1234"))
                .roles("USER")
                .build();
        
                return user;
                
       
    }
    
}
