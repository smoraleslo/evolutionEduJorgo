package com.evoedu.backend.entities;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.format.annotation.DateTimeFormat;

import com.evoedu.backend.User.User;
import com.evoedu.backend.User.UserDto;
import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.dto.PuntajeDimensionDto;
import com.evoedu.backend.dto.RespuestaUsuarioDto;
import com.evoedu.backend.dto.SeleccionUsuarioDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table(name = "respuesta_usuario")
public class RespuestaUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "respuesta_user_puntaje_dimension", joinColumns = @JoinColumn(name="respuesta_usuario_id",referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name= "puntaje_dimension_id",referencedColumnName = "id")
    )
    private List<PuntajeDimension> puntajes_dimension;

    @OneToMany(mappedBy = "respuesta_usuario", cascade = {CascadeType.PERSIST, CascadeType.MERGE} )
    private List<SeleccionUsuario> selecciones_usuario ;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "formulario_id")
    private Formulario formulario;

    public RespuestaUsuario(@JsonProperty("id") Long id, 
                            @JsonProperty("fecha") LocalDate fecha,
                            @JsonProperty("user") User user,
                            @JsonProperty("formulario") Formulario formulario
                            ) {
        this.id = id;
        this.fecha = fecha;
        this.user=user;
        this.formulario=formulario;
    }



    public UserDto transformUserDto(){
        UserDto dto = new UserDto();
        if (this.user==null){
            return null;
        }
        dto.setId(this.user.getId());
        dto.setUsername(this.user.getUsername());
        dto.setEmail(this.user.getEmail());
        dto.setRole(this.user.getRole().name());
        dto.setInstitucion(this.user.transformInstitucionDto());
        dto.setCargo(this.user.transformCargoDto());
        return dto;
    }

    public FormularioDto transformFormularioDto(){
        FormularioDto dto = new FormularioDto();
        if (this.formulario==null){
            return null;
        }
        dto.setId(this.formulario.getId());
        dto.setPlazo(this.formulario.getPlazo());
        dto.setActiva(this.formulario.getActiva());
        dto.setNombre(this.formulario.getNombre());
        return dto;
    }

    public PuntajeDimensionDto transformPuntajeDimensionDto(PuntajeDimension puntajeDimension){
        PuntajeDimensionDto dto = new PuntajeDimensionDto();
        dto.setId(puntajeDimension.getId());
        dto.setDimension(puntajeDimension.transformDimensionDto());
        dto.setPeriodo(puntajeDimension.getPeriodo());
        dto.setPorcentaje(puntajeDimension.getPorcentaje());
        dto.setPuntaje(puntajeDimension.getPuntaje());
        dto.setReporte(puntajeDimension.transfomReporteDto());
        return dto ;
    }

    public List<PuntajeDimensionDto> transformPuntajesDimensionDtos() {
        if (this.puntajes_dimension==null){
            return null;
        }
        return this.puntajes_dimension.stream()
                                  .map(this::transformPuntajeDimensionDto)
                                  .collect(Collectors.toList());
    }

    public SeleccionUsuarioDto transformSeleccionUsuarioDto(SeleccionUsuario seleccionUsuario){
        SeleccionUsuarioDto dto = new SeleccionUsuarioDto();
        dto.setId(seleccionUsuario.getId());
        dto.setRespuesta(seleccionUsuario.transfomRespuestaDto());
        dto.setSubdimension(seleccionUsuario.transforSubdimensionDto());
        return dto;
    }

    public List<SeleccionUsuarioDto> transformSeleccionesUsuarioDtos() {
        if (this.selecciones_usuario == null || this.selecciones_usuario.isEmpty()) {
            return null;
        }
        return this.selecciones_usuario.stream()
                              .map(this::transformSeleccionUsuarioDto)
                              .collect(Collectors.toList());
    }

    public RespuestaUsuarioDto toDto() {
        RespuestaUsuarioDto dto = new RespuestaUsuarioDto();
        dto.setId(this.getId());
        dto.setFecha(this.getFecha());
        dto.setUser(this.transformUserDto());
        dto.setFormulario(this.transformFormularioDto());
        dto.setSelecciones_usuario(this.transformSeleccionesUsuarioDtos());
        return dto;
    }
}
