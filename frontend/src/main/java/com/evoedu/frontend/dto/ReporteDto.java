package com.evoedu.frontend.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class ReporteDto {
    private Long id;
    private LocalDate fecha;
    private Long cantidad_respuestas;
    private String periodo;
    private Map<String, Integer> respuestas_por_periodo;
    private Float indicador_nivel_madurez;
    private String institucion_id;
    private InstitucionDto institucion;
    private String categoria_madurez_id;
    private CategoriaDeMadurezDto categoria_madurez;
    private List<PuntajeDimensionDto> puntajes_dimensiones;

}
