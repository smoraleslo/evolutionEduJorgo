package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.services.DimensionService;

import jakarta.validation.Valid;
import lombok.NonNull;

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

@RestController
@RequestMapping("dimension")
public class DimensionController {

    @Autowired
    private DimensionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<DimensionDto> addDimension(@Valid @NonNull @RequestBody DimensionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<DimensionDto>>  getAllDimensiones(String key) {
        List<DimensionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<DimensionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<DimensionDto> getDimensionById(@PathVariable("id") Long id) {
    	Optional<DimensionDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			DimensionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<DimensionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<DimensionDto> updateDimensionById(@Valid @NonNull @RequestBody DimensionDto dto) {
        Optional<DimensionDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<DimensionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<DimensionDto> deleteDimensionById(@PathVariable("id") Long id) {
        Optional<DimensionDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	DimensionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<DimensionDto>(HttpStatus.NO_CONTENT);
    }
}