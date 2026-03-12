package com.prueba.pruebaTecnica.service;

import com.prueba.pruebaTecnica.dto.CineDTO;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;


public interface CineService {

    List<CineDTO> findAll();
    Optional<CineDTO> findById(Long id);
    CineDTO create(CineDTO dto);
    CineDTO update(Long id, CineDTO dto);

    void deletedById(Long id);
}
