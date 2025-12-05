package com.evoedu.backend.dto;

import java.sql.Date;
import java.util.Set;
import java.util.stream.Collectors;

import com.evoedu.backend.entities.Institucion;
import com.evoedu.backend.entities.NivelEducativo;
import com.evoedu.backend.entities.Reporte;
import com.evoedu.backend.entities.TipoInstitucion;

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
    private Set<NivelEducativoDto> niveles_educativos;
    private TipoInstitucionDto tipo_institucion;

    public TipoInstitucion transformTipoInstitucion(){
        TipoInstitucion e = new TipoInstitucion();
        if (this.tipo_institucion== null){
            return null;
        }else{
        e.setId(this.tipo_institucion.getId());
        e.setNombre(this.tipo_institucion.getNombre());}
        return e;
    }



    public Set<NivelEducativo> transformNivelesEducativos() {
        return this.niveles_educativos.stream()
                                  .map(NivelEducativoDto::toEntity)
                                  .collect(Collectors.toSet());
    }

    public Reporte transformReporte(){
        if (this.reporte==null){
            return null;
        }
        Reporte e = new Reporte();
        e.setId(this.reporte.getId());
        e.setCantidad_respuestas(this.reporte.getCantidad_respuestas());
        e.setCategoria_madurez(this.reporte.transformCategoriaMadurez());
        e.setFecha(this.reporte.getFecha());
        e.setIndicador_nivel_madurez(this.reporte.getIndicador_nivel_madurez());
        e.setPeriodo(this.reporte.getPeriodo());
        e.setRespuestas_por_periodo(this.reporte.getRespuestas_por_periodo());
        e.setPuntajes_dimensiones(this.getReporte().transformPuntajesDimension());
        return e;
    }

    public Institucion toEntity() {
        Institucion e = new Institucion();
        e.setRbd(this.getRbd());
        e.setNombre(this.getNombre());
        e.setCantidad_personal_docente(this.getCantidad_personal_docente());
        e.setFecha_fundacion(this.getFecha_fundacion());
        e.setCorreo(this.getCorreo());
        e.setSitio_web(this.getSitio_web());
        e.setDireccion(this.getDireccion());
        e.setEstado(this.getEstado());
        e.setTelefono(this.getTelefono());
        e.setTipo_institucion(this.transformTipoInstitucion());
        e.setReporte(this.transformReporte());
        return e;
    }

}
