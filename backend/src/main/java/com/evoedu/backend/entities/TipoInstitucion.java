package com.evoedu.backend.entities;

import java.util.List;
import com.evoedu.backend.dto.TipoInstitucionDto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table (name = "tipo_institucion")
public class TipoInstitucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @OneToMany(mappedBy = "tipo_institucion", cascade = CascadeType.ALL, orphanRemoval = false)
    @JsonIgnore
    private List<Institucion> instituciones ;

    public TipoInstitucion(@JsonProperty("id") Long id, 
    					  @JsonProperty("nombre") String nombre                    
                          ) {
        super();
        this.id = id;
        this.nombre = nombre;
    }

    public TipoInstitucionDto toDto() {
        TipoInstitucionDto dto = new TipoInstitucionDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        return dto;
    }


}
