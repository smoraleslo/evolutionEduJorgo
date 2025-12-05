package com.evoedu.backend.entities;

import java.sql.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.format.annotation.DateTimeFormat;

import com.evoedu.backend.User.User;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.dto.NivelEducativoDto;
import com.evoedu.backend.dto.ReporteDto;
import com.evoedu.backend.dto.TipoInstitucionDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table(name = "institucion")
public class Institucion {

    @Id
    private String rbd;

    @Column
    private String nombre;

    @Column
    private Integer cantidad_personal_docente;

    @Column
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fecha_fundacion;

    @Column
    private String correo;

    @Column
    private String sitio_web;

    @Column
    private String direccion;

    @Column
    private Boolean estado;

    @Column
    private String telefono;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinTable(
        name = "institucion_niveleducativo", joinColumns = @JoinColumn(name = "institucion_id", referencedColumnName = "rbd"),
        inverseJoinColumns = @JoinColumn(name = "nivel_educativo_id", referencedColumnName = "id"))
    private Set<NivelEducativo> niveles_educativos  = new HashSet<>();

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "tipo_institucion_id")
    private TipoInstitucion tipo_institucion;

    @OneToMany(mappedBy = "institucion")
    private List<User> users;

    
    @OneToOne(mappedBy = "institucion")
    private Reporte reporte;


     public Institucion(@JsonProperty("rbd") String rbd, 
    					  @JsonProperty("nombre") String nombre,
    					  @JsonProperty("cantidad_personal_docente") Integer cantidad_personal_docente,
    					  @JsonProperty("fecha_fundacion") Date fecha_fundacion,
    					  @JsonProperty("correo") String correo,
    					  @JsonProperty("sitio_web") String sitio_web,
                          @JsonProperty("direccion") String direccion,
                          @JsonProperty("estado") Boolean estado,
                          @JsonProperty("telefono") String telefono,
                          @JsonProperty("tipo_institucion")TipoInstitucion tipo_institucion          
                          ) {
        super();
        this.rbd = rbd;
        this.nombre = nombre;
        this.cantidad_personal_docente = cantidad_personal_docente;
        this.fecha_fundacion = fecha_fundacion;
        this.correo = correo;
        this.sitio_web = sitio_web;
        this.direccion = direccion;
        this.estado = estado;
        this.telefono = telefono;
        this.tipo_institucion = tipo_institucion;

    }

    public TipoInstitucionDto transformTipoInstitucionDto(){
        TipoInstitucionDto dto = new TipoInstitucionDto();
        if (this.tipo_institucion==null){
            return null;
        }else{
        dto.setId(this.tipo_institucion.getId());
        dto.setNombre(this.tipo_institucion.getNombre());}
        return dto;
    }

    public Set<NivelEducativoDto> transformNivelesEducativosDtos() {
        return this.niveles_educativos.stream()
                                  .map(NivelEducativo::toDto)
                                  .collect(Collectors.toSet());
    }

    public ReporteDto transformReporteDto(){
        if (this.reporte==null){
            return null;
        }
        ReporteDto dto = new ReporteDto();
        dto.setId(this.reporte.getId());
        dto.setCantidad_respuestas(this.reporte.getCantidad_respuestas());
        dto.setCategoria_madurez(this.reporte.transformCategoriaMadurezDto());
        dto.setFecha(this.reporte.getFecha());
        dto.setIndicador_nivel_madurez(this.reporte.getIndicador_nivel_madurez());
        dto.setPeriodo(this.reporte.getPeriodo());
        dto.setRespuestas_por_periodo(this.reporte.getRespuestas_por_periodo());
        dto.setPuntajes_dimensiones(this.getReporte().transformPuntajesDimensionDtos());
        return dto;
    }


    public InstitucionDto toDto() {
        InstitucionDto dto = new InstitucionDto();
        dto.setRbd(this.getRbd());
        dto.setNombre(this.getNombre());
        dto.setCantidad_personal_docente(this.getCantidad_personal_docente());
        dto.setFecha_fundacion(this.getFecha_fundacion());
        dto.setCorreo(this.getCorreo());
        dto.setSitio_web(this.getSitio_web());
        dto.setDireccion(this.getDireccion());
        dto.setEstado(this.getEstado());
        dto.setTelefono(this.getTelefono());
        dto.setTipo_institucion(this.transformTipoInstitucionDto());
        dto.setReporte(this.transformReporteDto());
        return dto;
    }



}
