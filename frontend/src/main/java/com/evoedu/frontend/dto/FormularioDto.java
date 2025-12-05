package com.evoedu.frontend.dto;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class FormularioDto {

    private Long id;
    private String nombre;
    private Integer plazo;
    private Boolean activa;
    private String cargo_id;
    private List<CargoDto> cargos;

    private List<PreguntaDto> preguntas;

    private Map<Long, Long> respuestas; // clave: idPregunta, valor: idRespuesta
}