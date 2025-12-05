package com.evoedu.backend.entities;

import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.dto.PreguntaDto;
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

@Data@NoArgsConstructor
@Entity
@Table(name = "formulario")
public class Formulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private Integer plazo;

    @Column
    private Boolean activa;

    @OneToMany(mappedBy = "formulario",cascade = CascadeType.PERSIST)
    private List<Cargo> cargos;

    @OneToMany(mappedBy = "formulario",cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Pregunta> preguntas;

    @OneToMany(mappedBy = "formulario",cascade = CascadeType.ALL, orphanRemoval = false)
    private List<RespuestaUsuario> respuestas_usuario;

    public Formulario (@JsonProperty("id") Long id,
                        @JsonProperty("nombre") String nombre,
                        @JsonProperty("plazo") Integer plazo,
                        @JsonProperty("activa") Boolean activa
//                        @JsonProperty("cargo") Cargo cargo
                        ){
        this.id=id;
        this.nombre=nombre;
        this.plazo=plazo;
        this.activa=activa;
 //       this.cargo=cargo;
    }


    public CargoDto transformCargoDto(Cargo cargo){
        CargoDto dto = new CargoDto();
        dto.setId(cargo.getId());
        dto.setNombre(cargo.getNombre());
        return dto;
    }

    public List<CargoDto> transformCargosDtos() {
        if (this.cargos == null || this.cargos.isEmpty()) {
            return null;
        }
        return this.cargos.stream()
                              .map(this::transformCargoDto)
                              .collect(Collectors.toList());
    }

    public PreguntaDto transformPreguntaDto(Pregunta pregunta){
        PreguntaDto dto = new PreguntaDto();
        dto.setId(pregunta.getId());
        dto.setEnunciado(pregunta.getEnunciado());
        dto.setSubdimension(pregunta.transforSubdimensionDto());
        dto.setRespuestas(pregunta.transformRespuestaDtos());
        return dto;

    }

    public List<PreguntaDto> transformPreguntasDtos() {
        if (this.preguntas == null || this.preguntas.isEmpty()) {
            return null;
        }
        return this.preguntas.stream()
                              .map(this::transformPreguntaDto)
                              .collect(Collectors.toList());
    }
    

    public FormularioDto toDto(){
        FormularioDto dto = new FormularioDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setPlazo(this.getPlazo());
        dto.setActiva(this.getActiva());
        dto.setCargos(this.transformCargosDtos());
        dto.setPreguntas(this.transformPreguntasDtos());
        return dto;
    }
}
