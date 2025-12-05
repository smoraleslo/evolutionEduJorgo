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

import com.evoedu.frontend.dto.CargoDto;
import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.PersonaDto;
import com.evoedu.frontend.services.PersonaService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("persona")
public class PersonaController {

    @Autowired
    public PersonaService servicio;

    @Autowired
    public CargoController cargo_controller;

    @Autowired
    public InstitucionController institucion_controller;

    // http://localhost:8081/persona/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<PersonaDto> personas = null;
        try {
            personas = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/persona/index";
        }
        if (personas != null) {
            model.addAttribute("personas", personas);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las personas");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/persona/index";
    }

    // http://localhost:8081/persona/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("persona", new PersonaDto());
        model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
        return "rest/persona/form";
    }

    // http://localhost:8081/persona/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        PersonaDto persona = null;
        try {
            Optional<PersonaDto> dto = servicio.findByIdREST(id);
            persona = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/persona/index";
        }
        if (persona == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("persona", persona);
            model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
            model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
        }
        return "rest/persona/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated PersonaDto i, Model model) {
        PersonaDto persona = null;
        model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
        CargoDto cargo = cargo_controller.procesarCargo(i.getCargo_id());
        InstitucionDto institucion = institucion_controller.procesarInstitucion(i.getInstitucion_id());
        i.setCargo(cargo);
        i.setInstitucion(institucion);
        if (i.getId() == null) {
            try {
                persona = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/persona/index";
            }
            if (persona == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/persona/form";
            }
        } else {
            try {

                persona = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/persona/index";
            }
            if (persona == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/persona/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<PersonaDto> p = servicio.findByIdREST(id);
            if (p.isEmpty()) {
                model.addAttribute("errorMessage", "Persona no encontrado con ID: " + id);
                return "rest/persona/index";
            }
            PersonaDto persona = p.get();
            if (persona.getCargo() != null) {
                persona.setCargo(null); 
            }if (persona.getInstitucion() != null) {
                persona.setCargo(null); 
            }
            servicio.saveREST(persona);
            servicio.deleteREST(id);
            return "redirect:/persona/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar persona: " + e.getMessage());
            e.printStackTrace();
            return "rest/persona/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<PersonaDto> obtenerPersonas(Model model) {
    	try {
	        List<PersonaDto> personas = servicio.findAllREST(null);
	        model.addAttribute("personas", personas);
	        return personas; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public PersonaDto procesarPersona(String persona_id) {
        try {
            Long id = Long.parseLong(
                persona_id.chars()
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

    public PersonaDto grabar(PersonaDto persona) throws Exception{
        return servicio.saveREST(persona);
    }
}
