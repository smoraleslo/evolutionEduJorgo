package com.evoedu.backend.dto;

import com.evoedu.backend.entities.Dimension;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.entities.Reporte;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class PuntajeDimensionDto {

    private Long id;
    private Float puntaje;
    private double porcentaje;
    private String periodo;
    private ReporteDto reporte;
    private DimensionDto dimension;

    public Reporte transfomReporte(){
        Reporte e = new Reporte();
        if (this.reporte==null){
            return null;
        }else{
        e.setId(this.reporte.getId());
        e.setFecha(this.reporte.getFecha());
        e.setCantidad_respuestas(this.reporte.getCantidad_respuestas());
        e.setIndicador_nivel_madurez(this.reporte.getIndicador_nivel_madurez());
        e.setInstitucion(this.reporte.transformInstitucion());
        e.setCategoria_madurez(this.reporte.transformCategoriaMadurez());
        }
        return e;
    }
    public Dimension transformDimension(){
        Dimension e = new Dimension();
        if(this.dimension==null){
            return null;
        }
        e.setId(this.dimension.getId());
        e.setNombre(this.dimension.getNombre());
        e.setPuntaje(this.dimension.getPuntaje());
        e.setDefinicion(this.dimension.getDefinicion());
        return e;
    }

    public PuntajeDimension toEntity() {
        PuntajeDimension e = new PuntajeDimension();
        e.setId(this.getId());
        e.setPuntaje(this.getPuntaje());
        e.setPorcentaje(this.getPorcentaje());
        e.setPeriodo(this.getPeriodo());
        e.setReporte(this.transfomReporte());
        e.setDimension(this.transformDimension());
        return e;
    }
}
