package com.evoedu.frontend.services;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.evoedu.frontend.dto.InstitucionDto;
import com.evoedu.frontend.dto.PreguntaDto;
import com.evoedu.frontend.dto.ReporteDto;
import com.evoedu.frontend.dto.UserDto;
import com.evoedu.frontend.dto.UserFormResponseDto;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ApplicationService {

    private static final String BASE_URL = "http://localhost:8080/api/v1"; 
    private static final String ADMIN_BASE_URL = "http://localhost:8080/api/v1/adminPanel"; 
    private static final String USER_BASE_URL = "http://localhost:8080/api/v1/userPanel" ;
    private static final String MANAGER_BASE_URL = "http://localhost:8080/api/v1/managerPanel" ;
    private static final String GET_PENDING_INSTITUCIONES_URL = ADMIN_BASE_URL + "/getPendingInstituciones";
    private static final String GET_REPORTES_URL = ADMIN_BASE_URL + "/getReportes";

    private final RestTemplate restTemplate;
    
    public ApplicationService() {
        this.restTemplate = new RestTemplate();
    }

    public List<InstitucionDto> getPendingInstituciones() {
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<InstitucionDto[]> response = restTemplate.exchange(
                GET_PENDING_INSTITUCIONES_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                InstitucionDto[].class
            );
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.asList(response.getBody());
            } else {
                return Collections.emptyList();
            }
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al obtener instituciones pendientes.", e);
        }
    }

    public List<ReporteDto> getReportes() {
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<ReporteDto[]> response = restTemplate.exchange(
                GET_REPORTES_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                ReporteDto[].class
            );
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.asList(response.getBody());
            } else {
                return Collections.emptyList();
            }
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al obtener reportes.", e);
        }
    }

    public ResponseEntity<?> AprobarInstitucion(String rbd) {
        String APROBAR_INSTITUCION_URL = ADMIN_BASE_URL + "/aprobarInstitucion/" + rbd;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<?> response = restTemplate.exchange(
                APROBAR_INSTITUCION_URL,
                HttpMethod.PUT,
                new HttpEntity<>(headers),
                ResponseEntity.class
            );
            return response;
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al aprobar institución: " + rbd, e);
        }
    }

    public UserDto findUserByToken(String token) {
        String GET_USER_BY_TOKEN = BASE_URL + "/getUserByToken?tk=" + token;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<UserDto> response = restTemplate.exchange(
                GET_USER_BY_TOKEN,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                UserDto.class
            );
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new ResponseStatusException(response.getStatusCode(), "Usuario no encontrado");
            }
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al buscar usuario ", e);
        }
    }

    public List<PreguntaDto> getPreguntasFormulario(Long id) {
        String GET_PREGUNTAS_FORMULARIO_URL = USER_BASE_URL + "/getPreguntasFormulario/" + id;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<PreguntaDto[]> response = restTemplate.exchange(
                GET_PREGUNTAS_FORMULARIO_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                PreguntaDto[].class
            );
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.asList(response.getBody());
            } else {
                throw new ResponseStatusException(response.getStatusCode(), "No se encontraron preguntas para el formulario con ID: " + id);
            }
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al obtener preguntas para el formulario con ID: " + id, e);
        }
    }

    public ResponseEntity<?> sendFormulario(UserFormResponseDto respuestas, String email) {
        String SEND_FORMULARIO_URL = USER_BASE_URL + "/sendFormulario/" + email;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<?> response = restTemplate.exchange(
                SEND_FORMULARIO_URL,
                HttpMethod.POST,
                new HttpEntity<>(respuestas, headers),
                String.class
            );
            return response;
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al enviar el formulario.", e);
        }
    }

    public ResponseEntity<ReporteDto> getReporte(Long id) {
        String GET_REPORTE_BY_ID_URL = MANAGER_BASE_URL + "/getReporte/" + id;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<ReporteDto> response = restTemplate.exchange(
                GET_REPORTE_BY_ID_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                ReporteDto.class
            );
            return response;
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al obtener el reporte con ID: " + id, e);
        }
    }

    public Boolean verify(String token) {
        String VERIFY_URL = BASE_URL + "/verify?tk=" + token ;
        HttpHeaders headers = new HttpHeaders();
        try {
            ResponseEntity<Boolean> response = restTemplate.exchange(
                VERIFY_URL,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                Boolean.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            // Manejo de error de cliente
            throw new ResponseStatusException(e.getStatusCode(), "Error al verificar", e);
        }
    }

}
