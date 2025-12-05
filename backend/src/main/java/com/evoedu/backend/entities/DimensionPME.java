package com.evoedu.backend.entities;

import java.util.List;
import com.evoedu.backend.dto.DimensionPMEDto;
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
@Table(name = "dimension_pme")
public class DimensionPME {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @OneToMany(mappedBy = "dimension_pme")
    private List<SubdimensionPME> subdimensiones_pme;

    public DimensionPME(@JsonProperty("id") Long id, 
                        @JsonProperty("nombre") String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public DimensionPMEDto toDto() {
        DimensionPMEDto dto = new DimensionPMEDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        return dto;
    }
}
