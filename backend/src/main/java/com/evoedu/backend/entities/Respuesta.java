package com.evoedu.backend.entities;

import java.util.List;
import com.evoedu.backend.dto.PreguntaDto;
import com.evoedu.backend.dto.RespuestaDto;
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
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@Entity
@Table(name = "respuesta")
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String enunciado;

    @Column
    private Integer puntaje;

    @ManyToOne
    @JoinColumn(name = "pregunta_id")
    private Pregunta pregunta;

    @OneToMany(mappedBy = "respuesta",cascade = CascadeType.ALL)
    private List<SeleccionUsuario> selecciones_usuario;

    public Respuesta(
            @JsonProperty("id") Long id,
            @JsonProperty("enunciado") String enunciado,
            @JsonProperty("puntaje") Integer puntaje,
            @JsonProperty("pregunta") Pregunta pregunta
            ) {
        this.id = id;
        this.enunciado = enunciado;
        this.puntaje = puntaje;
        this.pregunta=pregunta;
    }


    public PreguntaDto transformPreguntaDto() {
        PreguntaDto dto = new PreguntaDto();
        if(this.pregunta==null){
            return null;
        }
        dto.setId(this.pregunta.getId());
        dto.setEnunciado(this.pregunta.getEnunciado());
        dto.setActiva(this.pregunta.getActiva());
        return dto;
    }

    public RespuestaDto toDto() {
        RespuestaDto dto = new RespuestaDto();
        dto.setId(this.getId());
        dto.setEnunciado(this.getEnunciado());
        dto.setPuntaje(this.getPuntaje());
        dto.setPregunta(this.transformPreguntaDto());
        return dto;
    }

}
