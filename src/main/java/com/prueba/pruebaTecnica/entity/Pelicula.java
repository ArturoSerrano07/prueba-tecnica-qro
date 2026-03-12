package com.prueba.pruebaTecnica.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "pelicula")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPelicula;

    private String nombre;
    private String descripcion;
    private String productora;

    @ManyToMany
    @JoinTable(
            name = "cine_pelicula",
            joinColumns = @JoinColumn(name = "id_pelicula"),
            inverseJoinColumns = @JoinColumn(name = "id_cine")
    )
    @Builder.Default 
    private Set<Cine> cines = new HashSet<>();


}
