package com.evoedu.frontend.dto;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor@AllArgsConstructor
public class RespuestaUsuarioDto {

    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;
    private String persona_id;
    private PersonaDto persona;
    private String puntaje_dimension_id;
    private List<PuntajeDimensionDto> puntajes_dimension;
    private String formulario_id;
    private FormularioDto formulario;
    private List<RespuestaDto> respuestas;

}
