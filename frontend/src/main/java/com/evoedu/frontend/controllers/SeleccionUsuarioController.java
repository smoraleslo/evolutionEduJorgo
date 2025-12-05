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

import com.evoedu.frontend.dto.RespuestaDto;
import com.evoedu.frontend.dto.RespuestaUsuarioDto;
import com.evoedu.frontend.dto.SeleccionUsuarioDto;
import com.evoedu.frontend.dto.SubdimensionDto;
import com.evoedu.frontend.services.SeleccionUsuarioService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("seleccion_usuario")
public class SeleccionUsuarioController {

    @Autowired
    public SeleccionUsuarioService servicio;
 
    @Autowired 
    public RespuestaUsuarioController respuestaUsuarioController;

    @Autowired
    public RespuestaController respuesta_controller;

    @Autowired
    public SubdimensionController subdimension_controller;


    // http://localhost:8081/seleccion_usuario/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<SeleccionUsuarioDto> selecciones_usuario = null;
        try {
            selecciones_usuario = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/seleccion_usuario/index";
        }
        if (selecciones_usuario != null) {
            model.addAttribute("selecciones_usuario", selecciones_usuario);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las selecciones_usuario");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/seleccion_usuario/index";
    }

    // http://localhost:8081/seleccion_usuario/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("seleccion_usuario", new SeleccionUsuarioDto());
        model.addAttribute("respuestas_usuario", respuestaUsuarioController.obtenerRespuestasUsuarios(model));
        model.addAttribute("respuestas", respuesta_controller.obtenerRespuestas(model));
        model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        return "rest/seleccion_usuario/form";
    }

    // http://localhost:8081/seleccion_usuario/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        SeleccionUsuarioDto seleccion_usuario = null;
        try {
            Optional<SeleccionUsuarioDto> dto = servicio.findByIdREST(id);
            seleccion_usuario = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/seleccion_usuario/index";
        }
        if (seleccion_usuario == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("seleccion_usuario", seleccion_usuario);
            model.addAttribute("respuestas_usuario", respuestaUsuarioController.obtenerRespuestasUsuarios(model));
            model.addAttribute("respuestas", respuesta_controller.obtenerRespuestas(model));
            model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        }
        return "rest/seleccion_usuario/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated SeleccionUsuarioDto i, Model model) {
        SeleccionUsuarioDto seleccion_usuario = null;
        model.addAttribute("respuestas_usuario", respuestaUsuarioController.obtenerRespuestasUsuarios(model));
        model.addAttribute("respuestas", respuesta_controller.obtenerRespuestas(model));
        model.addAttribute("subdimensiones", subdimension_controller.obtenerSubdimensiones(model));
        RespuestaUsuarioDto ru = respuestaUsuarioController.procesarRespuestasUsuario(i.getRespuesta_usuario_id());
        RespuestaDto r = respuesta_controller.procesarRespuesta(i.getRespuesta_id());
        SubdimensionDto s = subdimension_controller.procesarSubdimension(i.getSubdimension_id());
        i.setRespuesta_usuario(ru);
        i.setRespuesta(r);
        i.setSubdimension(s);
        if (i.getId() == null) {
            try {

                seleccion_usuario = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/seleccion_usuario/index";
            }
            if (seleccion_usuario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/seleccion_usuario/form";
            }
        } else {
            try {

                seleccion_usuario = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/seleccion_usuario/index";
            }
            if (seleccion_usuario == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/seleccion_usuario/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<SeleccionUsuarioDto> su = servicio.findByIdREST(id);
            if (su.isEmpty()) {
                model.addAttribute("errorMessage", "Seleccion de usuario no encontrado con ID: " + id);
                return "rest/seleccion_usuario/index";
            }
            SeleccionUsuarioDto seleccion_usuario = su.get();
            if (seleccion_usuario.getRespuesta_usuario() != null) {
                seleccion_usuario.setRespuesta_usuario(null);  
            }
            if (seleccion_usuario.getRespuesta() != null) {
                seleccion_usuario.setRespuesta_usuario(null);
            }
            if (seleccion_usuario.getSubdimension() != null) {
                seleccion_usuario.setSubdimension(null);  
            }
            servicio.saveREST(seleccion_usuario);
            servicio.deleteREST(id);
            return "redirect:/seleccion_usuario/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar formulario: " + e.getMessage());
            e.printStackTrace();
            return "rest/seleccion_usuario/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void grabar(SeleccionUsuarioDto seleccion_usuario_dto) throws Exception{
        servicio.saveREST(seleccion_usuario_dto);
    }
}
