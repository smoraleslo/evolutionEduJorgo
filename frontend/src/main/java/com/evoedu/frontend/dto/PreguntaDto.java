package com.evoedu.frontend.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class PreguntaDto {


    private Long id;
    private String enunciado;
    private Boolean activa;
    private String formulario_id;
    private FormularioDto formulario;
    private String subdimension_id;
    private SubdimensionDto subdimension;

    private List<RespuestaDto> respuestas;



}
