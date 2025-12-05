package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeleccionUsuarioDto {

    private Long id;
    private String respuesta_usuario_id;
    private RespuestaUsuarioDto respuesta_usuario;
    private String respuesta_id;
    private RespuestaDto respuesta;
    private String subdimension_id;
    private SubdimensionDto subdimension;

}
