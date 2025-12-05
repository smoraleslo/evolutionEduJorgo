package com.evoedu.frontend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CategoriaDeMadurezDto {
    
    private Long id;
    private String nombre;
    private Float rango_inferior;
    private Float rango_superior;
    private String descripcion;
}
