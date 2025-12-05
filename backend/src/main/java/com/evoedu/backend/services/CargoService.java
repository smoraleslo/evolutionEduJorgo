package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.entities.Cargo;
import com.evoedu.backend.repositories.ICargoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CargoService {

    @Autowired
    ICargoRepository data;

    public List<CargoDto> findAll(String key){
        if(key != null) {
			List<Cargo> listE = (List<Cargo>) data.findAll(key);
			List<CargoDto> listDto = new ArrayList<>();
			for (Cargo e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Cargo> listE = (List<Cargo>) data.findAll();
		List<CargoDto> listDto = new ArrayList<>();
		for (Cargo e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<CargoDto> findById(Long id){
        Optional<Cargo> oe = data.findById(id);
        Cargo e = oe.get();
        CargoDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public CargoDto save(CargoDto dto){
        Cargo e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(CargoDto dto){
        data.delete(dto.toEntity());
    }

}