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

import com.evoedu.frontend.dto.NivelEducativoDto;
import com.evoedu.frontend.services.NivelEducativoService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("nivel_educativo")
public class NivelEducativoController {

    @Autowired
    public NivelEducativoService servicio;

    // http://localhost:8081/nivel_educativo/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<NivelEducativoDto> niveles_educativos = null;
        try {
            niveles_educativos = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/nivel_educativo/index";
        }
        if (niveles_educativos != null) {
            model.addAttribute("niveles_educativos", niveles_educativos);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las niveles_educativos");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/nivel_educativo/index";
    }

    // http://localhost:8081/nivel_educativo/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("nivel_educativo", new NivelEducativoDto());
        return "rest/nivel_educativo/form";
    }

    // http://localhost:8081/nivel_educativo/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        NivelEducativoDto nivel_educativo = null;
        try {
            Optional<NivelEducativoDto> dto = servicio.findByIdREST(id);
            nivel_educativo = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/nivel_educativo/index";
        }
        if (nivel_educativo == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("nivel_educativo", nivel_educativo);
        }
        return "rest/nivel_educativo/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated NivelEducativoDto i, Model model) {
        NivelEducativoDto nivel_educativo = null;
        if (i.getId() == null) {
            try {

                nivel_educativo = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/nivel_educativo/index";
            }
            if (nivel_educativo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/nivel_educativo/form";
            }
        } else {
            try {

                nivel_educativo = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/nivel_educativo/index";
            }
            if (nivel_educativo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/nivel_educativo/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable long id, Model model) {
        NivelEducativoDto nivel_educativo;
        try {
            nivel_educativo = servicio.deleteREST(id);
            if (nivel_educativo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/nivel_educativo/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/nivel_educativo/index";
        }
        return "redirect:/nivel_educativo/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

}
