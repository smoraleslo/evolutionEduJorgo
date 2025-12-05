package com.evoedu.backend.entities;

import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.dto.PreguntaDto;
import com.evoedu.backend.dto.RespuestaDto;
import com.evoedu.backend.dto.SubdimensionDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@Entity
@Table(name = "pregunta")
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String enunciado;

    @Column
    private Boolean activa;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "formulario_id")
    private Formulario formulario;

    @OneToMany(mappedBy = "pregunta",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Respuesta> respuestas;

    @OneToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "subdimension_id")
    private Subdimension subdimension;

    public Pregunta (@JsonProperty("id") Long id,
                    @JsonProperty("enunciado") String enunciado,
                    @JsonProperty("activa") Boolean activa,
                    @JsonProperty("formulario") Formulario formulario,
                    @JsonProperty("subdimension") Subdimension subdimension
                    ) {
        super();
        this.id = id;
        this.enunciado=enunciado;
        this.activa=activa;
        this.formulario=formulario;
        this.subdimension=subdimension;
    }


    public FormularioDto transformFormularioDto(){
        FormularioDto dto = new FormularioDto();
        dto.setId(this.formulario.getId());
        dto.setPlazo(this.formulario.getPlazo());
        dto.setActiva(this.formulario.getActiva());
        dto.setNombre(this.formulario.getNombre());
        return dto;
    }

    public SubdimensionDto transforSubdimensionDto(){
        SubdimensionDto dto = new SubdimensionDto();
        dto.setId(this.subdimension.getId());
        dto.setNombre(this.subdimension.getNombre());
        dto.setDimension(this.subdimension.transforDimensionDto());
        dto.setEnfoque_evaluacion(this.subdimension.transformEnfoqueEvaluacionDto());
        return dto;
    }

    public RespuestaDto transformRespuestaDto(Respuesta respuesta){
        RespuestaDto dto = new RespuestaDto();
        dto.setId(respuesta.getId());
        dto.setEnunciado(respuesta.getEnunciado());
        dto.setPuntaje(respuesta.getPuntaje());
        return dto;

    }

    public List<RespuestaDto> transformRespuestaDtos() {
        if (this.respuestas == null || this.respuestas.isEmpty()) {
            return null;
        }
        return this.respuestas.stream()
                              .map(this::transformRespuestaDto)
                              .collect(Collectors.toList());
    }

    public PreguntaDto toDto(){
        PreguntaDto dto = new PreguntaDto();
        dto.setId(this.getId());
        dto.setEnunciado(this.getEnunciado());
        dto.setActiva(this.getActiva());
        dto.setFormulario(this.transformFormularioDto());
        dto.setSubdimension(this.transforSubdimensionDto());
        dto.setRespuestas(this.transformRespuestaDtos());
        return dto;
    }
}
