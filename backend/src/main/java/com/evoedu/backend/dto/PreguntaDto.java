package com.evoedu.backend.dto;

import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.entities.Pregunta;
import com.evoedu.backend.entities.Respuesta;
import com.evoedu.backend.entities.Subdimension;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class PreguntaDto {


    private Long id;
    private String enunciado;
    private Boolean activa;
    private FormularioDto formulario;
    private SubdimensionDto subdimension;

    private List<RespuestaDto> respuestas;


    public Formulario transformFormulario(){
        Formulario e = new Formulario();
        e.setId(this.formulario.getId());
        e.setPlazo(this.formulario.getPlazo());
        e.setActiva(this.formulario.getActiva());
        e.setNombre(this.formulario.getNombre());
        return e;
    }

    public Subdimension transforSubdimension(){
        Subdimension e = new Subdimension();
        e.setId(this.subdimension.getId());
        e.setNombre(this.subdimension.getNombre());
        e.setDimension(this.subdimension.transforDimension());
        e.setEnfoque_evaluacion(this.subdimension.transformEnfoqueEvaluacion());
        return e;
    }

    public Respuesta transformRespuesta(RespuestaDto respuesta){
        Respuesta e = new Respuesta();
        e.setId(respuesta.getId());
        e.setEnunciado(respuesta.getEnunciado());
        e.setPuntaje(respuesta.getPuntaje());
        return e;

    }

    public List<Respuesta> transformRespuestas() {
        if (this.respuestas == null || this.respuestas.isEmpty()) {
            return null;
        }
        return this.respuestas.stream()
                              .map(this::transformRespuesta)
                              .collect(Collectors.toList());
    }


    public Pregunta toEntity(){
        Pregunta e = new Pregunta();
        e.setId(this.getId());
        e.setEnunciado(this.getEnunciado());
        e.setActiva(this.getActiva());
        e.setFormulario(this.transformFormulario());
        e.setSubdimension(this.transforSubdimension());
        e.setRespuestas(this.transformRespuestas());
        return e;
    }
}
