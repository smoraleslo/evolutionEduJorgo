package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.CategoriaDeMadurezDto;
import com.evoedu.backend.entities.CategoriaDeMadurez;
import com.evoedu.backend.repositories.ICategoriaDeMadurezRepository;

@Service
@Transactional
public class CategoriaDeMadurezService {

    @Autowired
    ICategoriaDeMadurezRepository data;

    public List<CategoriaDeMadurezDto> findAll(String key){
        if(key != null) {
			List<CategoriaDeMadurez> listE = (List<CategoriaDeMadurez>) data.findAll(key);
			List<CategoriaDeMadurezDto> listDto = new ArrayList<>();
			for (CategoriaDeMadurez e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<CategoriaDeMadurez> listE = (List<CategoriaDeMadurez>) data.findAll();
		List<CategoriaDeMadurezDto> listDto = new ArrayList<>();
		for (CategoriaDeMadurez e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<CategoriaDeMadurezDto> findById(Long id){
        Optional<CategoriaDeMadurez> oe = data.findById(id);
        CategoriaDeMadurez e = oe.get();
        CategoriaDeMadurezDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public CategoriaDeMadurezDto save(CategoriaDeMadurezDto dto){
        CategoriaDeMadurez e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(CategoriaDeMadurezDto dto){
        data.delete(dto.toEntity());
    }

}
