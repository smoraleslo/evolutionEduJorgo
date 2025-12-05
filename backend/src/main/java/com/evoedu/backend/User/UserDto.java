package com.evoedu.backend.User;

import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.entities.Institucion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    Long id;
    String username;
    String email;
    String role;

    InstitucionDto institucion;
    CargoDto cargo;

    public Institucion transformInstitucion() {
        Institucion e = new Institucion();
        if(this.institucion==null){
            return null;
        }else{
        e.setRbd(this.institucion.getRbd());
        e.setNombre(this.institucion.getNombre());
        e.setCantidad_personal_docente(this.institucion.getCantidad_personal_docente());
        e.setFecha_fundacion(this.institucion.getFecha_fundacion());
        e.setCorreo(this.institucion.getCorreo());
        e.setSitio_web(this.institucion.getSitio_web());
        e.setDireccion(this.institucion.getDireccion());
        e.setEstado(this.institucion.getEstado());
        e.setTelefono(this.institucion.getTelefono());}
        return e;
    }

    public Cargo transformCargo(){
        Cargo e = new Cargo();
        if(this.cargo==null){
            return null;
        }else{
        e.setId(this.cargo.getId());
        e.setNombre(this.cargo.getNombre());
        e.setFormulario(this.cargo.transformFormulario());}
        return e;
    }

    public User toEntity(){
        User e = new User();
        e.setId(this.getId());
        e.setUsername(this.getUsername());
        e.setEmail(this.getEmail());
        e.setRole(Role.valueOf(this.getRole()));
        e.setInstitucion(this.transformInstitucion());
        e.setCargo(this.transformCargo());
        return e;
    }
}

