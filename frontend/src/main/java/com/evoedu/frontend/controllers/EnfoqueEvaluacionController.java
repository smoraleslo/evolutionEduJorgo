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

import com.evoedu.frontend.dto.EnfoqueEvaluacionDto;
import com.evoedu.frontend.services.EnfoqueEvaluacionService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("enfoque_evaluacion")
public class EnfoqueEvaluacionController {

    @Autowired
    public EnfoqueEvaluacionService servicio;

    // http://localhost:8081/enfoque_evaluacion/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<EnfoqueEvaluacionDto> enfoques_evaluacion = null;
        try {
            enfoques_evaluacion = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/enfoque_evaluacion/index";
        }
        if (enfoques_evaluacion != null) {
            model.addAttribute("enfoques_evaluacion", enfoques_evaluacion);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las enfoques_evaluacion");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/enfoque_evaluacion/index";
    }

    // http://localhost:8081/enfoque_evaluacion/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("enfoque_evaluacion", new EnfoqueEvaluacionDto());
        return "rest/enfoque_evaluacion/form";
    }

    // http://localhost:8081/enfoque_evaluacion/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        EnfoqueEvaluacionDto enfoque_evaluacion = null;
        try {
            Optional<EnfoqueEvaluacionDto> dto = servicio.findByIdREST(id);
            enfoque_evaluacion = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/enfoque_evaluacion/index";
        }
        if (enfoque_evaluacion == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("enfoque_evaluacion", enfoque_evaluacion);
        }
        return "rest/enfoque_evaluacion/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated EnfoqueEvaluacionDto i, Model model) {
        EnfoqueEvaluacionDto enfoque_evaluacion = null;
        if (i.getId() == null) {
            try {

                enfoque_evaluacion = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/enfoque_evaluacion/index";
            }
            if (enfoque_evaluacion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/enfoque_evaluacion/form";
            }
        } else {
            try {

                enfoque_evaluacion = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/enfoque_evaluacion/index";
            }
            if (enfoque_evaluacion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/enfoque_evaluacion/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        EnfoqueEvaluacionDto enfoque_evaluacion;
        try {
            enfoque_evaluacion = servicio.deleteREST(id);
            if (enfoque_evaluacion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/enfoque_evaluacion/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/enfoque_evaluacion/index";
        }
        return "redirect:/enfoque_evaluacion/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////
    
    public List<EnfoqueEvaluacionDto> obtenerEnfoquesEvaluacion(Model model) {
    	try {
	        List<EnfoqueEvaluacionDto> enfoques_evaluacion = servicio.findAllREST(null);
	        model.addAttribute("enfoques_evaluacion", enfoques_evaluacion);
	        return enfoques_evaluacion; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public EnfoqueEvaluacionDto procesarEnfoqueEvaluacion(String formulario_id) {
        try {
            Long id = Long.parseLong(
                formulario_id.chars()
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
