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
import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.PersonaDto;
import com.evoedu.frontend.dto.ReporteDto;
import com.evoedu.frontend.services.ReporteService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("reporte")
public class ReporteController {

    @Autowired
    public ReporteService servicio;

    @Autowired
    public CategoriaDeMadurezController categoria_madurez_Controller;

    @Autowired
    public InstitucionController institucion_controller;

    // http://localhost:8081/reporte/listar/REST
    @GetMapping("listar/REST")
    public String listarREST(Model model, @RequestParam(name = "key", required = false) String key,
            HttpServletRequest request) {
        List<ReporteDto> reportes = null;
        try {
            reportes = servicio.findAllREST(key);
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/reporte/index";
        }
        if (reportes != null) {
            model.addAttribute("reportes", reportes);
            model.addAttribute("key", key);
            model.addAttribute("Message", "Se han cargado todas las reportes");
        } else {
            model.addAttribute("errorMessage", "Ocurrio un error es listar/REST");
        }
        return "rest/reporte/index";
    }

    // http://localhost:8081/reporte/nuevo/REST
    @GetMapping("listar/nuevo/REST")
    public String agregarREST(Model model) {
        model.addAttribute("reporte", new ReporteDto());
        model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
        model.addAttribute("categorias_de_madurez", categoria_madurez_Controller.obtenerCategoriasDeMadurez(model));
        return "rest/reporte/form";
    }

    // http://localhost:8081/reporte/editar/REST/id
    @GetMapping("editar/REST/{id}")
    public String editarREST(@PathVariable long id, Model model) {
        ReporteDto reporte = null;
        try {
            Optional<ReporteDto> dto = servicio.findByIdREST(id);
            reporte = dto.get();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/reporte/index";
        }
        if (reporte == null) {
            model.addAttribute("errorMessage", "Ocurrio un error en editar/REST/{id}");
        } else {
            model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
            model.addAttribute("categorias_de_madurez", categoria_madurez_Controller.obtenerCategoriasDeMadurez(model));
            model.addAttribute("reporte", reporte);
        }
        return "rest/reporte/form";
    }

    // http://localhost:8081/comprobante/grabar
    @PostMapping("grabar/REST")
    public String saveREST(@Validated ReporteDto i, Model model) {
        ReporteDto reporte = null;
        model.addAttribute("instituciones", institucion_controller.obtenerInstituciones(model));
        model.addAttribute("categorias_de_madurez", categoria_madurez_Controller.obtenerCategoriasDeMadurez(model));
        InstitucionDto institucion = institucion_controller.procesarInstitucion(i.getInstitucion_id());
        CategoriaDeMadurezDto categoria_madurez = categoria_madurez_Controller.procesarCategoriaDeMadurez(i.getCategoria_madurez_id());
        i.setInstitucion(institucion);
        i.setCategoria_madurez(categoria_madurez);
        if (i.getId() == null) {
            try {
                System.out.print(i);
                reporte = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/reporte/index";
            }
            if (reporte == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST SAVE");
                return "rest/reporte/form";
            }
        } else {
            try {

                reporte = servicio.editarREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return "rest/reporte/index";
            }
            if (reporte == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en grabar/REST EDITAR");
            }
        }
        return "redirect:/reporte/listar/REST";
    }

    // http://localhost:8081/comprobante/eliminar/id
    @GetMapping("eliminar/REST/{id}")
    public String deleteREST(@PathVariable long id, Model model) {
        ReporteDto reporte;
        try {
            reporte = servicio.deleteREST(id);
            if (reporte == null) {
                model.addAttribute("errorMessage", "Ocurrio un error en eliminar/REST/{id}");
            } else
                return "redirect:/reporte/listar/REST";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            e.printStackTrace();
            return "rest/reporte/index";
        }
        return "redirect:/reporte/listar/REST";
    }

    //// REST
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// 
    
    public List<ReporteDto> obtenerReportes(Model model) {
    	try {
	        List<ReporteDto> reportes = servicio.findAllREST(null);
	        model.addAttribute("reportes", reportes);
	        return reportes; 
    	}catch(Exception e){
			model.addAttribute("errorMessage",e.getMessage());
			e.printStackTrace();
			return null;
    	}
    }

    public ReporteDto procesarReporte(String reporte_id) {
        try {
            if (reporte_id==null){
                return null;
            }
            long id = Integer.parseInt(
                reporte_id.chars()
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

    public ReporteDto findReporteDto(Long reporte_id) throws Exception{
        return servicio.findByIdREST(reporte_id).orElse(null);
    }

    public ReporteDto saveRESTV2(@Validated ReporteDto i, Model model) {
        ReporteDto reporte = null;
            try {
                reporte = servicio.saveREST(i);
            } catch (Exception e) {
                model.addAttribute("errorMessage", e.getMessage());
                e.printStackTrace();
                return reporte;
            }
            return null; 
    }

    public ReporteDto grabar(ReporteDto reporte) throws Exception{
        return servicio.saveREST(reporte);
    }

    public ReporteDto obtenerReportePorInstitucion(PersonaDto persona) throws Exception {
        if (persona == null || persona.getInstitucion() == null) {
            throw new IllegalArgumentException("La persona o su institución no pueden ser nulas.");
        }

        List<ReporteDto> reportes = servicio.findAllREST(null); // Método que devuelve todos los reportes
        for (ReporteDto reporte : reportes) {
            if (reporte.getInstitucion() != null 
                && reporte.getInstitucion().getRbd().equals(persona.getInstitucion().getRbd())) {
                return reporte;
            }
        }

        throw new IllegalArgumentException("No se encontró ningún reporte asociado a la institución de la persona.");
    }

}
