package com.evoedu.backend.entities;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.format.annotation.DateTimeFormat;

import com.evoedu.backend.dto.CategoriaDeMadurezDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.dto.PuntajeDimensionDto;
import com.evoedu.backend.dto.ReporteDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor
@Entity
@Table (name = "reporte")
public class Reporte {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate fecha;

    @Column
    private Long cantidad_respuestas;

    @Column
    private String periodo;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "respuestas_por_periodo", 
        joinColumns = @JoinColumn(name = "reporte_id")
    )
    @MapKeyColumn(name = "periodo")
    @Column(name = "cantidad_respuestas")
    private Map<String, Integer> respuestas_por_periodo = new HashMap<>();

    @Column
    private Float indicador_nivel_madurez;
    
    @OneToOne
    @JoinColumn(name = "institucion_id")
    private Institucion institucion;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "categoria_madurez_id")
    private CategoriaDeMadurez categoria_madurez;

    @OneToMany(mappedBy = "reporte")
    private List<PuntajeDimension> puntajes_dimensiones;
    
    public Reporte (@JsonProperty("id") Long id,
                    @JsonProperty("fecha") LocalDate fecha,
                    @JsonProperty ("cantidad_repuestas") Long cantidad_respuestas,
                    @JsonProperty ("periodo") String periodo,
                    @JsonProperty ("respuestas_por_periodo") Map<String, Integer> respuestas_por_periodo,
                    @JsonProperty("indicador_nivel_madurez") Float indicador_nivel_madurez,
                    @JsonProperty("institucion") Institucion institucion,
                    @JsonProperty("categoria_madurez") CategoriaDeMadurez categoria_madurez
                    ){
        super();
        this.id = id;
        this.fecha = fecha;
        this.cantidad_respuestas = cantidad_respuestas;
        this.periodo=periodo;
        this.respuestas_por_periodo=respuestas_por_periodo;
        this.indicador_nivel_madurez = indicador_nivel_madurez;
        this.institucion= institucion;
        this.categoria_madurez=categoria_madurez;
    }

    public InstitucionDto transformInstitucionDto() {
        InstitucionDto dto = new InstitucionDto();
        dto.setRbd(this.institucion.getRbd());
        dto.setNombre(this.institucion.getNombre());
        dto.setCantidad_personal_docente(this.institucion.getCantidad_personal_docente());
        dto.setFecha_fundacion(this.institucion.getFecha_fundacion());
        dto.setCorreo(this.institucion.getCorreo());
        dto.setSitio_web(this.institucion.getSitio_web());
        dto.setDireccion(this.institucion.getDireccion());
        dto.setEstado(this.institucion.getEstado());
        dto.setTelefono(this.institucion.getTelefono());
        dto.setTipo_institucion(this.institucion.transformTipoInstitucionDto());
        return dto;
    }


    public CategoriaDeMadurezDto transformCategoriaMadurezDto(){
        CategoriaDeMadurezDto dto = new CategoriaDeMadurezDto();
        if (this.categoria_madurez==null){
            return null;
        }
        dto.setId(this.categoria_madurez.getId());
        dto.setNombre(this.categoria_madurez.getNombre());
        dto.setRango_inferior(this.categoria_madurez.getRango_inferior());
        dto.setRango_superior(this.categoria_madurez.getRango_superior());
        dto.setDescripcion(this.categoria_madurez.getDescripcion());
        return dto;
    }


    public PuntajeDimensionDto transformPuntajeDimensionDto(PuntajeDimension puntajeDimension){
        PuntajeDimensionDto dto = new PuntajeDimensionDto();
        dto.setId(puntajeDimension.getId());
        dto.setDimension(puntajeDimension.transformDimensionDto());
        dto.setPeriodo(puntajeDimension.getPeriodo());
        dto.setPorcentaje(puntajeDimension.getPorcentaje());
        dto.setPuntaje(puntajeDimension.getPuntaje());
        return dto;
    }

    public List<PuntajeDimensionDto> transformPuntajesDimensionDtos() {
        if (this.puntajes_dimensiones == null || this.puntajes_dimensiones.isEmpty()) {
            return null;
        }
        return this.puntajes_dimensiones.stream()
                              .map(this::transformPuntajeDimensionDto)
                              .collect(Collectors.toList());
    }

    public ReporteDto toDto() {
        ReporteDto dto = new ReporteDto();
        dto.setId(this.getId());
        dto.setFecha(this.getFecha());
        dto.setCantidad_respuestas(this.getCantidad_respuestas());
        dto.setRespuestas_por_periodo(this.getRespuestas_por_periodo());
        dto.setIndicador_nivel_madurez(this.getIndicador_nivel_madurez());
        dto.setInstitucion(this.transformInstitucionDto());
        dto.setCategoria_madurez(this.transformCategoriaMadurezDto());
        dto.setPuntajes_dimensiones(this.transformPuntajesDimensionDtos());
        return dto; 
    }




}
