package com.evoedu.backend.entities;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.dto.EnfoqueEvaluacionDto;
import com.evoedu.backend.dto.SubdimensionDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "subdimension")
public class Subdimension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @OneToMany(mappedBy = "subdimension",cascade = CascadeType.MERGE,orphanRemoval = false)
    private List<SeleccionUsuario> selecciones_usuario ;

    @OneToOne(mappedBy = "subdimension")
    private Pregunta pregunta;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "dimension_id")
    private Dimension dimension;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "enfoque_evaluacion_id")
    private EnfoqueEvaluacion enfoque_evaluacion;

    @ManyToMany(mappedBy = "subdimensiones", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Set<SubdimensionPME> subdimensiones_pme  = new HashSet<>();


    public Subdimension(@JsonProperty("id") Long id, 
                        @JsonProperty("nombre") String nombre,
                        @JsonProperty("dimension") Dimension dimension,
                        @JsonProperty("enfoque_evaluacion") EnfoqueEvaluacion enfoque_evaluacion
                        ){
        this.id = id;
        this.nombre = nombre;
        this.dimension=dimension;
        this.enfoque_evaluacion=enfoque_evaluacion;
    }

    public DimensionDto transforDimensionDto(){
        DimensionDto dto = new DimensionDto();
        if(this.dimension==null){
            return null;
        }
        dto.setId(this.dimension.getId());
        dto.setNombre(this.dimension.getNombre());
        dto.setPuntaje(this.dimension.getPuntaje());
        dto.setDefinicion(this.dimension.getDefinicion());
        return dto;
    }

    public EnfoqueEvaluacionDto transformEnfoqueEvaluacionDto(){
        EnfoqueEvaluacionDto dto = new EnfoqueEvaluacionDto();
        if(this.enfoque_evaluacion==null){
            return null;
        }
        dto.setId(this.enfoque_evaluacion.getId());
        dto.setNombre(this.enfoque_evaluacion.getNombre());
        dto.setPonderacion(this.enfoque_evaluacion.getPonderacion());
        return dto;
    }
    
    public SubdimensionDto toDto() {
        SubdimensionDto dto = new SubdimensionDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setDimension(this.transforDimensionDto());
        dto.setEnfoque_evaluacion(this.transformEnfoqueEvaluacionDto());
        return dto;
    }
}
