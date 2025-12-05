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

import com.evoedu.backend.dto.CategoriaDeMadurezDto;
import com.evoedu.backend.services.CategoriaDeMadurezService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("categoria_de_madurez")
public class CategoriaDeMadurezController {

    @Autowired
    private CategoriaDeMadurezService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<CategoriaDeMadurezDto> addCategoriaDeMadurez(@Valid @NonNull @RequestBody CategoriaDeMadurezDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<CategoriaDeMadurezDto>>  getAllCategoriaDeMadurezes(String key) {
        List<CategoriaDeMadurezDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<CategoriaDeMadurezDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<CategoriaDeMadurezDto> getCategoriaDeMadurezById(@PathVariable("id") Long id) {
    	Optional<CategoriaDeMadurezDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			CategoriaDeMadurezDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<CategoriaDeMadurezDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<CategoriaDeMadurezDto> updateCategoriaDeMadurezById(@Valid @NonNull @RequestBody CategoriaDeMadurezDto dto) {
        Optional<CategoriaDeMadurezDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<CategoriaDeMadurezDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<CategoriaDeMadurezDto> deleteCategoriaDeMadurezById(@PathVariable("id") Long id) {
        Optional<CategoriaDeMadurezDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	CategoriaDeMadurezDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<CategoriaDeMadurezDto>(HttpStatus.NO_CONTENT);
    }
}

