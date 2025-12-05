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
import com.evoedu.frontend.services.DimensionService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("dimension")
public class DimensionController {

    @Autowired
    public DimensionService servicio;

    // http://localhost:8081/dimension/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<DimensionDto> dimensiones = null;
        try {
            dimensiones = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension/index";
        }
        if (dimensiones != null) {
            model.addAttribute("dimensiones", dimensiones);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las dimensiones");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/dimension/index";
    }

    // http://localhost:8081/dimension/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("dimension", new DimensionDto());
        return "rest/dimension/form";
    }

    // http://localhost:8081/dimension/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        DimensionDto dimension = null;
        try {
            Optional<DimensionDto> dto = servicio.findByIdREST(id);
            dimension = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension/index";
        }
        if (dimension == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("dimension", dimension);
        }
        return "rest/dimension/form";
    }

    // http://localhost:8081/dimension/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated DimensionDto i, Model model) {
        DimensionDto dimension = null;
        if (i.getId() == null) {
            try {

                dimension = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/dimension/index";
            }
            if (dimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/dimension/form";
            }
        } else {
            try {

                dimension = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/dimension/index";
            }
            if (dimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/dimension/listar/REST";
    }

    // http://localhost:8081/dimension/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        DimensionDto dimension;
        try {
            dimension = servicio.deleteREST(id);
            if (dimension == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/dimension/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension/index";
        }
        return "redirect:/dimension/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<DimensionDto> obtenerDimensiones(Model model) {
    	try {
	        List<DimensionDto> dimensiones = servicio.findAllREST(null);
	        model.addAttribute("dimensiones", dimensiones);
	        return dimensiones; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public DimensionDto procesarDimension(String formulario_id) {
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
