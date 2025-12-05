package com.evoedu.backend.entities;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.SequenceGenerator;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@MappedSuperclass
public abstract class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "usuario_seq", sequenceName = "usuario_seq", allocationSize = 1)
    private Long id;

    @Column
    private String correo;

    @Column
    private String contrasegna;

    @Column
    private String telefono;

    public Usuario(
            @JsonProperty("id") Long id,
            @JsonProperty("correo") String correo,
            @JsonProperty("contrasegna") String contrasegna,
            @JsonProperty("telefono") String telefono) {
        this.id = id;
        this.correo = correo;
        this.contrasegna = contrasegna;
        this.telefono = telefono;
    }

}
