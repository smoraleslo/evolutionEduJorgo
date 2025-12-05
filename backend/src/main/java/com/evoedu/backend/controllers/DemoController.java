package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.evoedu.backend.Jwt.JwtService;
import com.evoedu.backend.User.User;
import com.evoedu.backend.User.UserDto;
import com.evoedu.backend.User.UserRepository;
import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.dto.ReporteDto;
import com.evoedu.backend.dto.UserFormResponseDto;
import com.evoedu.backend.entities.Formulario;
import com.evoedu.backend.entities.PuntajeDimension;
import com.evoedu.backend.entities.Reporte;
import com.evoedu.backend.entities.RespuestaUsuario;
import com.evoedu.backend.entities.SeleccionUsuario;
import com.evoedu.backend.repositories.ICategoriaDeMadurezRepository;
import com.evoedu.backend.repositories.IFormularioRepository;
import com.evoedu.backend.repositories.IReporteRepository;
import com.evoedu.backend.repositories.IRespuestaUsuarioRepository;
import com.evoedu.backend.services.ApplicationService;
import com.evoedu.backend.services.CategoriaDeMadurezService;
import com.evoedu.backend.services.DimensionService;
import com.evoedu.backend.services.FormularioService;
import com.evoedu.backend.services.InstitucionService;
import com.evoedu.backend.services.PuntajeDimensionService;
import com.evoedu.backend.services.ReporteService;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class DemoController {

    private final ApplicationService applicationService;
    private final UserRepository userRepository;
    private final IFormularioRepository formularioRepository;
    private final IReporteRepository reporteRepository;
    private final IRespuestaUsuarioRepository respuestaUsuarioRepository;
    private final InstitucionService institucionService;
    private final ReporteService reporteService;
    private final FormularioService formularioService;
    private final CategoriaDeMadurezService categoriaDeMadurezService;
    private final DimensionService dimensionService;
    private final PuntajeDimensionService puntajeDimensionService;
    private final JwtService jwtService;

    @Transactional
    @GetMapping("/getUserByToken")
    public ResponseEntity<UserDto> getUserByToken(@RequestParam("tk") String token) {
        Optional<User> oUser = userRepository.findByEmail(jwtService.getMailFromToken(token));
        if (oUser.isPresent()) {
            UserDto dto = oUser.get().toDto();
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
    }

    @GetMapping("/userPanel/getFormulario/{id}")
    public ResponseEntity<FormularioDto> getFormulario(@PathVariable Long id) {
        Optional<FormularioDto> oFormulario = formularioService.findById(id);
        if (oFormulario.isPresent()) {
            return new ResponseEntity<>(oFormulario.get(), HttpStatus.OK);
        } else {
            // Excepción predeterminada: Not Found (404)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Formulario no encontrado con el id: " + id);
        }
    }

    @Transactional
    @PostMapping("/userPanel/sendFormulario/{email}")
    public ResponseEntity<?> sendFormulario(@PathVariable String email, @RequestBody UserFormResponseDto userFormResponseDto) {
        System.out.println("entra");
        try {
            User user = userRepository.findByEmail(email).get();
            Formulario formulario = formularioRepository.findById(user.getCargo().getFormulario().getId()).get();
            Reporte reporte = reporteRepository.findById(user.getInstitucion().getReporte().getId()).get();

            if (user == null || formulario == null || reporte == null) {
                // Excepción predeterminada: Bad Request (400)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos incompletos para procesar el formulario");
            }

            RespuestaUsuario respuestaUsuario = new RespuestaUsuario(null, LocalDate.now(), user, formulario);
            respuestaUsuario.setPuntajes_dimension(reporte.getPuntajes_dimensiones());
            respuestaUsuario = respuestaUsuarioRepository.save(respuestaUsuario);

            System.out.println("finsh1");
            List<SeleccionUsuario> seleccionUsuario =  applicationService.processSeleccionUsuario(userFormResponseDto, respuestaUsuario);
            
            respuestaUsuario.setSelecciones_usuario(seleccionUsuario);
            respuestaUsuario =  respuestaUsuarioRepository.save(respuestaUsuario);
            System.out.println("finsh2");
            List<PuntajeDimension> lPuntajeDimension = applicationService.calcPuntajeDimension(respuestaUsuario.getSelecciones_usuario(), reporte);
            System.out.println("finsh3");

            reporte = applicationService.updateReporte(reporte, lPuntajeDimension);
            reporteRepository.save( reporte);

            System.out.println("finsh");
            return ResponseEntity.ok("Respuesta enviada con éxito");
        } catch (Exception ex) {
            // Excepción predeterminada: Internal Server Error (500)
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al procesar el formulario", ex);
        }
    }

    @GetMapping("/adminPanel/getPendingInstituciones")
    public ResponseEntity<List<InstitucionDto>> getPendingInstituciones() {
        List<InstitucionDto> lPendingInstituciones = institucionService.findPending();
        if (lPendingInstituciones.isEmpty()) {
            // Excepción predeterminada: No Content (204)
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "No hay instituciones pendientes");
        }
        return new ResponseEntity<>(lPendingInstituciones, HttpStatus.OK);
    }

    @GetMapping("/adminPanel/getReportes")
    public ResponseEntity<List<ReporteDto>> getReportes() {
        List<ReporteDto> lReportes = reporteService.findAll(null);
        if (lReportes.isEmpty()) {
            // Excepción predeterminada: No Content (204)
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "No hay reportes disponibles");
        }
        return new ResponseEntity<>(lReportes, HttpStatus.OK);
    }

    @GetMapping("/managerPanel/getReporte/{id}")
    public ResponseEntity<ReporteDto> managerPanel(@PathVariable Long id) {
        Optional<ReporteDto> reporteOpt = reporteService.findById(id);
        if (reporteOpt.isPresent()) {
            return ResponseEntity.ok(reporteOpt.get());
        } else {
            // Excepción predeterminada: Not Found (404)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reporte no encontrado con el id: " + id);
        }
    }

    @PutMapping("/adminPanel/aprobarInstitucion/{rbd}")
    public ResponseEntity<?> putMethodName(@PathVariable String rbd) {
        try {
            institucionService.aprobarInstitucion(rbd);
            ReporteDto reporte = reporteService.createReporteToInstitucion(institucionService.findById(rbd).get(), categoriaDeMadurezService.findById(1L).get());
            List<DimensionDto> lDimensiones = dimensionService.findAll(null);
            reporteService.save(puntajeDimensionService.crearPuntajesDeDimensionToReporte(lDimensiones, reporte));
            return ResponseEntity.ok("Institución aprobada correctamente");
        } catch (Exception ex) {
            // Excepción predeterminada: Internal Server Error (500)
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al aprobar institución", ex);
        }
    }

    @GetMapping("/verify")
public Boolean verify(@RequestParam("tk") String token) {
    try {
        // Obtener el email del token
        String mail = jwtService.getMailFromToken(token);
        Optional<User> oUser = userRepository.findByEmail(mail);

        if (oUser.isPresent()) {
            // Crear UserDetails
            UserDetails userDetails = User.builder()
                .username(oUser.get().getEmail())  // Email como username
                .build();

            // Verificar si el token es válido
            return jwtService.isTokenValid(token, userDetails);
        }
    } catch (Exception e) {
        // Si hay un error, simplemente retorna false
        return false;
    }
    return false; // Retorna false si el usuario no existe
}


    
}


