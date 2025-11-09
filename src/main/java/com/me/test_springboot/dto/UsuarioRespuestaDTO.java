package com.me.test_springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRespuestaDTO {

    private Long id;

    private String username;

    private boolean premium;

    private String role;

}
