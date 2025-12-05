package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class PuntajeDimensionDto {

    private Long id;
    private Float puntaje;
    private double porcentaje;
    private String periodo;
    private String reporte_id;
    private ReporteDto reporte;
    private String dimension_id;
    private DimensionDto dimension;
}
