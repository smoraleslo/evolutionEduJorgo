package com.evoedu.backend.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.services.InstitucionService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("institucion")
public class InstitucionController {

    @Autowired
    private InstitucionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<InstitucionDto> addInstitucion(@Valid @NonNull @RequestBody InstitucionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<InstitucionDto>>  getAllInstituciones(String key) {
        List<InstitucionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<InstitucionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{rbd}")
    public ResponseEntity<InstitucionDto> getInstitucionById(@PathVariable("rbd") String rbd) {
    	Optional<InstitucionDto> oDto = service.findById(rbd);
		if (oDto.isPresent()) {
			InstitucionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<InstitucionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<InstitucionDto> updateInstitucionById(@Valid @NonNull @RequestBody InstitucionDto dto) {
        Optional<InstitucionDto> oDto = service.findById(dto.getRbd());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<InstitucionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{rbd}")
    public ResponseEntity<InstitucionDto> deleteInstitucionById(@PathVariable("rbd") String rbd) {
        Optional<InstitucionDto> oDto =  service.findById(rbd);
        if (oDto.isPresent()) {
        	InstitucionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<InstitucionDto>(HttpStatus.NO_CONTENT);
    }

}

