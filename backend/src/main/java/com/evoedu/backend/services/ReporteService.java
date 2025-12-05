package com.evoedu.backend.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.CategoriaDeMadurezDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.dto.ReporteDto;
import com.evoedu.backend.entities.Reporte;
import com.evoedu.backend.repositories.IReporteRepository;

@Service
@Transactional
public class ReporteService {

    @Autowired
    IReporteRepository data;


    public List<ReporteDto> findAll(String key){
        if(key != null) {
			List<Reporte> listE = (List<Reporte>) data.findAll(key);
			List<ReporteDto> listDto = new ArrayList<>();
			for (Reporte e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Reporte> listE = (List<Reporte>) data.findAll();
		List<ReporteDto> listDto = new ArrayList<>();
		for (Reporte e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<ReporteDto> findById(Long id){
        Optional<Reporte> oe = data.findById(id);
        Reporte e = oe.get();
        ReporteDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public ReporteDto save(ReporteDto dto){
        Reporte e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(ReporteDto dto){
        data.delete(dto.toEntity());
    }

    public ReporteDto createReporteToInstitucion(InstitucionDto institucion, CategoriaDeMadurezDto categoriaDeMadurez) {
        Reporte reporte = new Reporte();
        reporte.setCantidad_respuestas(0L);
        reporte.setFecha(LocalDate.now());
        int periodo = (reporte.getFecha().getMonthValue() < 7) ? 1 : 2; // Determina si es el 1er o 2do semestre
        int anio = reporte.getFecha().getYear(); // Obtiene el año actual
        String periodo_x_anio = periodo + "-" + anio;
        reporte.setPeriodo(periodo_x_anio);
        reporte.setIndicador_nivel_madurez(0F);
        reporte.setInstitucion(institucion.toEntity());
        reporte.setCategoria_madurez(categoriaDeMadurez.toEntity());
        reporte.setPeriodo(periodo_x_anio);
        reporte.setRespuestas_por_periodo(new HashMap<>(Map.of(reporte.getPeriodo(), 0))); // Mapa mutable
        Reporte e = data.save(reporte);
        return e.toDto();
    }

}