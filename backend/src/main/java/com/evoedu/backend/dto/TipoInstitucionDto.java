package com.evoedu.backend.dto;

import java.util.List;

import com.evoedu.backend.entities.Institucion;
import com.evoedu.backend.entities.TipoInstitucion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class TipoInstitucionDto {

    private Long id;
    private String nombre;

    private List<Institucion> instituciones ;

    
    public TipoInstitucion toEntity() {
        TipoInstitucion e = new TipoInstitucion();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        return e;
    }

    
}
