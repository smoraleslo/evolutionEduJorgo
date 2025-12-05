package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class RespuestaDto {

    private Long id;
    private String enunciado;
    private Integer puntaje;
    private String pregunta_id;
    private PreguntaDto pregunta;
}
