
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

import com.evoedu.frontend.dto.FormularioDto;
import com.evoedu.frontend.services.FormularioService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("formulario")
public class FormularioController {

    @Autowired
    public FormularioService servicio;

    @Autowired
    public CargoController cargo_controller;

    // http://localhost:8081/formulario/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<FormularioDto> formularios = null;
        try {
            formularios = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/formulario/index";
        }
        if (formularios != null) {
            model.addAttribute("formularios", formularios);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las formularios");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/formulario/index";
    }

    // http://localhost:8081/formulario/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("formulario", new FormularioDto());
        model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        return "rest/formulario/form";
    }

    // http://localhost:8081/formulario/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable Long id, Model model) {
        FormularioDto formulario = null;
        try {
            Optional<FormularioDto> dto = servicio.findByIdREST(id);
            formulario = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/formulario/index";
        }
        if (formulario == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("formulario", formulario);
            model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        }
        return "rest/formulario/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated FormularioDto i, Model model) {
        FormularioDto formulario = null;
        model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        if (i.getId() == null) {
            try {
                formulario = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/formulario/index";
            }
            if (formulario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/formulario/form";
            }
        } else {
            try {
                formulario = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/formulario/index";
            }
            if (formulario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/formulario/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<FormularioDto> f = servicio.findByIdREST(id);
            if (f.isEmpty()) {
                model.addAttribute("errorMessage", "Formulario no encontrado con ID: " + id);
                return "rest/formulario/index";
            }
            FormularioDto formulario = f.get();
                servicio.saveREST(formulario); 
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
    
    public List<FormularioDto> obtenerFormularios(Model model) {
    	try {
	        List<FormularioDto> formularios = servicio.findAllREST(null);
	        model.addAttribute("formularios", formularios);
	        return formularios; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public FormularioDto procesarFormulario(String formulario_id) {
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
