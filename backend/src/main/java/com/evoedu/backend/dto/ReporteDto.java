package com.evoedu.backend.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.evoedu.backend.entities.CategoriaDeMadurez;
import com.evoedu.backend.entities.Institucion;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.entities.Reporte;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class ReporteDto {
    private Long id;
    private LocalDate fecha;
    private Long cantidad_respuestas;
    private String periodo;
    private Map<String, Integer> respuestas_por_periodo;
    private Float indicador_nivel_madurez;
    private InstitucionDto institucion;
    private CategoriaDeMadurezDto categoria_madurez;
    private List<PuntajeDimensionDto> puntajes_dimensiones;

    public Institucion transformInstitucion() {
        Institucion e = new Institucion();
        e.setRbd(this.institucion.getRbd());
        e.setNombre(this.institucion.getNombre());
        e.setCantidad_personal_docente(this.institucion.getCantidad_personal_docente());
        e.setFecha_fundacion(this.institucion.getFecha_fundacion());
        e.setCorreo(this.institucion.getCorreo());
        e.setSitio_web(this.institucion.getSitio_web());
        e.setDireccion(this.institucion.getDireccion());
        e.setEstado(this.institucion.getEstado());
        e.setTelefono(this.institucion.getTelefono());
        e.setTipo_institucion(this.institucion.transformTipoInstitucion());
        return e;
    }


    public CategoriaDeMadurez transformCategoriaMadurez(){
        CategoriaDeMadurez e = new CategoriaDeMadurez();
        if (this.categoria_madurez==null){
            return null;
        }
        e.setId(this.categoria_madurez.getId());
        e.setNombre(this.categoria_madurez.getNombre());
        e.setRango_inferior(this.categoria_madurez.getRango_inferior());
        e.setRango_superior(this.categoria_madurez.getRango_superior());
        e.setDescripcion(this.categoria_madurez.getDescripcion());
        return e;
    }

    public PuntajeDimension transformPuntajeDimension(PuntajeDimensionDto puntajeDimension){
        PuntajeDimension e = new PuntajeDimension();
        e.setId(puntajeDimension.getId());
        e.setDimension(puntajeDimension.transformDimension());
        e.setPeriodo(puntajeDimension.getPeriodo());
        e.setPorcentaje(puntajeDimension.getPorcentaje());
        e.setPuntaje(puntajeDimension.getPuntaje());
        return e;
    }

    public List<PuntajeDimension> transformPuntajesDimension() {
        if (this.puntajes_dimensiones == null || this.puntajes_dimensiones.isEmpty()) {
            return null;
        }
        return this.puntajes_dimensiones.stream()
                              .map(this::transformPuntajeDimension)
                              .collect(Collectors.toList());
    }

    public Reporte toEntity() {
        Reporte e = new Reporte();
        e.setId(this.getId());
        e.setFecha(this.getFecha());
        e.setCantidad_respuestas(this.getCantidad_respuestas());
        e.setPeriodo(this.getPeriodo());
        e.setRespuestas_por_periodo(this.getRespuestas_por_periodo());
        e.setIndicador_nivel_madurez(this.getIndicador_nivel_madurez());
        e.setInstitucion(this.transformInstitucion());
        e.setCategoria_madurez(this.transformCategoriaMadurez());
        e.setPuntajes_dimensiones(this.transformPuntajesDimension());
        return e;
    }

}
