package com.evoedu.backend.entities;

import com.evoedu.backend.dto.RespuestaDto;
import com.evoedu.backend.dto.RespuestaUsuarioDto;
import com.evoedu.backend.dto.SeleccionUsuarioDto;
import com.evoedu.backend.dto.SubdimensionDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@Entity
@Table(name = "seleccion_usuario")
public class SeleccionUsuario {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name =  "respuesta_usuario_id")
    private RespuestaUsuario respuesta_usuario;

    @ManyToOne
    @JoinColumn(name = "respuesta_id")
    private Respuesta respuesta;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "subdimension_id")
    private Subdimension subdimension;

    public SeleccionUsuario(@JsonProperty("id") Long id,
                            @JsonProperty("respuesta_usuario") RespuestaUsuario respuesta_usuario
                            ) {
        this.id = id;
        this.respuesta_usuario=respuesta_usuario;
    }

    public RespuestaUsuarioDto transformRespuestaUsuarioDto(){
        RespuestaUsuarioDto dto = new RespuestaUsuarioDto();
        if (this.respuesta_usuario==null){
            return null;
        }
        dto.setId(this.respuesta_usuario.getId());
        dto.setFecha(this.respuesta_usuario.getFecha());
        return dto;
    }

    public RespuestaDto transfomRespuestaDto(){
        RespuestaDto dto = new RespuestaDto();
        if (this.respuesta==null){
            return null;
        }
        dto.setId(this.respuesta.getId());
        dto.setEnunciado(this.respuesta.getEnunciado());
        dto.setPuntaje(this.respuesta.getPuntaje());
        return dto;
    }

    public SubdimensionDto transforSubdimensionDto(){
        SubdimensionDto dto = new SubdimensionDto();
        if (this.subdimension==null){
            return null;
        }
        dto.setId(this.subdimension.getId());
        dto.setNombre(this.subdimension.getNombre());
        return dto;
    }

    public SeleccionUsuarioDto toDto() {
        SeleccionUsuarioDto dto = new SeleccionUsuarioDto();
        dto.setId(this.getId());
        dto.setRespuesta_usuario(this.transformRespuestaUsuarioDto());
        dto.setRespuesta(this.transfomRespuestaDto());
        dto.setSubdimension(this.transforSubdimensionDto());
        return dto;
    }
}
