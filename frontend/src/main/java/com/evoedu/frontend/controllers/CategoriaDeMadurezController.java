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

import com.evoedu.frontend.dto.CategoriaDeMadurezDto;
import com.evoedu.frontend.services.CategoriaDeMadurezService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("categoria_de_madurez")
public class CategoriaDeMadurezController {

    @Autowired
    public CategoriaDeMadurezService servicio;

    // http://localhost:8081/categoria_de_madurez/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<CategoriaDeMadurezDto> categorias_de_madurez = null;
        try {
            categorias_de_madurez = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/categoria_de_madurez/index";
        }
        if (categorias_de_madurez != null) {
            model.addAttribute("categorias_de_madurez", categorias_de_madurez);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las categorias_de_madurez");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/categoria_de_madurez/index";
    }

    // http://localhost:8081/categoria_de_madurez/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("categoria_de_madurez", new CategoriaDeMadurezDto());
        return "rest/categoria_de_madurez/form";
    }

    // http://localhost:8081/categoria_de_madurez/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        CategoriaDeMadurezDto categoria_de_madurez = null;
        try {
            Optional<CategoriaDeMadurezDto> dto = servicio.findByIdREST(id);
            categoria_de_madurez = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/categoria_de_madurez/index";
        }
        if (categoria_de_madurez == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("categoria_de_madurez", categoria_de_madurez);
        }
        return "rest/categoria_de_madurez/form";
    }

    // http://localhost:8081/categoria_de_madurez/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated CategoriaDeMadurezDto i, Model model) {
        CategoriaDeMadurezDto categoria_de_madurez = null;
        if (i.getId() == null) {
            try {

                categoria_de_madurez = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/categoria_de_madurez/index";
            }
            if (categoria_de_madurez == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/categoria_de_madurez/form";
            }
        } else {
            try {

                categoria_de_madurez = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/categoria_de_madurez/index";
            }
            if (categoria_de_madurez == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/categoria_de_madurez/listar/REST";
    }

    // http://localhost:8081/categoria_de_madurez/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        CategoriaDeMadurezDto categoria_de_madurez;
        try {
            categoria_de_madurez = servicio.deleteREST(id);
            if (categoria_de_madurez == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/categoria_de_madurez/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/categoria_de_madurez/index";
        }
        return "redirect:/categoria_de_madurez/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<CategoriaDeMadurezDto> obtenerCategoriasDeMadurez(Model model) {
    	try {
	        List<CategoriaDeMadurezDto> categorias_de_madurez = servicio.findAllREST(null);
	        model.addAttribute("categorias_madurez", categorias_de_madurez);
	        return categorias_de_madurez; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public CategoriaDeMadurezDto procesarCategoriaDeMadurez(String cargo_id) {
        try {
            Long id = Long.parseLong(
                cargo_id.chars()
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
