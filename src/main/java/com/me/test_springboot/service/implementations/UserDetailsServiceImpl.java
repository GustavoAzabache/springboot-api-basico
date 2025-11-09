package com.me.test_springboot.service.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.me.test_springboot.entity.UsuarioEntity;
import com.me.test_springboot.exception.UsuarioNoEncontradoException;
import com.me.test_springboot.repository.UsuarioRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioEntity usuarioEncontrado = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsuarioNoEncontradoException("El usuario no ha sido encontrada"));

        return User.builder()
                .username(usuarioEncontrado.getUsername())
                .password(usuarioEncontrado.getPassword())
                .authorities(new SimpleGrantedAuthority("ROLE_" + usuarioEncontrado.getRole().getName().name()))
                .build();
    }

}
