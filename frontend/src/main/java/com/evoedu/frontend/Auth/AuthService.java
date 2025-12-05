package com.evoedu.frontend.Auth;

import com.evoedu.frontend.dto.CargoDto;
import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.TipoInstitucionDto;
import com.evoedu.frontend.dto.UserDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthService {

    private static final String BASE_URL = "http://localhost:8080/auth"; 
    private final RestTemplate restTemplate;
    public AuthService() {
        this.restTemplate = new RestTemplate();
        new ObjectMapper();
    }
    

    // Método para realizar login
    public ResponseEntity<AuthResponse> login(LoginRequestDto loginRequest) throws Exception {
        String LOGIN_URL = BASE_URL + "/login";
        try {
            // Enviar la solicitud al backend
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            ResponseEntity<AuthResponse> response = restTemplate.exchange(
                    LOGIN_URL,
                    HttpMethod.POST,
                    new HttpEntity<>(loginRequest, headers),
                    AuthResponse.class
            );
            // Obtener el token JWT de la respuesta
            return response;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al intentar hacer login: " + e.getMessage());
            throw new Exception(this.getClass().getCanonicalName() + " method:findByIdREST Error API Rest");
        }
    }

    // Método para realizar registro
    public UserDto register(RegisterRequestDto request) {
        String REGISTER_URL = BASE_URL + "/register";
        try {
            // Enviar la solicitud al backend
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            ResponseEntity<UserDto> response = restTemplate.exchange(
                    REGISTER_URL,
                    HttpMethod.POST,
                    new HttpEntity<>(request, headers),
                    UserDto.class
            );
            // Obtener el User de la respuesta
            return response.getBody();
        } catch (HttpClientErrorException e) {
            // Manejo de errores de cliente (e.g., usuario ya existe)
            System.out.println("Error al intentar registrarse: " + e.getMessage());
            return null;
        }
    }

    public ResponseEntity<?> verifyUser(VerifyUserDto request) throws Exception{
        String VERIFY_URL = BASE_URL + "/verify";
        try{
            HttpHeaders headers = new HttpHeaders();
            ResponseEntity<?> response = restTemplate.exchange(
                    VERIFY_URL,
                    HttpMethod.POST,
                    new HttpEntity<>(request, headers),
                    String.class
            );
            return response;
        }catch (HttpClientErrorException e) {
            // Manejo de errores de cliente (e.g., usuario ya existe)
            System.out.println("Error al verificarse: " + e.getMessage());
            throw new Exception("Error al verificarse"+ e.getMessage());
            
        }
    }

    public ResponseEntity<?> resendVerificationCode(String email) throws Exception{
        String RESEND_URL = BASE_URL +  "/resend";
        try{
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            ResponseEntity<?> response = restTemplate.exchange(
                    RESEND_URL,
                    HttpMethod.POST,
                    new HttpEntity<>(email,headers),
                    String.class
            );
            return response;
        }catch (HttpClientErrorException e) {
            // Manejo de errores de cliente (e.g., usuario ya existe)
            System.out.println("Error al reenviar codigo: " + e.getMessage());
            throw new Exception(this.getClass().getCanonicalName() + " method:findByIdREST Error API Rest");
        }
    }

    public List<CargoDto> getCargos(String key) throws Exception{
        String GET_CARGOS_URL = BASE_URL +  "/sendCargos";
        try{
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            ResponseEntity<CargoDto[]> response = restTemplate.exchange(
                    GET_CARGOS_URL,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    CargoDto[].class
            );
            if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.asList(response.getBody());
            } else {
                return Collections.emptyList(); // Retornar una lista vacía si no hay contenido
            }

        }catch (HttpClientErrorException e) {
            // Manejo de errores de cliente (e.g., usuario ya existe)
            System.out.println("Error al entregar los cargos " + e.getMessage());
            throw new Exception(this.getClass().getCanonicalName() + " method:findByIdREST Error API Rest");
        }
        
    }

    public List<InstitucionDto> getApproveInstituciones() throws Exception{
        String GET_APPROVE_INSTITUCIONES_URL = BASE_URL +  "/sendApproveInstituciones";
        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<InstitucionDto[]> response = restTemplate.exchange(
                GET_APPROVE_INSTITUCIONES_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                InstitucionDto[].class
        );
        if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return Arrays.asList(response.getBody());
        } else {
            return Collections.emptyList(); // Retornar una lista vacía si no hay contenido
        }
    }

    public List<TipoInstitucionDto> getTiposInstitucion(String key) throws Exception{
        String GET_TIPOS_INSTITUCION_URL = BASE_URL +  "/sendTiposInstitucion";
        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<TipoInstitucionDto[]> response = restTemplate.exchange(
                GET_TIPOS_INSTITUCION_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TipoInstitucionDto[].class
        );
        if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return Arrays.asList(response.getBody());
        } else {
            return Collections.emptyList(); // Retornar una lista vacía si no hay contenido
        }
}

    public InstitucionDto saveInstitucion(InstitucionDto request) {
        String SAVE_INSTITUCION_URL = BASE_URL + "/saveInstitucion";
        InstitucionDto dto = null;
		HttpHeaders headers = new HttpHeaders();
        ResponseEntity<InstitucionDto> response = restTemplate.exchange(
                SAVE_INSTITUCION_URL,
                HttpMethod.POST,
                new HttpEntity<>(request,headers),
                InstitucionDto.class
        );
		if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            dto = response.getBody();
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'findTipoInstitucionById'");
        }
        return  dto;
    }

    public Optional<TipoInstitucionDto> findTipoInstitucionById(String id) {
        String GET_TIPO_INSTITUCION_BY_ID_URL = BASE_URL + "/getTipoInstitucionById/";
        TipoInstitucionDto dto = null;
        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<TipoInstitucionDto> response = restTemplate.exchange(
                GET_TIPO_INSTITUCION_BY_ID_URL + id,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                TipoInstitucionDto.class
        );
        if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            dto = response.getBody();
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'findTipoInstitucionById'");
        }
        return  Optional.of(dto);
    }
    
    public Optional<InstitucionDto> findInstitucionById(String rbd) {
        if (rbd == null){
            return null;
        }
        String GET_INSTITUCION_BY_ID_URL = BASE_URL + "/getInstitucionById/";
        InstitucionDto dto = null;
        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<InstitucionDto> response = restTemplate.exchange(
                GET_INSTITUCION_BY_ID_URL + rbd,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                InstitucionDto.class
        );
        if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            dto = response.getBody();
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'findTipoInstitucionById'");
        }
        return  Optional.of(dto);
    }

    public Optional<CargoDto> findCargoById(String id) {
        if (id == null){
            return null;
        }
        String GET_CARGO_BY_ID_URL = BASE_URL + "/getCargoById/";
        CargoDto dto = null;
        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<CargoDto> response = restTemplate.exchange(
                GET_CARGO_BY_ID_URL + id,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                CargoDto.class
        );
        if(response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            dto = response.getBody();
        } else {
            throw new UnsupportedOperationException("Unimplemented method 'findTipoInstitucionById'");
        }
        return  Optional.of(dto);
    }
}
