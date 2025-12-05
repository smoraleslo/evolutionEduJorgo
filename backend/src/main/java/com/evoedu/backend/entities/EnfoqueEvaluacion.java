package com.evoedu.backend.entities;

import java.util.List;
import com.evoedu.backend.dto.EnfoqueEvaluacionDto;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@Entity
@Table(name = "enfoque_evaluacion")
public class EnfoqueEvaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private Float ponderacion;

    @OneToMany(mappedBy = "enfoque_evaluacion")
    private List<Subdimension> subdimensiones;

    public EnfoqueEvaluacion(
            @JsonProperty("id") Long id,
            @JsonProperty("nombre") String nombre,
            @JsonProperty("ponderacion") Float ponderacion
            ) {
        this.id = id;
        this.nombre = nombre;
        this.ponderacion=ponderacion;
    }

    public EnfoqueEvaluacionDto toDto() {
        EnfoqueEvaluacionDto dto = new EnfoqueEvaluacionDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setPonderacion(this.getPonderacion());
        return dto;
    }

}
