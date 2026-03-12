package com.prueba.pruebaTecnica.service;

import com.prueba.pruebaTecnica.dto.PeliculaDTO;

import java.util.List;
import java.util.Optional;

public interface PeliculaService {

    List<PeliculaDTO> findAll();
    Optional<PeliculaDTO> findById(Long id);
    PeliculaDTO create(PeliculaDTO dto);
    PeliculaDTO update(Long id, PeliculaDTO dto);
    void deleteById(Long id);


}
