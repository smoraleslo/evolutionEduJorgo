package com.evoedu.frontend.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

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
@JsonPropertyOrder({ "id", "username", "email", "firstname", "lastname", "role", "institucion", "cargo" })
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String firstname;
    private String lastname;
    private String role;

    private InstitucionDto institucion;
    private CargoDto cargo;
    
}