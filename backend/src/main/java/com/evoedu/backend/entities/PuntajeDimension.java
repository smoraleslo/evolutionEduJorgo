package com.evoedu.backend.entities;

import java.util.List;

import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.dto.PuntajeDimensionDto;
import com.evoedu.backend.dto.ReporteDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table(name= "puntaje_dimension")
public class PuntajeDimension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Float puntaje;

    @Column
    private double porcentaje;

    @Column
    private String periodo;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "reporte_id")
    private Reporte reporte;

    @ManyToMany(mappedBy = "puntajes_dimension")
    private List<RespuestaUsuario> respuestas_usuario;

    @ManyToOne
    @JoinColumn(name = "dimension_id")
    private Dimension dimension;



    public PuntajeDimension(@JsonProperty("id") Long id,
                          @JsonProperty("puntaje") Float puntaje,
                          @JsonProperty("porcentaje") double porcentaje, 
                          @JsonProperty("periodo") String periodo,
                          @JsonProperty("reporte") Reporte reporte,
                          @JsonProperty("dimension") Dimension dimension
                          ) {
        this.id = id;
        this.puntaje = puntaje;
        this.porcentaje=porcentaje;
        this.periodo = periodo;
        this.reporte=reporte;
        this.dimension=dimension;
    }

    public ReporteDto transfomReporteDto(){
        ReporteDto dto = new ReporteDto();
        if (this.reporte==null){
            return null;
        }else{
        dto.setId(this.reporte.getId());
        dto.setFecha(this.reporte.getFecha());
        dto.setCantidad_respuestas(this.reporte.getCantidad_respuestas());
        dto.setIndicador_nivel_madurez(this.reporte.getIndicador_nivel_madurez());
        dto.setInstitucion(this.reporte.transformInstitucionDto());
        dto.setCategoria_madurez(this.reporte.transformCategoriaMadurezDto());
        }
        return dto;
    }

    public DimensionDto transformDimensionDto(){
        DimensionDto dto = new DimensionDto();
        if(this.dimension==null){
            return null;
        }
        dto.setId(this.dimension.getId());
        dto.setNombre(this.dimension.getNombre());
        dto.setPuntaje(this.dimension.getPuntaje());
        dto.setDefinicion(this.dimension.getDefinicion());
        return dto;
    }
    
    public PuntajeDimensionDto toDto() {
        PuntajeDimensionDto dto = new PuntajeDimensionDto();
        dto.setId(this.getId());
        dto.setPuntaje(this.getPuntaje());
        dto.setPorcentaje(this.getPorcentaje());
        dto.setPeriodo(this.getPeriodo());
        dto.setReporte(this.transfomReporteDto());
        dto.setDimension(this.transformDimensionDto());
        return dto;
    }

}
