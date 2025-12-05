package com.evoedu.frontend.Auth;

import com.evoedu.frontend.dto.CargoDto;
import com.evoedu.frontend.dto.InstitucionDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDto {
    String username;
    String email;
    String password;


    String institucionId;
    InstitucionDto institucion;
    
    String cargoId;
    CargoDto cargo;
    
}
