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
import com.evoedu.frontend.dto.SubdimensionPMEDto;
import com.evoedu.frontend.services.SubdimensionPMEService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("subdimension_pme")
public class SubdimensionPMEController {

    @Autowired
    public SubdimensionPMEService servicio;

    @Autowired
    public DimensionPMEController dimension_pme_controller;

    // http://localhost:8081/subdimension_pme/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<SubdimensionPMEDto> subdimensiones_pme = null;
        try {
            subdimensiones_pme = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/subdimension_pme/index";
        }
        if (subdimensiones_pme != null) {
            model.addAttribute("subdimensiones_pme", subdimensiones_pme);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las subdimensiones_pme");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/subdimension_pme/index";
    }

    // http://localhost:8081/subdimension_pme/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("subdimension_pme", new SubdimensionPMEDto());
        model.addAttribute("dimensiones_pme",dimension_pme_controller.obtenerDimensionPPME(model));
        return "rest/subdimension_pme/form";
    }

    // http://localhost:8081/subdimension_pme/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        SubdimensionPMEDto subdimension_pme = null;
        try {
            Optional<SubdimensionPMEDto> dto = servicio.findByIdREST(id);
            subdimension_pme = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/subdimension_pme/index";
        }
        if (subdimension_pme == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("subdimension_pme", subdimension_pme);
            model.addAttribute("dimensiones_pme",dimension_pme_controller.obtenerDimensionPPME(model));

        }
        return "rest/subdimension_pme/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated SubdimensionPMEDto i, Model model) {
        SubdimensionPMEDto subdimension_pme = null;
        model.addAttribute("dimensiones_pme",dimension_pme_controller.obtenerDimensionPPME(model));
        DimensionPMEDto dpme = dimension_pme_controller.procesarFormularioDimensionPME(i.getDimension_pme_id());
        i.setDimension_pme(dpme);
        if (i.getId() == null) {
            try {

                subdimension_pme = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/subdimension_pme/index";
            }
            if (subdimension_pme == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/subdimension_pme/form";
            }
        } else {
            try {

                subdimension_pme = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/subdimension_pme/index";
            }
            if (subdimension_pme == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/subdimension_pme/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable Long id, Model model) {
        try {
            Optional<SubdimensionPMEDto> spme = servicio.findByIdREST(id);
            if (spme.isEmpty()) {
                model.addAttribute("errorMessage", "Formulario no encontrado con ID: " + id);
                return "rest/subdimension_pme/index";
            }
            SubdimensionPMEDto subdimension_pme = spme.get();
            if (subdimension_pme.getDimension_pme() != null) {
                subdimension_pme.setDimension_pme(null); 
                servicio.saveREST(subdimension_pme); 
            }
            servicio.deleteREST(id);
            return "redirect:/subdimension_pme/listar/REST";
            
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al eliminar subdimension pme: " + e.getMessage());
            e.printStackTrace();
            return "rest/subdimension_pme/index";
        }
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

}
