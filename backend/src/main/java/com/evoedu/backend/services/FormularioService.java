package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.repositories.IFormularioRepository;

@Service
@Transactional
public class FormularioService {

    @Autowired
    IFormularioRepository data;

    public List<FormularioDto> findAll(String key){
        if(key != null) {
			List<Formulario> listE = (List<Formulario>) data.findAll(key);
			List<FormularioDto> listDto = new ArrayList<>();
			for (Formulario e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Formulario> listE = (List<Formulario>) data.findAll();
		List<FormularioDto> listDto = new ArrayList<>();
		for (Formulario e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<FormularioDto> findById(Long id){
        Optional<Formulario> oe = data.findById(id);
        Formulario e = oe.get();
        FormularioDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public FormularioDto save(FormularioDto dto){
        Formulario e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(FormularioDto dto){
        data.delete(dto.toEntity());
    }

}