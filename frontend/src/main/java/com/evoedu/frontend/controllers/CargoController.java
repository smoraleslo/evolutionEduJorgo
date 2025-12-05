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

import com.evoedu.frontend.dto.CargoDto;
import com.evoedu.frontend.services.CargoService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("cargo")
public class CargoController {

    @Autowired
    public CargoService servicio;

    // http://localhost:8081/cargo/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<CargoDto> cargos = null;
        try {
            cargos = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/cargo/index";
        }
        if (cargos != null) {
            model.addAttribute("cargos", cargos);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las cargos");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/cargo/index";
    }

    // http://localhost:8081/cargo/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("cargo", new CargoDto());
        return "rest/cargo/form";
    }

    // http://localhost:8081/cargo/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable int id, Model model) {
        CargoDto cargo = null;
        try {
            Optional<CargoDto> dto = servicio.findByIdREST(id);
            cargo = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/cargo/index";
        }
        if (cargo == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("cargo", cargo);
        }
        return "rest/cargo/form";
    }

    // http://localhost:8081/cargo/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated CargoDto i, Model model) {
        CargoDto cargo = null;
        if (i.getId() == null) {
            try {

                cargo = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/cargo/index";
            }
            if (cargo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/cargo/form";
            }
        } else {
            try {

                cargo = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/cargo/index";
            }
            if (cargo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/cargo/listar/REST";
    }

    // http://localhost:8081/cargo/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable int id, Model model) {
        CargoDto cargo;
        try {
            cargo = servicio.deleteREST(id);
            if (cargo == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/cargo/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/cargo/index";
        }
        return "redirect:/cargo/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///
    
    public List<CargoDto> obtenerCargos(Model model) {
    	try {
	        List<CargoDto> cargos = servicio.findAllREST(null);
	        model.addAttribute("cargos", cargos);
	        return cargos; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public CargoDto procesarCargo(String cargo_id) {
        try {
            int id = Integer.parseInt(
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
