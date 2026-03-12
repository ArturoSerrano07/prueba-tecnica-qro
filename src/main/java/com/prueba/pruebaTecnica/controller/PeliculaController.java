package com.prueba.pruebaTecnica.controller;

import com.prueba.pruebaTecnica.dto.PeliculaDTO;
import com.prueba.pruebaTecnica.service.PeliculaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/peliculas")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public ResponseEntity<List<PeliculaDTO>> listarTodas(){
        return ResponseEntity.ok(peliculaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaDTO> obtenerPorId(@PathVariable Long id){
        return peliculaService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PeliculaDTO> crear(@RequestBody PeliculaDTO dto){
        PeliculaDTO created = peliculaService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaDTO> actualizar(
            @PathVariable Long id,
            @RequestBody PeliculaDTO dto
    ){
        return ResponseEntity.ok(peliculaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        peliculaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
