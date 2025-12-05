package com.evoedu.backend.entities;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import com.evoedu.backend.dto.DimensionPMEDto;
import com.evoedu.backend.dto.SubdimensionDto;
import com.evoedu.backend.dto.SubdimensionPMEDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "subdimension_pme")
public class SubdimensionPME {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @ManyToMany(fetch = FetchType.EAGER, cascade ={CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "subdimensionpme_subdimension", joinColumns = @JoinColumn(name = "subdimension_pme_id", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "subdimension_id", referencedColumnName = "id"))
    private Set<Subdimension> subdimensiones  = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "dimensionpme_id")
    private DimensionPME dimension_pme;

    public SubdimensionPME( @JsonProperty("id") Long id,
                            @JsonProperty("nombre") String nombre,
                            @JsonProperty("dimension_pme") DimensionPME dimension_pme
                            ) {
        this.id = id;
        this.nombre = nombre;
        this.dimension_pme=dimension_pme;
    }


    public DimensionPMEDto transformDimensionPMEDto(){
        DimensionPMEDto dto = new DimensionPMEDto();
        if (this.dimension_pme==null){
            return null;
        }
        dto.setId(this.dimension_pme.getId());
        dto.setNombre(this.dimension_pme.getNombre());
        return dto;
    }


    public Set<SubdimensionDto> transformSubdimensionesDtos() {
        return this.subdimensiones.stream()
                                  .map(Subdimension::toDto)
                                  .collect(Collectors.toSet());
    }
    

    public SubdimensionPMEDto toDto() {
        SubdimensionPMEDto dto = new SubdimensionPMEDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setDimension_pme(this.transformDimensionPMEDto());
        return dto;
    }
}
