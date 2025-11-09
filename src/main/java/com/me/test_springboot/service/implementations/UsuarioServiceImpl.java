package com.me.test_springboot.service.implementations;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.me.test_springboot.dto.UsuarioPeticionDTO;
import com.me.test_springboot.dto.UsuarioRespuestaDTO;
import com.me.test_springboot.entity.RoleEntity;
import com.me.test_springboot.entity.UsuarioEntity;
import com.me.test_springboot.entity.enums.RoleEnum;
import com.me.test_springboot.exception.RolNoEncontradoException;
import com.me.test_springboot.exception.UsernameYaUsadoException;
import com.me.test_springboot.exception.UsuarioNoEncontradoException;
import com.me.test_springboot.repository.RoleRepository;
import com.me.test_springboot.repository.UsuarioRepository;
import com.me.test_springboot.service.interfaces.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<UsuarioRespuestaDTO> findAll() {
        List<UsuarioEntity> lista = usuarioRepository.findAll();
        List<UsuarioRespuestaDTO> listaDTO = new ArrayList<>();

        for (UsuarioEntity usuario : lista) {
            UsuarioRespuestaDTO dto = new UsuarioRespuestaDTO();
            dto.setId(usuario.getId());
            dto.setUsername(usuario.getUsername());
            dto.setPremium(usuario.isPremium());
            dto.setRole(usuario.getRole().getName().name());
            listaDTO.add(dto);
        }

        return listaDTO;
    }

    @Override
    public UsuarioRespuestaDTO findById(Long id) {
        UsuarioEntity usuario = findUsuario(id);
        UsuarioRespuestaDTO dto = new UsuarioRespuestaDTO();

        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());
        dto.setPremium(usuario.isPremium());
        dto.setRole(usuario.getRole().getName().name());

        return dto;
    }

    @Override
    public UsuarioRespuestaDTO create(UsuarioPeticionDTO usuarioPeticionDTO) {
        // Según el username que llegue del dto, existe ya en la BD?
        if (usuarioRepository.existsByUsername(usuarioPeticionDTO.getUsername())) {
            throw new UsernameYaUsadoException("El username ya existe");
        }

        roleRepository.save(new RoleEntity(RoleEnum.USER));

        RoleEntity role = roleRepository.findByName(RoleEnum.USER)
                .orElseThrow(() -> new RolNoEncontradoException("El Rol no ha sido encontrado."));

        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setUsername(usuarioPeticionDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(usuarioPeticionDTO.getPassword()));
        usuario.setRole(role);

        usuario = usuarioRepository.save(usuario);

        UsuarioRespuestaDTO dto = new UsuarioRespuestaDTO();

        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());
        dto.setPremium(usuario.isPremium());
        dto.setRole(usuario.getRole().getName().name());

        return dto;
    }

    @Override
    public UsuarioRespuestaDTO createAdmin(UsuarioPeticionDTO usuarioPeticionDTO) {
        // Según el username que llegue del dto, existe ya en la BD?
        if (usuarioRepository.existsByUsername(usuarioPeticionDTO.getUsername())) {
            throw new UsernameYaUsadoException("El username ya existe");
        }

        roleRepository.save(new RoleEntity(RoleEnum.ADMIN));

        RoleEntity role = roleRepository.findByName(RoleEnum.ADMIN)
                .orElseThrow(() -> new RolNoEncontradoException("El Rol no ha sido encontrado."));

        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setUsername(usuarioPeticionDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(usuarioPeticionDTO.getPassword()));
        usuario.setRole(role);

        usuario = usuarioRepository.save(usuario);

        UsuarioRespuestaDTO dto = new UsuarioRespuestaDTO();

        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());
        dto.setPremium(usuario.isPremium());
        dto.setRole(usuario.getRole().getName().name());

        return dto;
    }

    @Override
    public UsuarioRespuestaDTO update(Long id, UsuarioPeticionDTO usuarioPeticionDTO) {
        UsuarioEntity usuarioEncontrado = findUsuario(id);

        if (!usuarioEncontrado.getUsername().equals(usuarioPeticionDTO.getUsername())
                && usuarioRepository.existsByUsername(usuarioPeticionDTO.getUsername())) {
            throw new UsernameYaUsadoException("El username ya existe");
        }

        usuarioEncontrado.setUsername(usuarioPeticionDTO.getUsername());
        usuarioEncontrado.setPassword(usuarioPeticionDTO.getPassword());

        usuarioEncontrado = usuarioRepository.save(usuarioEncontrado);

        UsuarioRespuestaDTO dto = new UsuarioRespuestaDTO();

        dto.setId(usuarioEncontrado.getId());
        dto.setUsername(usuarioEncontrado.getUsername());
        dto.setPremium(usuarioEncontrado.isPremium());

        return dto;
    }

    @Override
    public void delete(Long id) {
        UsuarioEntity usuarioEncontrado = findUsuario(id);

        usuarioRepository.delete(usuarioEncontrado);
    }

    @Override
    public void serPremium(Long id) {
        UsuarioEntity usuarioEncontrado = findUsuario(id);

        usuarioEncontrado.setPremium(true);

        usuarioRepository.save(usuarioEncontrado);
    }

    public UsuarioEntity findUsuario(Long id) {
        UsuarioEntity usuarioEncontrado = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("El usuario no ha sido encontrada"));

        return usuarioEncontrado;
    }

}
