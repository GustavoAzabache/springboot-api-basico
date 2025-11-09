package com.me.test_springboot.service.interfaces;

import java.util.List;

import com.me.test_springboot.dto.UsuarioPeticionDTO;
import com.me.test_springboot.dto.UsuarioRespuestaDTO;

public interface UsuarioService {

    List<UsuarioRespuestaDTO> findAll();

    UsuarioRespuestaDTO findById(Long id);

    UsuarioRespuestaDTO create(UsuarioPeticionDTO usuarioPeticionDTO);

    UsuarioRespuestaDTO update(Long id, UsuarioPeticionDTO usuarioPeticionDTO);

    void delete(Long id);

    void serPremium(Long id);

    UsuarioRespuestaDTO createAdmin(UsuarioPeticionDTO usuarioPeticionDTO);
}
