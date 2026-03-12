package com.prueba.pruebaTecnica.Impl;

import com.prueba.pruebaTecnica.dto.CineDTO;
import com.prueba.pruebaTecnica.entity.Cine;
import com.prueba.pruebaTecnica.entity.Pelicula;
import com.prueba.pruebaTecnica.repository.CineRepository;
import com.prueba.pruebaTecnica.repository.PeliculaRepository;
import com.prueba.pruebaTecnica.service.CineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional 
public class CineServiceImpl implements CineService {

    private final CineRepository cineRepository;
    private final PeliculaRepository peliculaRepository;

    //Busca todos los cines
    @Override
    public List<CineDTO> findAll() {
        return cineRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CineDTO> findById(Long id) {
        return cineRepository.findById(id)
                .map(this::toDto);
    }

    @Override
    public CineDTO create(CineDTO dto) {
        Cine cine = toEntity(dto);
        Cine saved = cineRepository.save(cine);
        return toDto(saved);
    }

    @Override
    public CineDTO update(Long id, CineDTO dto) {

        Cine cine = cineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cine no encontrado con id: " + id));

        cine.setNombre(dto.getNombre());
        cine.setDireccion(dto.getDireccion());

        Cine update = cineRepository.save(cine);

        return toDto(update);
    }

    @Override
    public void deletedById(Long id) {

        if(!cineRepository.existsById(id)){
            throw new RuntimeException("Cine no encontrado con id: " + id);
        }

        cineRepository.deleteById(id);
    }

    //*******************
    //Mappers
    //******************

    private CineDTO toDto(Cine cine){
        return CineDTO.builder()
                .idCine(cine.getIdCine())
                .nombre(cine.getNombre())
                .direccion(cine.getDireccion())
                .peliculasIds(cine.getPeliculas().stream()
                        .map(Pelicula::getIdPelicula)
                        .collect(Collectors.toSet()))
                .build();
    }

    private Cine toEntity(CineDTO dto){

        Set<Pelicula> peliculas = new HashSet<>();

        if(dto.getPeliculasIds() != null && !dto.getPeliculasIds().isEmpty()){
            peliculas = new HashSet<>(peliculaRepository.findAllById(dto.getPeliculasIds())); 
        }

        return Cine.builder()
                .idCine(dto.getIdCine())
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .peliculas(peliculas) 
                .build();
    }


}
