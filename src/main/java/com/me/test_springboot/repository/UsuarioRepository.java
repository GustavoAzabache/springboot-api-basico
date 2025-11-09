package com.me.test_springboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.me.test_springboot.entity.UsuarioEntity;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

    // findBy[atributo]
    // existsBy[atributo]

    Optional<UsuarioEntity> findByUsername(String username);

    boolean existsByUsername(String username);

}
