package com.evoedu.backend.Auth;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.User.User;
import com.evoedu.backend.dto.CargoDto;
import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.dto.TipoInstitucionDto;
import com.evoedu.backend.services.CargoService;
import com.evoedu.backend.services.InstitucionService;
import com.evoedu.backend.services.TipoInstitucionService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authservice;
    private final CargoService cargoService;
    private final InstitucionService institucionService;
    private final TipoInstitucionService tipoInstitucionService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request, HttpServletResponse response) {
        try {
            AuthResponse authResponse = authservice.login(request);
            String token = authResponse.getToken();
            // Crear cookie segura
            Cookie cookie = new Cookie("token", token);
            cookie.setHttpOnly(false); // Evita acceso desde JavaScript
            cookie.setSecure(false); // Solo se envía en HTTPS
            cookie.setPath("/");
            cookie.setMaxAge(3600); // Expira en 1 hora
            
            response.addCookie(cookie);
                        
            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthResponse("Login fallido",null,null));
        }
    }

    
    @PostMapping("/register")
    public  ResponseEntity<User> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(authservice.register(request));
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyUser(@RequestBody VerifyUser verifyUser) {
        try {
            authservice.verifyUser(verifyUser);
            return ResponseEntity.ok("Account verified successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/resend")
    public ResponseEntity<?> resendVerificationCode(@RequestBody String email) {
        try {
            authservice.resendVerificationCode(email);
            return ResponseEntity.ok("Verification code sent");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }  
    
    @GetMapping("/sendCargos")
    public ResponseEntity<List<CargoDto>> getCargos( String key) {
        List<CargoDto> lCargos = cargoService.findAll(key);
        if (lCargos.isEmpty()){
            return new ResponseEntity<List<CargoDto>>(HttpStatus.NO_CONTENT); 
        }return new ResponseEntity<>(lCargos, HttpStatus.OK);
    }

    @GetMapping("/getCargoById/{id}")
    public ResponseEntity<CargoDto> getCargoById(@PathVariable("id") Long id) {
    	Optional<CargoDto> oCargo = cargoService.findById(id);
		if (oCargo.isPresent()) {
			CargoDto dto = oCargo.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<CargoDto>(HttpStatus.NO_CONTENT);
		}
    }

    @GetMapping("/sendApproveInstituciones")
    public ResponseEntity<List<InstitucionDto>> getInstituciones() {
        List<InstitucionDto> lInstituciones = institucionService.findApproves();
        if (lInstituciones.isEmpty()){
            return new ResponseEntity<List<InstitucionDto>>(HttpStatus.NO_CONTENT); 
        } return new ResponseEntity<>(lInstituciones, HttpStatus.OK);
    }

    @GetMapping("/getInstitucionById/{rbd}")
    public ResponseEntity<InstitucionDto> getInstitucionById(@PathVariable("rbd") String rbd) {
    	Optional<InstitucionDto> oInstitucion = institucionService.findById(rbd);
		if (oInstitucion.isPresent()) {
			InstitucionDto dto = oInstitucion.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<InstitucionDto>(HttpStatus.NO_CONTENT);
		}
    }

    @GetMapping("/sendTiposInstitucion")
    public ResponseEntity<List<TipoInstitucionDto>> getTiposInstitucion(String key) {
        List<TipoInstitucionDto> lTiposInstituciones = tipoInstitucionService.findAll(key);
        if (lTiposInstituciones.isEmpty()){
            return new ResponseEntity<List<TipoInstitucionDto>>(HttpStatus.NO_CONTENT); 
        } return new ResponseEntity<>(lTiposInstituciones, HttpStatus.OK);
    }

    @GetMapping("/getTipoInstitucionById/{id}")
    public ResponseEntity<TipoInstitucionDto> getTipoInstitucionById(@PathVariable("id") Long id) {
    	Optional<TipoInstitucionDto> oTipoInstitucion = tipoInstitucionService.findById(id);
		if (oTipoInstitucion.isPresent()) {
			TipoInstitucionDto dto = oTipoInstitucion.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<TipoInstitucionDto>(HttpStatus.NO_CONTENT);
		}
    }

    @PostMapping("/saveInstitucion")
    public ResponseEntity<InstitucionDto> postMethodName(@RequestBody InstitucionDto request) {
        return new ResponseEntity<>(institucionService.save(request), HttpStatus.OK);
    }

}
