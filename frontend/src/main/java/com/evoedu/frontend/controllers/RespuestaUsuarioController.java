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
import com.evoedu.frontend.dto.PersonaDto;
import com.evoedu.frontend.dto.RespuestaUsuarioDto;
import com.evoedu.frontend.services.RespuestaUsuarioService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("respuesta_usuario")
public class RespuestaUsuarioController {

    @Autowired
    public RespuestaUsuarioService servicio;

    @Autowired
    public PersonaController persona_controller;

    @Autowired
    public PuntajeDimensionController puntaje_dimension_Controller;

    @Autowired
    public FormularioController formulario_controller;

    // http://localhost:8081/respuesta_usuario/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<RespuestaUsuarioDto> respuestas_usuario = null;
        try {
            respuestas_usuario = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/respuesta_usuario/index";
        }
        if (respuestas_usuario != null) {
            model.addAttribute("respuestas_usuario", respuestas_usuario);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las respuestas_usuario");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/respuesta_usuario/index";
    }

    // http://localhost:8081/respuesta_usuario/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("respuesta_usuario", new RespuestaUsuarioDto());
        model.addAttribute("personas", persona_controller.obtenerPersonas(model));
        model.addAttribute("puntajes_dimensiones", puntaje_dimension_Controller.obtenerPuntajesDimensiones(model));
        model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
        return "rest/respuesta_usuario/form";
    }

    // http://localhost:8081/respuesta_usuario/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        RespuestaUsuarioDto respuesta_usuario = null;
        try {
            Optional<RespuestaUsuarioDto> dto = servicio.findByIdREST(id);
            respuesta_usuario = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/respuesta_usuario/index";
        }
        if (respuesta_usuario == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("respuesta_usuario", respuesta_usuario);
            model.addAttribute("personas", persona_controller.obtenerPersonas(model));
            model.addAttribute("puntajes_dimensiones", puntaje_dimension_Controller.obtenerPuntajesDimensiones(model));
            model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
            
        }
        return "rest/respuesta_usuario/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated RespuestaUsuarioDto i, Model model) {
        RespuestaUsuarioDto respuesta_usuario = null;
        model.addAttribute("personas", persona_controller.obtenerPersonas(model));
        model.addAttribute("puntajes_dimensiones", puntaje_dimension_Controller.obtenerPuntajesDimensiones(model));
        model.addAttribute("formularios", formulario_controller.obtenerFormularios(model));
        PersonaDto p = persona_controller.procesarPersona(i.getPersona_id());
        FormularioDto f = formulario_controller.procesarFormulario(i.getFormulario_id());
        i.setPersona(p);
        i.setPuntajes_dimension(null);
        i.setFormulario(f);
        if (i.getId() == null) {
            try {

                respuesta_usuario = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/respuesta_usuario/index";
            }
            if (respuesta_usuario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/respuesta_usuario/form";
            }
        } else {
            try {

                respuesta_usuario = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/respuesta_usuario/index";
            }
            if (respuesta_usuario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/respuesta_usuario/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<RespuestaUsuarioDto> ru = servicio.findByIdREST(id);
            if (ru.isEmpty()) {
                model.addAttribute("errorMessage", "Respuesta usuario no encontrado con ID: " + id);
                return "rest/respuesta_usuario/index";
            }
            RespuestaUsuarioDto respuesta_usuario = ru.get();
            if (respuesta_usuario.getPersona() != null) {
                respuesta_usuario.setPersona(null); 
            }
            if (respuesta_usuario.getPuntajes_dimension() != null) {
                respuesta_usuario.setPuntajes_dimension(null);
            }
            if (respuesta_usuario.getFormulario() != null) {
                respuesta_usuario.setFormulario(null); 
            }
            servicio.saveREST(respuesta_usuario); 
            servicio.deleteREST(id);
            return "redirect:/respuesta_usuario/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar respuesta usuario: " + e.getMessage());
            e.printStackTrace();
            return "rest/respuesta_usuario/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<RespuestaUsuarioDto> obtenerRespuestasUsuarios(Model model) {
    	try {
	        List<RespuestaUsuarioDto> respuestas_usuario = servicio.findAllREST(null);
	        model.addAttribute("respuestas_usuario", respuestas_usuario);
	        return respuestas_usuario; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public RespuestaUsuarioDto procesarRespuestasUsuario(String formulario_id) {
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

    public RespuestaUsuarioDto grabar(RespuestaUsuarioDto respuesta_usuario_dto) throws Exception{
        return servicio.saveREST(respuesta_usuario_dto);
    }

}
