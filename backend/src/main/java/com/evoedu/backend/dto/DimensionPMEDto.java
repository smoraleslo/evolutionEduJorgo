package com.evoedu.backend.dto;

import com.evoedu.backend.entities.DimensionPME;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class DimensionPMEDto {

    private Long id;
    private String nombre;

    public DimensionPME toEntity() {
        DimensionPME e = new DimensionPME();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        return e;
    }
}
