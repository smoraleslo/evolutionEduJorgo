package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Dimension;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class DimensionDto {

    private Long id;
    private String nombre;
    private Float puntaje;
    private String definicion;


    public Dimension toEntity() {
        Dimension e = new Dimension();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setPuntaje(this.getPuntaje());
        e.setDefinicion(this.getDefinicion());
        return e;
    }
}
