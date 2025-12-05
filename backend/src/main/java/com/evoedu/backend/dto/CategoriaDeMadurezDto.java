package com.evoedu.backend.dto;

import com.evoedu.backend.entities.CategoriaDeMadurez;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor@AllArgsConstructor
public class CategoriaDeMadurezDto {
    
    private Long id;
    private String nombre;
    private Float rango_inferior;
    private Float rango_superior;
    private String descripcion;

    public CategoriaDeMadurez toEntity() {
        CategoriaDeMadurez e = new CategoriaDeMadurez();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setRango_inferior(this.getRango_inferior());
        e.setRango_superior(this.getRango_superior());
        e.setDescripcion(this.getDescripcion());
        return e;
    }
}
