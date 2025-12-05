package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Pregunta;
import com.evoedu.backend.entities.Respuesta;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class RespuestaDto {

    private Long id;
    private String enunciado;
    private Integer puntaje;
    private PreguntaDto pregunta;

    public Pregunta transformPregunta() {
        Pregunta e = new Pregunta();
        if(this.pregunta==null){
            return null;
        }
        e.setId(this.pregunta.getId());
        e.setEnunciado(this.pregunta.getEnunciado());
        e.setActiva(this.pregunta.getActiva());
        return e;
    }

    public Respuesta toEntity() {
        Respuesta e = new Respuesta();
        e.setId(this.getId());
        e.setEnunciado(this.getEnunciado());
        e.setPuntaje(this.getPuntaje());
        e.setPregunta(this.transformPregunta());
        return e;
    }
}
