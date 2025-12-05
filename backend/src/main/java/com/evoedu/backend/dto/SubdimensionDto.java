package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Dimension;
import com.evoedu.backend.entities.EnfoqueEvaluacion;
import com.evoedu.backend.entities.Subdimension;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SubdimensionDto {

    private Long id;
    private String nombre;
    private DimensionDto dimension;
    private EnfoqueEvaluacionDto enfoque_evaluacion;

    public Dimension transforDimension(){
        Dimension e = new Dimension();
        if(this.dimension==null){
            return null;
        }
        e.setId(this.dimension.getId());
        e.setNombre(this.dimension.getNombre());
        e.setPuntaje(this.dimension.getPuntaje());
        e.setDefinicion(this.dimension.getDefinicion());
        return e;
    }

    public EnfoqueEvaluacion transformEnfoqueEvaluacion(){
        EnfoqueEvaluacion e = new EnfoqueEvaluacion();
        if(this.enfoque_evaluacion==null){
            return null;
        }
        e.setId(this.enfoque_evaluacion.getId());
        e.setNombre(this.enfoque_evaluacion.getNombre());
        e.setPonderacion(this.enfoque_evaluacion.getPonderacion());
        return e;
    }

    public Subdimension toEntity() {
        Subdimension e = new Subdimension();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setDimension(this.transforDimension());
        e.setEnfoque_evaluacion(this.transformEnfoqueEvaluacion());
        return e;
    }
}
