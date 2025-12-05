package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.entities.Formulario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class CargoDto {

    private Long id;
    private String nombre;
    private FormularioDto formulario;

    public Formulario transformFormulario(){
        if (this.getFormulario()== null){
            return null;
        }
        Formulario e = new Formulario();
        e.setId(this.getFormulario().getId());
        e.setActiva(this.getFormulario().getActiva());
        e.setNombre(this.getFormulario().getNombre());
        e.setPlazo(this.getFormulario().getPlazo());
        return e;
    }

    public Cargo toEntity(){
        Cargo e = new Cargo();
        e.setId(this.getId());
        e.setNombre(this.getNombre());
        e.setFormulario(this.transformFormulario());
        return e;
    }

}
