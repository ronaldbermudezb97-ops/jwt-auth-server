package com.rp.SecService.SecurityJwt.config.UserConfig;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rp.SecService.SecurityJwt.Entities.Permission;
import com.rp.SecService.SecurityJwt.Entities.Rol;
import com.rp.SecService.SecurityJwt.Entities.User;
import com.rp.SecService.SecurityJwt.Repository.User.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.transaction.annotation.Transactional;
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true) 
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        
        // 1. Buscamos el usuario
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();

        user.getUserRoles().forEach(userRol -> {
            Rol role = userRol.getRol();
            
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName()));
            
            if (role.getPermisos() != null) {
            role.getPermisos().stream()
                .filter(p -> Boolean.TRUE.equals(p.getStatus())) 
                .map(Permission::getName) 
                .map(SimpleGrantedAuthority::new)
                .forEach(authorities::add);
        }
        });

        return org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }
}
