package com.evoedu.backend.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.services.CargoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("cargo")
public class CargoController {

    @Autowired
    private CargoService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<CargoDto> addCargo(@Valid @NonNull @RequestBody CargoDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<CargoDto>>  getAllCargos(String key) {
        List<CargoDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<CargoDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<CargoDto> getCargoById(@PathVariable("id") Long id) {
    	Optional<CargoDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			CargoDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<CargoDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<CargoDto> updateCargoById(@Valid @NonNull @RequestBody CargoDto dto) {
        Optional<CargoDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<CargoDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<CargoDto> deleteCargoById(@PathVariable("id") Long id) {
        Optional<CargoDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	CargoDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<CargoDto>(HttpStatus.NO_CONTENT);
    }
}