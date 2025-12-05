package com.evoedu.backend.dto;

import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.entities.Pregunta;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class FormularioDto {

    private Long id;
    private String nombre;
    private Integer plazo;
    private Boolean activa;
    private List<CargoDto> cargos;

    private List<PreguntaDto> preguntas;


    public Cargo transformCargo(CargoDto cargo){
        Cargo e = new Cargo();
        e.setId(cargo.getId());
        e.setNombre(cargo.getNombre());
        return e;
    }

    public List<Cargo> transformCargos() {
        if (this.cargos == null || this.cargos.isEmpty()) {
            return null;
        }
        return this.cargos.stream()
                              .map(this::transformCargo)
                              .collect(Collectors.toList());
    }

    public Pregunta transformPregunta(PreguntaDto pregunta){
        Pregunta e  = new Pregunta();
        e.setId(pregunta.getId());
        e.setEnunciado(pregunta.getEnunciado());
        e.setSubdimension(pregunta.transforSubdimension());
        e.setRespuestas(pregunta.transformRespuestas());
        return e;

    }

    public List<Pregunta> transformPreguntas() {
        if (this.preguntas == null || this.preguntas.isEmpty()) {
            return null;
        }
        return this.preguntas.stream()
                              .map(this::transformPregunta)
                              .collect(Collectors.toList());
    }

    public Formulario toEntity(){
        Formulario e = new Formulario();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setPlazo(this.getPlazo());
        e.setActiva(this.getActiva());
        e.setCargos(this.transformCargos());
        e.setPreguntas(this.transformPreguntas());
        return e;
    }

}