package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.ReporteDto;
import com.evoedu.backend.services.ReporteService;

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
@RequestMapping("reporte")
public class ReporteController {

    @Autowired
    private ReporteService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<ReporteDto> addReporte(@Valid @NonNull @RequestBody ReporteDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<ReporteDto>>  getAllReportees(String key) {
        List<ReporteDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<ReporteDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<ReporteDto> getReporteById(@PathVariable("id") Long id) {
    	Optional<ReporteDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			ReporteDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<ReporteDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<ReporteDto> updateReporteById(@Valid @NonNull @RequestBody ReporteDto dto) {
        Optional<ReporteDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<ReporteDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<ReporteDto> deleteReporteById(@PathVariable("id") Long id) {
        Optional<ReporteDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	ReporteDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<ReporteDto>(HttpStatus.NO_CONTENT);
    }
}