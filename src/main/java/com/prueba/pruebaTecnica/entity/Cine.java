package com.prueba.pruebaTecnica.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cine")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Builder
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCine;

    private String nombre;
    @Column(name = "ubicacion")
    private String direccion;

    @ManyToMany(mappedBy = "cines")
    @Builder.Default 
    private Set<Pelicula> peliculas = new HashSet<>();
}
