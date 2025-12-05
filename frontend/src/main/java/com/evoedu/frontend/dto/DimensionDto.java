package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class DimensionDto {

    private Long id;
    private String nombre;
    private Float puntaje;
    private String definicion;
}
