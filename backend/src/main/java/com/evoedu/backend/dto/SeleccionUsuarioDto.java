package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Respuesta;
import com.evoedu.backend.entities.RespuestaUsuario;
import com.evoedu.backend.entities.SeleccionUsuario;
import com.evoedu.backend.entities.Subdimension;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SeleccionUsuarioDto {

    private Long id;
    private RespuestaUsuarioDto respuesta_usuario;
    private RespuestaDto respuesta;
    private SubdimensionDto subdimension;




    public RespuestaUsuario transformRespuestaUsuario(){
        RespuestaUsuario e = new RespuestaUsuario();
        if (this.respuesta_usuario==null){
            return null;
        }
        e.setId(this.respuesta_usuario.getId());
        e.setFecha(this.respuesta_usuario.getFecha());
        return e;
    }

    public Respuesta transfomRespuesta(){
        Respuesta e = new Respuesta();
        if (this.respuesta==null){
            return null;
        }
        e.setId(this.respuesta.getId());
        e.setEnunciado(this.respuesta.getEnunciado());
        e.setPuntaje(this.respuesta.getPuntaje());
        return e;
    }


    public Subdimension transforSubdimension(){
        Subdimension e = new Subdimension();
        if (this.subdimension==null){
            return null;
        }
        e.setId(this.subdimension.getId());
        e.setNombre(this.subdimension.getNombre());
        return e;
    }

    public SeleccionUsuario toEntity() {
        SeleccionUsuario e = new SeleccionUsuario();
        e.setId(this.getId());
        e.setRespuesta_usuario(this.transformRespuestaUsuario());
        e.setRespuesta(this.transfomRespuesta());
        e.setSubdimension(this.transforSubdimension());
        return e;
    }
}
