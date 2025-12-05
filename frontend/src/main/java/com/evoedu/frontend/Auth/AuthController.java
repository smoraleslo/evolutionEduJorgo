package com.evoedu.frontend.Auth;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.evoedu.frontend.dto.CargoDto;
import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.TipoInstitucionDto;
import com.evoedu.frontend.dto.UserDto;
import jakarta.validation.Valid;

@Controller
@RequestMapping("auth")
public class AuthController {
    private final AuthService authservice;

    public AuthController(AuthService authservice) {
        this.authservice = authservice;
    }

    // Mostrar la vista de login
    @GetMapping("/login")
    public String loginPage(Model model) throws Exception {
        model.addAttribute("loginRequest", new LoginRequestDto());
        model.addAttribute("registerRequest", new RegisterRequestDto());
        model.addAttribute("cargos", authservice.getCargos(null));
        model.addAttribute("instituciones", authservice.getApproveInstituciones());
        return "fx/login"; // Retorna el archivo de la vista login.html
    }

    @GetMapping("/loginAdmin")
    public String loginAdminPage(Model model) throws Exception {
        model.addAttribute("loginRequest", new LoginRequestDto());
        model.addAttribute("registerRequest", new RegisterRequestDto());
        return "fx/login_admin"; // Retorna el archivo de la vista login.html
    }


    // Manejar la solicitud de login
    @PostMapping("/login")
    public String login(@Valid LoginRequestDto request, Model model) throws Exception {
        model.addAttribute("loginRequest", new LoginRequestDto());
        model.addAttribute("registerRequest", new RegisterRequestDto());
        model.addAttribute("cargos", authservice.getCargos(null));
        model.addAttribute("instituciones", authservice.getApproveInstituciones());
        try {
            ResponseEntity<AuthResponse> response = authservice.login(request);

            if (response.getBody().getRole().equals("ROLE_USER")) {
                return "redirect:/userPanel?tk="+response.getBody().getToken();
            } else if (response.getBody().getRole().equals("ROLE_MANAGER")) {
                return "redirect:/managerPanel?tk="+response.getBody().getToken();
            } else if (response.getBody().getRole().equals("ROLE_ADMIN")) {
                return "redirect:/adminPanel?tk="+response.getBody().getToken();
            } else {
                model.addAttribute("error", "Rol invalido");
                return "fx/login";
            }
        } catch (Exception e) {
            System.out.println("Error al intentar hacer login ahora en el controller: " + e.getMessage());
            model.addAttribute("error", "Credenciales incorrectas, intente nuevamente");
            return "fx/login"; // Muestra el error y permanece en la página de login
        }
    }

    @PostMapping("/register")
    public String registerUser(@Valid RegisterRequestDto request, Model model) throws Exception {
        model.addAttribute("loginRequest", new LoginRequestDto());
        model.addAttribute("registerRequest", new RegisterRequestDto());
        model.addAttribute("cargos", authservice.getCargos(null));
        model.addAttribute("instituciones", authservice.getApproveInstituciones());
        if (request.getInstitucionId()!= null){
        Optional<InstitucionDto> i = authservice.findInstitucionById(request.getInstitucionId());
        request.setInstitucion(i.get());}
        if (request.getCargoId()!= null){
        Optional<CargoDto> c = authservice.findCargoById(request.getCargoId());
        request.setCargo(c.get());}
        try {
            UserDto response = authservice.register(request);
            if (!response.equals(null)) {
                model.addAttribute("request", new VerifyUserDto(request.getEmail(), null));
                return "fx/verify";
            }
            model.addAttribute("error", "Rellenar todos los campos requeridos");
            return "fx/login";
        } catch (Exception e) {
            model.addAttribute("error", "Registro fallido: Correo electronico ya registrado");
            return "fx/login"; // Muestra el error y permanece en la página de login
        }
    }

    @PostMapping("/verify")
    public String verifyUser(@Valid VerifyUserDto request, Model model, RedirectAttributes redirectAttributes) {
        try {
            authservice.verifyUser(request);
            redirectAttributes.addFlashAttribute("error","Verificado con exito!!!!");
            return "redirect:/auth/login";
        } catch (Exception e) {
            String errorMessage = e.getMessage();
            int secondColonIndex = errorMessage.lastIndexOf(":");
            String message = secondColonIndex != -1 ? errorMessage.substring(secondColonIndex + 1).trim().replace("\"", "") : "Error desconocido";
            model.addAttribute("message","Verificacion Fallida: " + message);
            model.addAttribute("request",request);
            return "fx/verify"; // Muestra el error y permanece en la página de login
        }
    }

    @PostMapping("/resend")
    public String resendVerificationCode(@Valid VerifyUserDto request, Model model) {
        model.addAttribute("request", request);
        try {
            authservice.resendVerificationCode(request.getEmail());
            model.addAttribute("message", "Se ha reenviado con exito!");
            model.addAttribute("request", request);
            return "fx/verify";
        } catch (Exception e) {
            System.out.println("Error al reenviar codigo" + e.getMessage());
            model.addAttribute("message", "Error al reenviar codigo, intente nuevamente");
            return "fx/verify"; // Muestra el error y permanece en la página de login
        }
    }

    @GetMapping("/registerInstitucion")
    public String registerInstitucionPage (Model model) throws Exception {
        model.addAttribute("request", new InstitucionDto());
        model.addAttribute("tiposInstitucion", authservice.getTiposInstitucion(null));
        return "fx/registro_institucion";
    }

    @PostMapping("/registerInstitucion")
    public String registerInstitucion(@Valid InstitucionDto request, Model model) throws Exception {
        InstitucionDto institucion = null;
        model.addAttribute("tiposInstitucion", authservice.getTiposInstitucion(null));
        Optional <TipoInstitucionDto> tipo_Institucion = authservice.findTipoInstitucionById(request.getTipo_institucion_id());
        request.setTipo_institucion(tipo_Institucion.get());
        request.setEstado(null);
        try {
            institucion = authservice.saveInstitucion(request);
            
        } catch (Exception saveException) {
            model.addAttribute("errorMessage", "Ocurrió un error al guardar la institución: " + saveException.getMessage());
            saveException.printStackTrace();
            return "fx/registro_institucion";  
        }
        if (institucion == null) {
            model.addAttribute("errorMessage", "Ocurrió un error al guardar la institución.");
            return "fx/registro_institucion";  
        }
        return "redirect:/auth/login";
    }

}
//