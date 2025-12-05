package com.evoedu.backend.entities;

import java.util.List;
import java.util.stream.Collectors;

import com.evoedu.backend.dto.CategoriaDeMadurezDto;
import com.evoedu.backend.dto.ReporteDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table(name="categoria_de_madurez")
public class CategoriaDeMadurez {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private Float rango_inferior;

    @Column
    private Float rango_superior;

    @Column(length = 500)
    @Lob
    private String descripcion;
    
    @OneToMany(mappedBy = "categoria_madurez")
    private List<Reporte> reportes;

    public CategoriaDeMadurez(@JsonProperty("id") Long id, 
                              @JsonProperty("nombre") String nombre,
                              @JsonProperty("rango_inferior") Float rango_inferior,
                              @JsonProperty("rango_superior") Float rango_superior,
                              @JsonProperty("descripcion") String descripcion
                              ) {
        this.id = id;
        this.nombre = nombre;
        this.rango_inferior=rango_inferior;
        this.rango_superior=rango_superior;
        this.descripcion=descripcion;
    }

    public ReporteDto transfomReporteDto(Reporte reporte){
        ReporteDto dto = new ReporteDto();
        if (reporte==null){
            return null;
        }else{
        dto.setId(reporte.getId());
        dto.setFecha(reporte.getFecha());
        dto.setCantidad_respuestas(reporte.getCantidad_respuestas());
        dto.setIndicador_nivel_madurez(reporte.getIndicador_nivel_madurez());
        dto.setInstitucion(reporte.transformInstitucionDto());
        }
        return dto;
    }

    public List<ReporteDto> transformReportesDtos() {
        if (this.reportes == null || this.reportes.isEmpty()) {
            return null;
        }
        return this.reportes.stream()
                              .map(this::transfomReporteDto)
                              .collect(Collectors.toList());
    }
    
    public CategoriaDeMadurezDto toDto() {
        CategoriaDeMadurezDto dto = new CategoriaDeMadurezDto();
        dto.setId(this.getId());
        dto.setNombre(this.getNombre());
        dto.setRango_inferior(this.getRango_inferior());
        dto.setRango_superior(this.getRango_superior());
        dto.setDescripcion(this.getDescripcion());
        return dto;
    }
    
}
