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

import com.evoedu.frontend.dto.TipoInstitucionDto;
import com.evoedu.frontend.services.TipoInstitucionService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("tipo_institucion")
public class TipoInstitucionController {

    @Autowired
    public TipoInstitucionService servicio;

    // http://localhost:8081/tipo_institucion/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<TipoInstitucionDto> tipos_institucion = null;
        try {
            tipos_institucion = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/tipo_institucion/index";
        }
        if (tipos_institucion != null) {
            model.addAttribute("tipos_institucion", tipos_institucion);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las tipos_institucion");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/tipo_institucion/index";
    }

    // http://localhost:8081/tipo_institucion/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("tipo_institucion", new TipoInstitucionDto());
        return "rest/tipo_institucion/form";
    }

    // http://localhost:8081/tipo_institucion/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable Long id, Model model) {
        TipoInstitucionDto tipo_institucion = null;
        try {
            Optional<TipoInstitucionDto> dto = servicio.findByIdREST(id);
            tipo_institucion = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/tipo_institucion/index";
        }
        if (tipo_institucion == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("tipo_institucion", tipo_institucion);
        }
        return "rest/tipo_institucion/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated TipoInstitucionDto i, Model model) {
        TipoInstitucionDto tipo_institucion = null;
        if (i.getId() == null) {
            try {

                tipo_institucion = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/tipo_institucion/index";
            }
            if (tipo_institucion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/tipo_institucion/form";
            }
        } else {
            try {

                tipo_institucion = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/tipo_institucion/index";
            }
            if (tipo_institucion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/tipo_institucion/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        TipoInstitucionDto tipo_institucion;
        try {
            tipo_institucion = servicio.deleteREST(id);
            if (tipo_institucion == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/tipo_institucion/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/tipo_institucionT/index";
        }
        return "redirect:/tipo_institucion/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<TipoInstitucionDto> obtenerTipoInstituciones(Model model) {
    	try {
	        List<TipoInstitucionDto> tipos_institucion = servicio.findAllREST(null);
	        model.addAttribute("tipos_institucion", tipos_institucion);
	        return tipos_institucion; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public TipoInstitucionDto procesarTipoInstitucion(String tipo_institucion_id) {
        try {
            Long id = Long.parseLong(
                tipo_institucion_id.chars()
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
