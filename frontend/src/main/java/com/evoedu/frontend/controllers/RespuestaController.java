package com.evoedu.frontend.controllers;

import java.util.Collections;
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

import com.evoedu.frontend.dto.PreguntaDto;
import com.evoedu.frontend.dto.RespuestaDto;
import com.evoedu.frontend.services.RespuestaService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("respuesta")
public class RespuestaController {

    @Autowired
    public RespuestaService servicio;

    @Autowired
    public PreguntaController pregunta_Controller;

    // http://localhost:8081/respuesta/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<RespuestaDto> respuestas = null;
        try {
            respuestas = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/respuesta/index";
        }
        if (respuestas != null) {
            model.addAttribute("respuestas", respuestas);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las respuestas");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/respuesta/index";
    }

    // http://localhost:8081/respuesta/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("respuesta", new RespuestaDto());
        model.addAttribute("preguntas", pregunta_Controller.obtenerPReguntas(model));
        return "rest/respuesta/form";
    }

    // http://localhost:8081/respuesta/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        RespuestaDto respuesta = null;
        try {
            Optional<RespuestaDto> dto = servicio.findByIdREST(id);
            respuesta = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/respuesta/index";
        }
        if (respuesta == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("respuesta", respuesta);
            model.addAttribute("preguntas", pregunta_Controller.obtenerPReguntas(model));
        }
        return "rest/respuesta/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated RespuestaDto i, Model model) {
        RespuestaDto respuesta = null;
        model.addAttribute("preguntas", pregunta_Controller.obtenerPReguntas(model));
        PreguntaDto p = pregunta_Controller.procesarPreguntas(i.getPregunta_id());
        i.setPregunta(p);
        if (i.getId() == null) {
            try {

                respuesta = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/respuesta/index";
            }
            if (respuesta == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/respuesta/form";
            }
        } else {
            try {

                respuesta = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/respuesta/index";
            }
            if (respuesta == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/respuesta/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<RespuestaDto> r = servicio.findByIdREST(id);
            if (r.isEmpty()) {
                model.addAttribute("errorMessage", "Respuestas no encontrado con ID: " + id);
                return "rest/formulario/index";
            }
            RespuestaDto respuesta = r.get();
            if (respuesta.getPregunta() != null) {
                respuesta.setPregunta(null);
                servicio.saveREST(respuesta); 
            }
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
    
    public List<RespuestaDto> obtenerRespuestas(Model model) {
    	try {
	        List<RespuestaDto> respuestas = servicio.findAllREST(null);
	        model.addAttribute("respuestas", respuestas);
	        return respuestas; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public RespuestaDto procesarRespuesta(String respuesta_id) {
        try {
            Long id = Long.parseLong(
                respuesta_id.chars()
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

    public List<RespuestaDto> obtenerRespuestasPregunta(Long id) {
        try {
            List<RespuestaDto> respuestas = servicio.findAllREST(null);
            return respuestas.stream()
                    .filter(p -> p.getPregunta() != null && p.getPregunta().getId().equals(id))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList(); 
        }
    }
}
