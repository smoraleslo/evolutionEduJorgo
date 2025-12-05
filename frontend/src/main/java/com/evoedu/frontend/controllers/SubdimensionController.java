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

import com.evoedu.frontend.dto.DimensionDto;
import com.evoedu.frontend.dto.EnfoqueEvaluacionDto;
import com.evoedu.frontend.dto.SubdimensionDto;
import com.evoedu.frontend.services.SubdimensionService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("subdimension")
public class SubdimensionController {

    @Autowired
    public SubdimensionService servicio;

    @Autowired
    public DimensionController dimension_controller;

    @Autowired
    public EnfoqueEvaluacionController enfoque_evaluacion_controller;

    // http://localhost:8081/subdimension/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<SubdimensionDto> subdimensiones = null;
        try {
            subdimensiones = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/subdimension/index";
        }
        if (subdimensiones != null) {
            model.addAttribute("subdimensiones", subdimensiones);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las subdimensiones");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/subdimension/index";
    }

    // http://localhost:8081/subdimension/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("subdimension", new SubdimensionDto());
        model.addAttribute("dimensiones", dimension_controller.obtenerDimensiones(model));
        model.addAttribute("enfoques_dimension", enfoque_evaluacion_controller.obtenerEnfoquesEvaluacion(model));
        return "rest/subdimension/form";
    }

    // http://localhost:8081/subdimension/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable Long id, Model model) {
        SubdimensionDto subdimension = null;
        try {
            Optional<SubdimensionDto> dto = servicio.findByIdREST(id);
            subdimension = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/subdimension/index";
        }
        if (subdimension == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("subdimension", subdimension);
            model.addAttribute("dimensiones", dimension_controller.obtenerDimensiones(model));
            model.addAttribute("enfoques_dimension", enfoque_evaluacion_controller.obtenerEnfoquesEvaluacion(model));
        }
        return "rest/subdimension/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated SubdimensionDto i, Model model) {
        SubdimensionDto subdimension = null;
        model.addAttribute("dimensiones", dimension_controller.obtenerDimensiones(model));
        model.addAttribute("enfoques_dimension", enfoque_evaluacion_controller.obtenerEnfoquesEvaluacion(model));
        DimensionDto d = dimension_controller.procesarDimension(i.getDimension_id());
        EnfoqueEvaluacionDto ee = enfoque_evaluacion_controller.procesarEnfoqueEvaluacion(i.getEnfoque_evaluacion_id());
        i.setDimension(d);
        i.setEnfoque_evaluacion(ee);
        if (i.getId() == null) {
            try {

                subdimension = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/subdimension/index";
            }
            if (subdimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/subdimension/form";
            }
        } else {
            try {

                subdimension = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/subdimension/index";
            }
            if (subdimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/subdimension/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<SubdimensionDto> s = servicio.findByIdREST(id);
            if (s.isEmpty()) {
                model.addAttribute("errorMessage", "Formulario no encontrado con ID: " + id);
                return "rest/formulario/index";
            }
            SubdimensionDto subdimension = s.get();
            if (subdimension.getDimension() != null) {
                subdimension.setDimension(null); 
            }
            if (subdimension.getEnfoque_evaluacion() != null) {
                subdimension.setEnfoque_evaluacion(null);   
            }
            servicio.saveREST(subdimension); 
            servicio.deleteREST(id);
            return "redirect:/formulario/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar formulario: " + e.getMessage());
            e.printStackTrace();
            return "rest/formulario/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<SubdimensionDto> obtenerSubdimensiones(Model model) {
    	try {
	        List<SubdimensionDto> subdimensiones = servicio.findAllREST(null);
	        model.addAttribute("subdimensiones", subdimensiones);
	        return subdimensiones; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public SubdimensionDto procesarSubdimension(String cargo_id) {
        try {
            Long id = Long.parseLong(
                cargo_id.chars()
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
