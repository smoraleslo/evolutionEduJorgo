package com.evoedu.backend.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.PuntajeDimensionDto;
import com.evoedu.backend.services.PuntajeDimensionService;

import jakarta.validation.Valid;
import lombok.NonNull;

@RestController
@RequestMapping("puntaje_dimension")
public class PuntajeDimensionController {

    @Autowired
    private PuntajeDimensionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<PuntajeDimensionDto> addNivelDeMadurez(@Valid @NonNull @RequestBody PuntajeDimensionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<PuntajeDimensionDto>>  getAllNivelDeMadurezes(String key) {
        List<PuntajeDimensionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<PuntajeDimensionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<PuntajeDimensionDto> getNivelDeMadurezById(@PathVariable("id") Long id) {
    	Optional<PuntajeDimensionDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			PuntajeDimensionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<PuntajeDimensionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<PuntajeDimensionDto> updateNivelDeMadurezById(@Valid @NonNull @RequestBody PuntajeDimensionDto dto) {
        Optional<PuntajeDimensionDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<PuntajeDimensionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<PuntajeDimensionDto> deleteNivelDeMadurezById(@PathVariable("id") Long id) {
        Optional<PuntajeDimensionDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	PuntajeDimensionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<PuntajeDimensionDto>(HttpStatus.NO_CONTENT);
    }
}
