package com.evoedu.frontend.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import com.evoedu.frontend.dto.UserDto;
import com.evoedu.frontend.dto.UserFormResponseDto;
import com.evoedu.frontend.services.ApplicationService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("")
public class ApplicationController {

    ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService){
        this.applicationService = applicationService;
    }

    @GetMapping("")
    public String home() {
        return "fx/home";
    }
    
    // USER
    @GetMapping("/userPanel")
    public String userPanel(@RequestParam("tk") String token, Model model) {
        try {
            if(applicationService.verify(token)){
                UserDto user = applicationService.findUserByToken(token);
                model.addAttribute("user", user);
                return "fx/user/panel";
            }else return "redirect:/auth/login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "No se pudo encontrar el usuario");
            return "fx/errorPage";  // Página de error genérica
        }
    }

    @PostMapping("/userPanel/sendFormulario/{email}")
    public String sendFormulario(@PathVariable String email, @ModelAttribute UserFormResponseDto respuestas, Model model) {
        try {
            applicationService.sendFormulario(respuestas, email);
            return "fx/user/gracias";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Hubo un problema al enviar el formulario.");
            return "fx/errorPage";  // Página de error genérica
        }
    }

    // MANAGER
    @GetMapping("/managerPanel")
    public String managerPanel(@RequestParam("tk") String token, Model model) {
        try {
            if(applicationService.verify(token)){
                UserDto user = applicationService.findUserByToken(token);
                model.addAttribute("reporte", user.getInstitucion().getReporte());
                model.addAttribute("puntajesDimension", user.getInstitucion().getReporte().getPuntajes_dimensiones());
                return "fx/manager/panel";
            }else return "redirect:/auth/login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "No se pudo encontrar el reporte para el usuario");
            return "fx/errorPage";  // Página de error genérica
        }
    }

    // ADMIN
    @GetMapping("/adminPanel")
    public String adminPanel(@RequestParam("tk") String token, Model model) {
        try {
            if(applicationService.verify(token)){
                model.addAttribute("institucionesPendientes", applicationService.getPendingInstituciones());
                model.addAttribute("reportes", applicationService.getReportes());
                return "fx/admin/panel";
            }else return "redirect:/auth/login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Hubo un problema al obtener las instituciones pendientes o los reportes.");
            return "redirect:";  // Página de error genérica
        }
    }

    
    @GetMapping("aprobarInstitucion/{rbd}")
    public String aprobarInstitucion(@PathVariable String rbd, Model model) {
        try {
            applicationService.AprobarInstitucion(rbd);
            return "redirect:/adminPanel";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "No se pudo aprobar la institución con RBD: " + rbd);
            return "fx/errorPage";  // Página de error genérica
        }
    }
}
