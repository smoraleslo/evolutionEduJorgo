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

import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.TipoInstitucionDto;
import com.evoedu.frontend.services.InstitucionService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("institucion")
public class InstitucionController {

    @Autowired
    public InstitucionService servicio;

    @Autowired
    public TipoInstitucionController tipo_institucion_controller;

    // http://localhost:8081/institucion/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<InstitucionDto> instituciones = null;
        try {
            instituciones = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/institucion/index";
        }
        if (instituciones != null) {
            model.addAttribute("instituciones", instituciones);
            model.addAttribute("key", key);
            model.addAttribute("tipos_institucion", tipo_institucion_controller.obtenerTipoInstituciones(model));

            model.addAttribute("Message", "Se han cargado todas las instituciones");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/institucion/index";
    }

    // http://localhost:8081/institucion/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("institucion", new InstitucionDto());
        model.addAttribute("tipos_institucion", tipo_institucion_controller.obtenerTipoInstituciones(model));
        return "rest/institucion/form";
    }

    // http://localhost:8081/institucion/editar/REST/rbd
    @GetMapping("editar/REST/{rbd}")
    public String editarREST(@PathVariable String rbd, Model model) {
        InstitucionDto institucion = null;
        try {
            Optional<InstitucionDto> dto = servicio.findByIdREST(rbd);
            institucion = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/institucion/index";
        }
        if (institucion == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{rbd}");
        } else {
            model.addAttribute("institucion", institucion);
            model.addAttribute("tipos_institucion", tipo_institucion_controller.obtenerTipoInstituciones(model));
        }
        return "rest/institucion/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated InstitucionDto i, Model model) {
        InstitucionDto institucion = null;
        model.addAttribute("tipos_institucion", tipo_institucion_controller.obtenerTipoInstituciones(model));
        TipoInstitucionDto tipo_Institucion = tipo_institucion_controller.procesarTipoInstitucion(i.getTipo_institucion_id());
        i.setTipo_institucion(tipo_Institucion);
        try {
            Optional<InstitucionDto> institucionExistente = servicio.findByIdREST(i.getRbd());
            if (institucionExistente.isPresent()) {
                institucion = servicio.editarREST(i);
            }
        } catch (Exception e) {
            try {
                institucion = servicio.saveREST(i);
            } catch (Exception saveException) {
                model.addAttribute("errorMessage", "Ocurrió un error al guardar la institución: " + saveException.getMessage());
                saveException.printStackTrace();
                return "rest/institucion/form";  
            }

            if (institucion == null) {
                model.addAttribute("errorMessage", "Ocurrió un error al guardar la institución.");
                return "rest/institucion/form";
            }
        }
        return "redirect:/institucion/listar/REST";
    }


    // http://localhost:8081/comprobante/eliminar/rbd
    @GetMapping("eliminar/REST/{rbd}")
    public String deleteREST(@PathVariable String rbd, Model model) {
        try {
            Optional<InstitucionDto> i = servicio.findByIdREST(rbd);
            if (i.isEmpty()) {
                model.addAttribute("errorMessage", "Institucion no encontrado con ID: " + rbd);
                return "rest/institucion/index";
            }
            InstitucionDto institucion = i.get();
            if (institucion.getTipo_institucion() != null) {
                institucion.setTipo_institucion(null); 
                servicio.saveREST(institucion); 
            }
            servicio.deleteREST(rbd);
            return "redirect:/institucion/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar institucion: " + e.getMessage());
            e.printStackTrace();
            return "rest/institucion/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<InstitucionDto> obtenerInstituciones(Model model) {
    	try {
	        List<InstitucionDto> instituciones = servicio.findAllREST(null);
	        model.addAttribute("instituciones", instituciones);
	        return instituciones; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public InstitucionDto procesarInstitucion(String institucion_id) {
        try{
        return servicio.findByIdREST(institucion_id).orElse(null);
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public InstitucionDto grabar(InstitucionDto institucion) throws Exception{
        return servicio.saveREST(institucion);
    }
}
