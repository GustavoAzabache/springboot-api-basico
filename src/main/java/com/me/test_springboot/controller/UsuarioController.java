package com.me.test_springboot.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.me.test_springboot.dto.UsuarioPeticionDTO;
import com.me.test_springboot.dto.UsuarioRespuestaDTO;
import com.me.test_springboot.service.interfaces.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("")
    public ResponseEntity<List<UsuarioRespuestaDTO>> findAll() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @PostMapping("")
    public ResponseEntity<UsuarioRespuestaDTO> create(@RequestBody UsuarioPeticionDTO dto) {
        return ResponseEntity.created(URI.create("/api/usuarios")).body(usuarioService.create(dto));
    }

    @PostMapping("/admin")
    public ResponseEntity<UsuarioRespuestaDTO> createAdmin(@RequestBody UsuarioPeticionDTO dto) {
        return ResponseEntity.created(URI.create("/api/usuarios/admin")).body(usuarioService.createAdmin(dto));
    }

    @PutMapping("premium/{id}")
    public ResponseEntity<Void> serPremium(@PathVariable Long id) {
        usuarioService.serPremium(id);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
