package com.evoedu.frontend.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.evoedu.frontend.dto.PuntajeDimensionDto;
import com.evoedu.frontend.dto.ReporteDto;
import com.evoedu.frontend.services.PuntajeDimensionService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("puntaje_dimension")
public class PuntajeDimensionController {

    @Autowired
    public PuntajeDimensionService servicio;

    @Autowired
    public ReporteController reporte_controller;

    // http://localhost:8081/puntaje_dimension/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<PuntajeDimensionDto> puntajes_dimensiones = null;
        try {
            puntajes_dimensiones = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/puntaje_dimension/index";
        }
        if (puntajes_dimensiones != null) {
            model.addAttribute("puntajes_dimensiones", puntajes_dimensiones);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las puntajes_dimensiones");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/puntaje_dimension/index";
    }

    // http://localhost:8081/puntaje_dimension/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("puntaje_dimension", new PuntajeDimensionDto());
        model.addAttribute("reportes", reporte_controller.obtenerReportes(model));
        return "rest/puntaje_dimension/form";
    }

    // http://localhost:8081/puntaje_dimension/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        PuntajeDimensionDto puntaje_dimension = null;
        try {
            Optional<PuntajeDimensionDto> dto = servicio.findByIdREST(id);
            puntaje_dimension = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/puntaje_dimension/index";
        }
        if (puntaje_dimension == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("puntaje_dimension", puntaje_dimension);
            model.addAttribute("reportes", reporte_controller.obtenerReportes(model));
        }
        return "rest/puntaje_dimension/form";
    }

    // http://localhost:8081/puntaje_dimension/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated PuntajeDimensionDto i, Model model) {
        PuntajeDimensionDto puntaje_dimension = null;
        model.addAttribute("reportes", reporte_controller.obtenerReportes(model));
        ReporteDto r = reporte_controller.procesarReporte(i.getReporte_id());
        i.setReporte(r);
        if (i.getId() == null) {
            try {

                puntaje_dimension = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/puntaje_dimension/index";
            }
            if (puntaje_dimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/puntaje_dimension/form";
            }
        } else {
            try {

                puntaje_dimension = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/puntaje_dimension/index";
            }
            if (puntaje_dimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/puntaje_dimension/listar/REST";
    }

    // http://localhost:8081/puntaje_dimension/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<PuntajeDimensionDto> pd = servicio.findByIdREST(id);
            if (pd.isEmpty()) {
                model.addAttribute("errorMessage", "Formulario no encontrado con ID: " + id);
                return "rest/puntaje_dimension/index";
            }
            PuntajeDimensionDto puntaje_dimension = pd.get();
            if (puntaje_dimension.getReporte() != null) {
                puntaje_dimension.setReporte(null); 
                servicio.saveREST(puntaje_dimension); 
            }
            servicio.deleteREST(id);
            return "redirect:/puntaje_dimension/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar formulario: " + e.getMessage());
            e.printStackTrace();
            return "rest/puntaje_dimension/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public  PuntajeDimensionDto grabar(PuntajeDimensionDto e) throws Exception{
        return servicio.saveREST(e);
    } 
    public List<PuntajeDimensionDto> obtenerPuntajesDimensiones(Model model) {
    	try {
	        List<PuntajeDimensionDto> puntajes_dimensiones = servicio.findAllREST(null);
	        model.addAttribute("puntajes_dimensiones", puntajes_dimensiones);
	        return puntajes_dimensiones; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public PuntajeDimensionDto procesarPuntajeDimension(String puntaje_dimension_id) {
        try {
            Long id = Long.parseLong(
                puntaje_dimension_id.chars()
                    .filter(Character::isDigit)
                    .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                    .toString()
            );
    
            return servicio.findByIdREST(id).orElse(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
