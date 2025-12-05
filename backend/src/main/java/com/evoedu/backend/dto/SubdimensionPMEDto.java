package com.evoedu.backend.dto;

import java.util.Set;
import java.util.stream.Collectors;

import com.evoedu.backend.entities.DimensionPME;
import com.evoedu.backend.entities.Subdimension;
import com.evoedu.backend.entities.SubdimensionPME;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class SubdimensionPMEDto {

    private Long id;
    private String nombre;
    private DimensionPMEDto dimension_pme;
    private Set<SubdimensionDto> subdimensiones;


    public DimensionPME transforDimensionPME(){
        DimensionPME e = new DimensionPME();
        if (this.dimension_pme==null){
            return null;
        }
        e.setId(this.dimension_pme.getId());
        e.setNombre(this.dimension_pme.getNombre());
        return e;
    }

    public Set<Subdimension> transformSubdimensiones() {
        return this.subdimensiones.stream()
                                  .map(SubdimensionDto::toEntity)
                                  .collect(Collectors.toSet());
    }

    public SubdimensionPME toEntity() {
        SubdimensionPME e = new SubdimensionPME();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setDimension_pme(this.transforDimensionPME());
        return e;
    }
}
