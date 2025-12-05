package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public abstract class UsuarioDto {

    private Long id;
    private String correo;
    private String contrasegna;
    private String telefono;

}
