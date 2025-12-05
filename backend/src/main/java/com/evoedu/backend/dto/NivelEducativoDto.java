package com.evoedu.backend.dto;

import com.evoedu.backend.entities.NivelEducativo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class NivelEducativoDto {

    private Long id;
    private String nombre;

    public NivelEducativo toEntity() {
        NivelEducativo e = new NivelEducativo();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        return e;
    }
}
