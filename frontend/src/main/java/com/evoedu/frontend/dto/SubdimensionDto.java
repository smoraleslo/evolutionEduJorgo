package com.evoedu.frontend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubdimensionDto {

    private Long id;
    private String nombre;
    private String dimension_id;
    private DimensionDto dimension;
    private String enfoque_evaluacion_id;
    private EnfoqueEvaluacionDto enfoque_evaluacion;
}
