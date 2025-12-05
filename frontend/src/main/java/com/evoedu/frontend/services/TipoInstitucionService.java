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

import com.evoedu.frontend.dto.TipoInstitucionDto;

@Service
public class TipoInstitucionService {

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

    public List<TipoInstitucionDto> findAllREST(String key) throws Exception {
        String url = "http://localhost:8080/tipo_institucion/REST";
        if (key != null) {
            url += "?key=" + key;
        }
        HttpHeaders headers = httpHeaders();
        ResponseEntity<TipoInstitucionDto[]> responseEntity = new RestTemplate().exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), TipoInstitucionDto[].class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return Arrays.asList(responseEntity.getBody());
        } else {
            throw new Exception(this.getClass().getCanonicalName() + " method:findAllREST Error API Rest");
        }
    }

    public Optional<TipoInstitucionDto> findByIdREST(Long id) throws Exception {
        TipoInstitucionDto dto = null;
        ResponseEntity<TipoInstitucionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/tipo_institucion/REST/" + id,
                HttpMethod.GET, new HttpEntity<>(httpHeaders()), new ParameterizedTypeReference<TipoInstitucionDto>() {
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

    public TipoInstitucionDto editarREST(TipoInstitucionDto e) throws Exception {
        TipoInstitucionDto dto = null;
        ResponseEntity<TipoInstitucionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/tipo_institucion/REST",
                HttpMethod.PUT, new HttpEntity<>(e, httpHeaders()),
                new ParameterizedTypeReference<TipoInstitucionDto>() {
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

    public TipoInstitucionDto saveREST(TipoInstitucionDto e) throws Exception {
        TipoInstitucionDto dto = null;
        ResponseEntity<TipoInstitucionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/tipo_institucion/REST",
                HttpMethod.POST, new HttpEntity<>(e, httpHeaders()),
                new ParameterizedTypeReference<TipoInstitucionDto>() {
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

    public TipoInstitucionDto deleteREST(Long id) throws Exception {
        TipoInstitucionDto dto = null;
        ResponseEntity<TipoInstitucionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/tipo_institucion/REST/" + id,
                HttpMethod.DELETE, new HttpEntity<>(httpHeaders()),
                new ParameterizedTypeReference<TipoInstitucionDto>() {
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
