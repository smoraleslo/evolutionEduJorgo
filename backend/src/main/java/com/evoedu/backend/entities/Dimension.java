package com.evoedu.backend.entities;

import java.util.List;
import com.evoedu.backend.dto.DimensionDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "dimension")
public class Dimension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private Float puntaje;

    @Column(length = 500) 
    @Lob
    private String definicion;

    @OneToMany(mappedBy = "dimension")
    private List<Subdimension> subdimensiones;

    public Dimension(@JsonProperty("id") Long id,
                     @JsonProperty("nombre") String nombre,
                     @JsonProperty("puntaje") Float puntaje,
                     @JsonProperty("definicion") String definicion
                     ) {
        this.id = id;
        this.nombre = nombre;
        this.puntaje=puntaje;
        this.definicion=definicion;
    }

    public DimensionDto toDto() {
        DimensionDto dto = new DimensionDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setPuntaje(this.getPuntaje());
        dto.setDefinicion(this.getDefinicion());
        return dto;
    }
}
