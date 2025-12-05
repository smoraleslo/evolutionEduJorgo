package com.evoedu.backend.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.dto.PuntajeDimensionDto;
import com.evoedu.backend.dto.ReporteDto;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.repositories.IPuntajeDimensionRepository;

@Service
@Transactional
public class PuntajeDimensionService {

    @Autowired
    IPuntajeDimensionRepository data;

    public List<PuntajeDimensionDto> findAll(String key){
        if(key != null) {
			List<PuntajeDimension> listE = (List<PuntajeDimension>) data.findAll(key);
			List<PuntajeDimensionDto> listDto = new ArrayList<>();
			for (PuntajeDimension e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<PuntajeDimension> listE = (List<PuntajeDimension>) data.findAll();
		List<PuntajeDimensionDto> listDto = new ArrayList<>();
		for (PuntajeDimension e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<PuntajeDimensionDto> findById(Long id){
        Optional<PuntajeDimension> oe = data.findById(id);
        PuntajeDimension e = oe.get();
        PuntajeDimensionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public PuntajeDimensionDto save(PuntajeDimensionDto dto){
        PuntajeDimension e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(PuntajeDimensionDto dto){
        data.delete(dto.toEntity());
    }

    public ReporteDto crearPuntajesDeDimensionToReporte(List<DimensionDto> lDimensiones, ReporteDto reporte) {
        List<PuntajeDimensionDto> lPuntajesDimension = new ArrayList<>();
        for (DimensionDto dimension : lDimensiones){
            PuntajeDimensionDto puntajeDimension= new PuntajeDimensionDto();
            puntajeDimension.setDimension(dimension);
            puntajeDimension.setReporte(reporte);
            puntajeDimension.setPuntaje(0f);
            puntajeDimension.setPorcentaje(0f);
            LocalDate fechaActual = LocalDate.now();
                int periodo = (fechaActual.getMonthValue() < 7) ? 1 : 2; 
                int anio = fechaActual.getYear(); 
                String periodoConAnio = periodo + "-" + anio;
            puntajeDimension.setPeriodo(periodoConAnio);
            data.save(puntajeDimension.toEntity());
            lPuntajesDimension.add(puntajeDimension);
        }
        reporte.setPuntajes_dimensiones(lPuntajesDimension);
        return reporte;   
    }



}
