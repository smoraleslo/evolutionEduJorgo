package com.evoedu.frontend.dto;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data@NoArgsConstructor@AllArgsConstructor
public class SubdimensionPMEDto {

    private Long id;
    private String nombre;
    private String dimension_pme_id;
    private DimensionPMEDto dimension_pme;
    private Set<String> subdimensiones_id;
    private Set<SubdimensionDto> subdimensiones;

}
