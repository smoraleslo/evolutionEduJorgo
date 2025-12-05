package com.evoedu.backend.Auth;

import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.InstitucionDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    String username;
    String email;
    String password;

    InstitucionDto institucion;
    CargoDto cargo;
}
