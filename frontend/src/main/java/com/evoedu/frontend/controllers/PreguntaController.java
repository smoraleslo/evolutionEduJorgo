package com.evoedu.frontend.controllers;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
import com.evoedu.frontend.dto.PreguntaDto;
import com.evoedu.frontend.dto.SubdimensionDto;
import com.evoedu.frontend.services.PreguntaService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("pregunta")
public class PreguntaController {

    @Autowired
    public PreguntaService servicio;

    @Autowired
    public SubdimensionController subdimension_controller;

    @Autowired
    public FormularioController formulario_controller;

    // http://localhost:8081/pregunta/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<PreguntaDto> preguntas = null;
        try {
            preguntas = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/pregunta/index";
        }
        if (preguntas != null) {
            model.addAttribute("preguntas", preguntas);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las preguntas");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/pregunta/index";
    }

    // http://localhost:8081/pregunta/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("pregunta", new PreguntaDto());
        model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
        model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        return "rest/pregunta/form";
    }

    // http://localhost:8081/pregunta/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        PreguntaDto pregunta = null;
        try {
            Optional<PreguntaDto> dto = servicio.findByIdREST(id);
            pregunta = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/pregunta/index";
        }
        if (pregunta == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("pregunta", pregunta);
            model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
            model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        }
        return "rest/pregunta/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated PreguntaDto i, Model model) {
        PreguntaDto pregunta = null;
        model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
        model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        FormularioDto f = formulario_controller.procesarFormulario(i.getFormulario_id());
        SubdimensionDto s = subdimension_controller.procesarSubdimension(i.getSubdimension_id());
        i.setFormulario(f);
        i.setSubdimension(s);
        if (i.getId() == null) {
            try {

                pregunta = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/pregunta/index";
            }
            if (pregunta == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/pregunta/form";
            }
        } else {
            try {

                pregunta = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/pregunta/index";
            }
            if (pregunta == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/pregunta/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<PreguntaDto> p = servicio.findByIdREST(id);
            if (p.isEmpty()) {
                model.addAttribute("errorMessage", "Pregunta no encontrado con ID: " + id);
                return "rest/pregunta/index";
            }
            PreguntaDto pregunta = p.get();
            if (pregunta.getFormulario() != null) {
                pregunta.setFormulario(null); 
            }
            if (pregunta.getSubdimension() != null) {
                pregunta.setSubdimension(null); 
            }
            servicio.saveREST(pregunta); 
            servicio.deleteREST(id);
            return "redirect:/pregunta/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar pregunta: " + e.getMessage());
            e.printStackTrace();
            return "rest/pregunta/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<PreguntaDto> obtenerPReguntas(Model model) {
    	try {
	        List<PreguntaDto> preguntas = servicio.findAllREST(null);
	        model.addAttribute("preguntas", preguntas);
	        return preguntas; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public PreguntaDto procesarPreguntas(String pregunta_id) {
        try {
            Long id = Long.parseLong(
                pregunta_id.chars()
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

    public List<PreguntaDto> obtenerPreguntasFormulario(Long formulario_id) {
        try {
            List<PreguntaDto> preguntas = servicio.findAllREST(null);
            return preguntas.stream()
                .filter(p -> p.getFormulario() != null && p.getFormulario().getId().equals(formulario_id))
                .sorted(Comparator.comparing(PreguntaDto::getId)) // Ordenar por ID
                .collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList(); 
        }
    }

}
