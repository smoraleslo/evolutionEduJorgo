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

import com.evoedu.frontend.dto.AdministradorDto;
import com.evoedu.frontend.services.AdministradorService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("administrador")
public class AdministradorController {

    @Autowired
    public AdministradorService servicio;

    // http://localhost:8081/administrador/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<AdministradorDto> administradores = null;
        try {
            administradores = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/administrador/index";
        }
        if (administradores != null) {
            model.addAttribute("administradores", administradores);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las administradores");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/administrador/index";
    }

    // http://localhost:8081/administrador/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("administrador", new AdministradorDto());
        return "rest/administrador/form";
    }

    // http://localhost:8081/administrador/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        AdministradorDto administrador = null;
        try {
            Optional<AdministradorDto> dto = servicio.findByIdREST(id);
            administrador = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/administrador/index";
        }
        if (administrador == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("administrador", administrador);
        }
        return "rest/administrador/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated AdministradorDto i, Model model) {
        AdministradorDto administrador = null;
        if (i.getId() == null) {
            try {

                administrador = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/administrador/index";
            }
            if (administrador == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/administrador/form";
            }
        } else {
            try {

                administrador = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/administrador/index";
            }
            if (administrador == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/administrador/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        AdministradorDto administrador;
        try {
            administrador = servicio.deleteREST(id);
            if (administrador == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/administrador/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/administrador/index";
        }
        return "redirect:/administrador/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

}
