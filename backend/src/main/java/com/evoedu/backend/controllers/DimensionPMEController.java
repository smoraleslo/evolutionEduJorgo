package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.DimensionPMEDto;
import com.evoedu.backend.services.DimensionPMEService;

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
@RequestMapping("dimension_pme")
public class DimensionPMEController {

    @Autowired
    private DimensionPMEService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<DimensionPMEDto> addDimensionPME(@Valid @NonNull @RequestBody DimensionPMEDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<DimensionPMEDto>>  getAllDimensionPMEes(String key) {
        List<DimensionPMEDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<DimensionPMEDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<DimensionPMEDto> getDimensionPMEById(@PathVariable("id") Long id) {
    	Optional<DimensionPMEDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			DimensionPMEDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<DimensionPMEDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<DimensionPMEDto> updateDimensionPMEById(@Valid @NonNull @RequestBody DimensionPMEDto dto) {
        Optional<DimensionPMEDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<DimensionPMEDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<DimensionPMEDto> deleteDimensionPMEById(@PathVariable("id") Long id) {
        Optional<DimensionPMEDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	DimensionPMEDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<DimensionPMEDto>(HttpStatus.NO_CONTENT);
    }
}
