package com.evoedu.backend.User;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.entities.Institucion;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user", uniqueConstraints = {@UniqueConstraint(columnNames = {"username"})})
public class User implements UserDetails{
    @Id
    @GeneratedValue
    Long id;
    @Column(nullable = false)
    String username;
    String email;
    String password;
    String verificationCode;
    LocalDateTime verificationExpiration;
    Boolean enabled;
    @Enumerated(EnumType.STRING)
    Role role;
    
    @ManyToOne
    @JoinColumn(name = "institucion_id")
    private Institucion institucion;

    @ManyToOne
    @JoinColumn(name = "cargo_id")
    private Cargo cargo;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_"+role.name()));
    }

    public InstitucionDto transformInstitucionDto() {
        InstitucionDto dto = new InstitucionDto();
        if(this.institucion==null){
            return null;
        }else{
        dto.setRbd(this.institucion.getRbd());
        dto.setNombre(this.institucion.getNombre());
        dto.setCantidad_personal_docente(this.institucion.getCantidad_personal_docente());
        dto.setFecha_fundacion(this.institucion.getFecha_fundacion());
        dto.setCorreo(this.institucion.getCorreo());
        dto.setSitio_web(this.institucion.getSitio_web());
        dto.setDireccion(this.institucion.getDireccion());
        dto.setEstado(this.institucion.getEstado());
        dto.setTelefono(this.institucion.getTelefono());
        dto.setReporte(this.institucion.transformReporteDto());}
        return dto;
    }

    public CargoDto transformCargoDto(){
        CargoDto dto = new CargoDto();
        if(this.cargo==null){
            return null;
        }else{
        dto.setId(this.cargo.getId());
        dto.setNombre(this.cargo.getNombre());
        dto.setFormulario(this.cargo.transformFormularioDto());
        }
        return dto;
    }

    public UserDto toDto() {
        return new UserDto(
            this.getId(),
            this.getUsername(), 
            this.getEmail(), 
            this.getRole().name(),
            this.transformInstitucionDto(),
            this.transformCargoDto());
    }
    
}
