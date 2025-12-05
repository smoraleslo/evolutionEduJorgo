package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.SubdimensionDto;
import com.evoedu.backend.services.SubdimensionService;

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
@RequestMapping("subdimension")
public class SubdimensionController {

    @Autowired
    private SubdimensionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<SubdimensionDto> addSubdimension(@Valid @NonNull @RequestBody SubdimensionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<SubdimensionDto>>  getAllSubdimensiones(String key) {
        List<SubdimensionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<SubdimensionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<SubdimensionDto> getSubdimensionById(@PathVariable("id") Long id) {
    	Optional<SubdimensionDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			SubdimensionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<SubdimensionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<SubdimensionDto> updateSubdimensionById(@Valid @NonNull @RequestBody SubdimensionDto dto) {
        Optional<SubdimensionDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<SubdimensionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<SubdimensionDto> deleteSubdimensionById(@PathVariable("id") Long id) {
        Optional<SubdimensionDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	SubdimensionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<SubdimensionDto>(HttpStatus.NO_CONTENT);
    }
}