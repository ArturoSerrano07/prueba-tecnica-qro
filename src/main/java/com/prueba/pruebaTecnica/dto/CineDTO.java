package com.prueba.pruebaTecnica.dto;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CineDTO {

    private Long idCine;

    private String nombre;
    private String direccion;

    @Builder.Default
    private Set<Long> peliculasIds = new HashSet<>();
}
