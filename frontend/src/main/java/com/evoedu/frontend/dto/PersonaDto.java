package com.evoedu.frontend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data @EqualsAndHashCode(callSuper = true) @NoArgsConstructor@AllArgsConstructor
public class PersonaDto extends UsuarioDto{

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String rut;
    private String institucion_id;
    private InstitucionDto institucion;
    private String reporte_id;
    private ReporteDto reporte;
    private String cargo_id;
    private CargoDto cargo;
}
