package com.evoedu.backend.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.User.Role;
import com.evoedu.backend.User.User;
import com.evoedu.backend.User.UserDto;
import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.entities.RespuestaUsuario;
import com.evoedu.backend.entities.SeleccionUsuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor@AllArgsConstructor
public class RespuestaUsuarioDto {

    private Long id;
    private LocalDate fecha;
    private UserDto user;
    private List<PuntajeDimensionDto> puntajes_dimension;
    private FormularioDto formulario;
    private List<SeleccionUsuarioDto> selecciones_usuario ;




    public User transformUser(){
        User e = new User();
        if (this.user==null){
            return null;
        }
        e.setId(this.user.getId());
        e.setUsername(this.user.getUsername());
        e.setEmail(this.user.getEmail());
        e.setRole(Role.valueOf(this.user.getRole().toUpperCase()));
        e.setInstitucion(this.user.transformInstitucion());
        e.setCargo(this.user.transformCargo());
        return e;
    }

    public PuntajeDimension transformPuntajeDimension(PuntajeDimensionDto puntajeDimension){
        PuntajeDimension e = new PuntajeDimension();
        e.setId(puntajeDimension.getId());
        e.setDimension(puntajeDimension.transformDimension());
        e.setPeriodo(puntajeDimension.getPeriodo());
        e.setPorcentaje(puntajeDimension.getPorcentaje());
        e.setPuntaje(puntajeDimension.getPuntaje());
        e.setReporte(puntajeDimension.transfomReporte());
        return e ;
    }

    public List<PuntajeDimension> transformPuntajesDimension() {
        if (this.puntajes_dimension==null){
            return null;
        }
        return this.puntajes_dimension.stream()
                                  .map(this::transformPuntajeDimension)
                                  .collect(Collectors.toList());
    }

    public Formulario transformFormulario(){
        Formulario e = new Formulario();
        if (this.formulario==null){
            return null;
        }
        e.setId(this.formulario.getId());
        e.setPlazo(this.formulario.getPlazo());
        e.setActiva(this.formulario.getActiva());
        e.setNombre(this.formulario.getNombre());
        return e;
    }

    public SeleccionUsuario transformSeleccionUsuario(SeleccionUsuarioDto seleccionUsuario){
        SeleccionUsuario e = new SeleccionUsuario();
        e.setId(seleccionUsuario.getId());
        e.setRespuesta(seleccionUsuario.transfomRespuesta());
        //e.setSubdimension(seleccionUsuario.transforSubdimension());
        return e;
    }

    public List<SeleccionUsuario> transformSeleccionesUsuario() {
        if (this.selecciones_usuario == null || this.selecciones_usuario.isEmpty()) {
            return null;
        }
        return this.selecciones_usuario.stream()
                              .map(this::transformSeleccionUsuario)
                              .collect(Collectors.toList());
    }


    public RespuestaUsuario toEntity() {
        RespuestaUsuario e = new RespuestaUsuario();
        e.setId(this.getId());
        e.setFecha(this.getFecha());
        e.setUser(this.transformUser());
        e.setFormulario(this.transformFormulario());
        e.setSelecciones_usuario(this.transformSeleccionesUsuario());
        return e;
    }

}
