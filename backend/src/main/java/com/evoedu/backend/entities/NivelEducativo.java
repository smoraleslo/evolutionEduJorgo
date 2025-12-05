package com.evoedu.backend.entities;

import java.util.HashSet;
import java.util.Set;
import com.evoedu.backend.dto.NivelEducativoDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table (name = "nivel_educativo")
public class NivelEducativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @ManyToMany(mappedBy = "niveles_educativos")
    private Set<Institucion> instituciones  = new HashSet<>();

    public NivelEducativo(@JsonProperty("id") Long id, 
    					  @JsonProperty("nombre") String nombre                         
                          ) {
        super();
        this.id = id;
        this.nombre = nombre;
    }

    public NivelEducativoDto toDto() {
        NivelEducativoDto dto = new NivelEducativoDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        return dto;
    }
}
