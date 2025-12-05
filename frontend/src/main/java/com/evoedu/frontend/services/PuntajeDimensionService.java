package com.evoedu.frontend.services;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.evoedu.frontend.dto.PuntajeDimensionDto;

@Service
public class PuntajeDimensionService {

    private String getBasicAuthHeader() {
        String credentials = "admin:password";
        return new String(Base64.getEncoder().encodeToString(credentials.getBytes()));
    }

    private HttpHeaders httpHeaders() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add("Authorization", "Basic " + getBasicAuthHeader());
        httpHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        return httpHeaders;
    }

    public List<PuntajeDimensionDto> findAllREST(String key) throws Exception {
        String url = "http://localhost:8080/puntaje_dimension/REST";
        if (key != null) {
            url += "?key=" + key;
        }
        HttpHeaders headers = httpHeaders();
        ResponseEntity<PuntajeDimensionDto[]> responseEntity = new RestTemplate().exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), PuntajeDimensionDto[].class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return Arrays.asList(responseEntity.getBody());
        } else {
            throw new Exception(this.getClass().getCanonicalName() + " method:findAllREST Error API Rest");
        }
    }

    public Optional<PuntajeDimensionDto> findByIdREST(Long id) throws Exception {
        PuntajeDimensionDto dto = null;
        ResponseEntity<PuntajeDimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/puntaje_dimension/REST/" + id,
                HttpMethod.GET, new HttpEntity<>(httpHeaders()), new ParameterizedTypeReference<PuntajeDimensionDto>() {
                });
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            if (responseEntity.hasBody()) {
                dto = responseEntity.getBody();
            }
        } else {
            throw new Exception(this.getClass().getCanonicalName() + " method:findByIdREST Error API Rest");
        }
        return Optional.of(dto);
    }

    public PuntajeDimensionDto editarREST(PuntajeDimensionDto e) throws Exception {
        PuntajeDimensionDto dto = null;
        ResponseEntity<PuntajeDimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/puntaje_dimension/REST",
                HttpMethod.PUT, new HttpEntity<>(e, httpHeaders()),
                new ParameterizedTypeReference<PuntajeDimensionDto>() {
                });
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            if (responseEntity.hasBody()) {
                dto = responseEntity.getBody();
            }
        } else {
            throw new Exception(
                    this.getClass().getCanonicalName() + " FrontEdnd Service method:editarREST Error API Rest");
        }
        return dto;
    }

    public PuntajeDimensionDto saveREST(PuntajeDimensionDto e) throws Exception {
        PuntajeDimensionDto dto = null;
        ResponseEntity<PuntajeDimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/puntaje_dimension/REST",
                HttpMethod.POST, new HttpEntity<>(e, httpHeaders()),
                new ParameterizedTypeReference<PuntajeDimensionDto>() {
                });
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            if (responseEntity.hasBody()) {
                dto = responseEntity.getBody();
            }
        } else {
            throw new Exception(
                    this.getClass().getCanonicalName() + " FrontEdnd Service method:saveREST Error API Rest");
        }
        return dto;
    }

    public PuntajeDimensionDto deleteREST(Long id) throws Exception {
        PuntajeDimensionDto dto = null;
        ResponseEntity<PuntajeDimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/puntaje_dimension/REST/" + id,
                HttpMethod.DELETE, new HttpEntity<>(httpHeaders()),
                new ParameterizedTypeReference<PuntajeDimensionDto>() {
                });
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            if (responseEntity.hasBody()) {
                dto = responseEntity.getBody();
            }
        } else {
            throw new Exception(
                    this.getClass().getCanonicalName() + " FrontEdnd Service method:deleteREST Error API Rest");
        }
        return dto;
    }

}
