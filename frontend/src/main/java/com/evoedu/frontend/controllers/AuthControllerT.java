package com.evoedu.frontend.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.PersonaDto;

@Controller
@RequestMapping("authTEST")
public class AuthControllerT {

    @Autowired
    public InstitucionController institucion_controller;
    @Autowired
    public CargoController cargo_controller;




    @PostMapping("/login")
    public String login(){
        return "Login from public endpoint";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("persona", new PersonaDto());
        model.addAttribute("cargos", cargo_controller.obtenerCargos(model));
        List<InstitucionDto> instituciones = institucion_controller.obtenerInstituciones(model);
        if(instituciones==null){
            model.addAttribute("errorMessage", "No hay isntituciones por ahora");
        }else{
        List<InstitucionDto> institucionesFiltradas = instituciones.stream()
            .filter(inst -> Boolean.TRUE.equals(inst.getEstado()))
            .collect(Collectors.toList());
        model.addAttribute("instituciones", institucionesFiltradas);}
        return "/fx/registro";
    }

}
