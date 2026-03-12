package com.prueba.pruebaTecnica.Impl;

import com.prueba.pruebaTecnica.dto.PeliculaDTO;
import com.prueba.pruebaTecnica.entity.Cine;
import com.prueba.pruebaTecnica.entity.Pelicula;
import com.prueba.pruebaTecnica.repository.CineRepository;
import com.prueba.pruebaTecnica.repository.PeliculaRepository;
import com.prueba.pruebaTecnica.service.PeliculaService;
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
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final CineRepository cineRepository;

    //Busca todas las peliculas
    @Override
    public List<PeliculaDTO> findAll() {
        return peliculaRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //Busca una pelicula por su ID
    @Override
    public Optional<PeliculaDTO> findById(Long id) {
        return peliculaRepository.findById(id)
                .map(this::toDto);
    }

    //Crea una pelicula
    @Override
    public PeliculaDTO create(PeliculaDTO dto) {
        Pelicula pelicula = toEntity(dto);
        Pelicula saved = peliculaRepository.save(pelicula);

        return toDto(saved);
    }

    @Override
    public PeliculaDTO update(Long id, PeliculaDTO dto) {

        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada"));

        pelicula.setNombre(dto.getNombre());
        pelicula.setDescripcion(dto.getDescripcion());
        pelicula.setProductora(dto.getProductora());

        Pelicula update = peliculaRepository.save(pelicula);

        return toDto(update);
    }

    @Override
    public void deleteById(Long id) {
        if(!peliculaRepository.existsById(id)){
            throw new RuntimeException("Pelicula no encontrada " + id);
        }

        peliculaRepository.deleteById(id);
    }

    //*********************************
    //Mappers
    //*********************************
    private PeliculaDTO toDto(Pelicula pelicula){
        return PeliculaDTO.builder()
                .idPelicula(pelicula.getIdPelicula())
                .nombre(pelicula.getNombre())
                .descripcion(pelicula.getDescripcion())
                .productora(pelicula.getProductora())
                .cinesIds(pelicula.getCines().stream()
                        .map(Cine::getIdCine)
                        .collect(Collectors.toSet()))
                .build();

    }

    private Pelicula toEntity(PeliculaDTO dto){

        Set<Cine> cines = new HashSet<>();

        if(dto.getCinesIds() != null && !dto.getCinesIds().isEmpty()){
            cines = new HashSet<>(cineRepository.findAllById(dto.getCinesIds()));
        }

        return Pelicula.builder()
                .idPelicula(dto.getIdPelicula())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .productora(dto.getProductora())
                .cines(cines)
                .build();

    }

}
