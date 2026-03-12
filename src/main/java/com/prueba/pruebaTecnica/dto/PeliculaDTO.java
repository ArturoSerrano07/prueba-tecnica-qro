package com.prueba.pruebaTecnica.dto;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaDTO {

    private Long idPelicula;

    private String nombre;
    private String descripcion;
    private String productora;

    @Builder.Default
    private Set<Long> cinesIds = new HashSet<>();



}
