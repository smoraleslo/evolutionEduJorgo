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

import com.evoedu.frontend.dto.SubdimensionDto;

@Service
public class SubdimensionService {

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

    public List<SubdimensionDto> findAllREST(String key) throws Exception {
        String url = "http://localhost:8080/subdimension/REST";
        if (key != null) {
            url += "?key=" + key;
        }
        HttpHeaders headers = httpHeaders();
        ResponseEntity<SubdimensionDto[]> responseEntity = new RestTemplate().exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), SubdimensionDto[].class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return Arrays.asList(responseEntity.getBody());
        } else {
            throw new Exception(this.getClass().getCanonicalName() + " method:findAllREST Error API Rest");
        }
    }

    public Optional<SubdimensionDto> findByIdREST(Long id) throws Exception {
        SubdimensionDto dto = null;
        ResponseEntity<SubdimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/subdimension/REST/" + id,
                HttpMethod.GET, new HttpEntity<>(httpHeaders()), new ParameterizedTypeReference<SubdimensionDto>() {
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

    public SubdimensionDto editarREST(SubdimensionDto e) throws Exception {
        SubdimensionDto dto = null;
        ResponseEntity<SubdimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/subdimension/REST",
                HttpMethod.PUT, new HttpEntity<>(e, httpHeaders()), new ParameterizedTypeReference<SubdimensionDto>() {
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

    public SubdimensionDto saveREST(SubdimensionDto e) throws Exception {
        SubdimensionDto dto = null;
        ResponseEntity<SubdimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/subdimension/REST",
                HttpMethod.POST, new HttpEntity<>(e, httpHeaders()), new ParameterizedTypeReference<SubdimensionDto>() {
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

    public SubdimensionDto deleteREST(Long id) throws Exception {
        SubdimensionDto dto = null;
        ResponseEntity<SubdimensionDto> responseEntity = new RestTemplate().exchange(
                "http://localhost:8080/subdimension/REST/" + id,
                HttpMethod.DELETE, new HttpEntity<>(httpHeaders()), new ParameterizedTypeReference<SubdimensionDto>() {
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
