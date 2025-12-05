package com.evoedu.backend.dto;

import com.evoedu.backend.entities.EnfoqueEvaluacion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class EnfoqueEvaluacionDto {

    private Long id;
    private String nombre;
    private Float ponderacion;

    public EnfoqueEvaluacion toEntity() {
        EnfoqueEvaluacion e = new EnfoqueEvaluacion();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setPonderacion(this.getPonderacion());
        return e;
    }
}
