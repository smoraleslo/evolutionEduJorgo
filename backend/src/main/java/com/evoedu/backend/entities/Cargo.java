package com.evoedu.backend.entities;

import java.util.List;

import com.evoedu.backend.User.User;
import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.FormularioDto;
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
@Table(name = "cargo")
public class Cargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @OneToMany(mappedBy = "cargo",cascade = CascadeType.ALL,orphanRemoval = false)
    private List<User> users;

    @ManyToOne
    @JoinColumn(name = "formulario_id")
    private Formulario formulario;

    public Cargo (@JsonProperty("id") Long id,
                    @JsonProperty("nombre") String nombre,
                    @JsonProperty("formulario") Formulario formulario
                    ){
        this.id=id;
        this.nombre=nombre;
        this.formulario=formulario;
    }

    public FormularioDto transformFormularioDto(){
        if(this.formulario==null){
            return null;
        }
        FormularioDto dto = new FormularioDto();
        dto.setId(this.getFormulario().getId());
        dto.setActiva(this.getFormulario().getActiva());
        dto.setNombre(this.getFormulario().getNombre());
        dto.setPlazo(this.getFormulario().getPlazo());
        dto.setPreguntas(this.getFormulario().transformPreguntasDtos());
        return dto;
    }
    

    public CargoDto toDto(){
        CargoDto dto = new CargoDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setFormulario(this.transformFormularioDto());
        return dto;
    }
}
