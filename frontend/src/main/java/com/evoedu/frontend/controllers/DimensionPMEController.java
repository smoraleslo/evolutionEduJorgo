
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

import com.evoedu.frontend.dto.DimensionPMEDto;
import com.evoedu.frontend.services.DimensionPMEService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("dimension_pme")
public class DimensionPMEController {

    @Autowired
    public DimensionPMEService servicio;

    // http://localhost:8081/dimension_pme/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<DimensionPMEDto> dimensiones_pme = null;
        try {
            dimensiones_pme = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension_pme/index";
        }
        if (dimensiones_pme != null) {
            model.addAttribute("dimensiones_pme", dimensiones_pme);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las dimensiones_pme");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/dimension_pme/index";
    }

    // http://localhost:8081/dimension_pme/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("dimension_pme", new DimensionPMEDto());
        return "rest/dimension_pme/form";
    }

    // http://localhost:8081/dimension_pme/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        DimensionPMEDto dimension_pme = null;
        try {
            Optional<DimensionPMEDto> dto = servicio.findByIdREST(id);
            dimension_pme = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension_pme/index";
        }
        if (dimension_pme == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("dimension_pme", dimension_pme);
        }
        return "rest/dimension_pme/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated DimensionPMEDto i, Model model) {
        DimensionPMEDto dimension_pme = null;
        if (i.getId() == null) {
            try {

                dimension_pme = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/dimension_pme/index";
            }
            if (dimension_pme == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/dimension_pme/form";
            }
        } else {
            try {

                dimension_pme = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/dimension_pme/index";
            }
            if (dimension_pme == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/dimension_pme/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        DimensionPMEDto dimension_pme;
        try {
            dimension_pme = servicio.deleteREST(id);
            if (dimension_pme == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/dimension_pme/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/dimension_pme/index";
        }
        return "redirect:/dimension_pme/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<DimensionPMEDto> obtenerDimensionPPME(Model model) {
    	try {
	        List<DimensionPMEDto> dimensiones_pme = servicio.findAllREST(null);
	        model.addAttribute("dimensiones_pme", dimensiones_pme);
	        return dimensiones_pme; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public DimensionPMEDto procesarFormularioDimensionPME(String dimension_pme_id) {
        try {
            Long id = Long.parseLong(
                dimension_pme_id.chars()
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
