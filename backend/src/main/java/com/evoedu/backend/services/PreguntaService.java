package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.PreguntaDto;
import com.evoedu.backend.entities.Pregunta;
import com.evoedu.backend.repositories.IPreguntaRepository;

@Service
@Transactional
public class PreguntaService {

    @Autowired
    IPreguntaRepository data;

    public List<PreguntaDto> findAll(String key){
        if(key != null) {
            List<Pregunta> listE = (List<Pregunta>) data.findAll(key);
            List<PreguntaDto> listDto = new ArrayList<>();
            for (Pregunta e : listE) {
                listDto.add(e.toDto());
            }
            return listDto;		
        }
        List<Pregunta> listE = (List<Pregunta>) data.findAll();
        List<PreguntaDto> listDto = new ArrayList<>();
        for (Pregunta e : listE) {
            listDto.add(e.toDto());
        }
        return listDto;	
    }

    public Optional<PreguntaDto> findById(Long id){
        Optional<Pregunta> oe = data.findById(id);
        Pregunta e = oe.get();
        PreguntaDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public PreguntaDto save(PreguntaDto dto){
        Pregunta e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(PreguntaDto dto){
        data.delete(dto.toEntity());
    }
}
