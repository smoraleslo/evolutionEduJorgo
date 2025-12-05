package com.evoedu.frontend.dto;

import java.sql.Date;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class InstitucionDto {

    private String rbd;
    private String nombre;
    private Integer cantidad_personal_docente;
    private Date fecha_fundacion;
    private String correo;
    private String sitio_web;
    private String direccion;
    private Boolean estado;
    private String telefono;
    private ReporteDto reporte;
    private Set<String> niveles_educativos_ids;
    private Set<NivelEducativoDto> niveles_educativos;
    private String tipo_institucion_id;
    private TipoInstitucionDto tipo_institucion;
    private Set<String> administradores_id;
    private Set<AdministradorDto> administradores;

}
