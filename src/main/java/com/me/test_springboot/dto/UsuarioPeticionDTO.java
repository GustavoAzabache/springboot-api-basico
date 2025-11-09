package com.me.test_springboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPeticionDTO {

    @NotBlank(message = "El username es requerido.")
    @Size(min = 8, max = 100, message = "El username debe poseer entre 8 y 100 caracteres")
    private String username;

    @NotBlank(message = "El password es requerido.")
    @Size(min = 10, max = 255, message = "El password debe poseer entre 10 y 255 caracteres")
    private String password;

}
