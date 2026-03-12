package com.prueba.pruebaTecnica.controller;

import com.prueba.pruebaTecnica.dto.CineDTO;
import com.prueba.pruebaTecnica.service.CineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cines")
public class CineController {


    private final CineService cineService;

    public CineController(CineService cineService) {
        this.cineService = cineService;
    }

    @GetMapping
    public ResponseEntity<List<CineDTO>> listarTodos(){
        return ResponseEntity.ok(cineService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CineDTO> obtenerPorId(@PathVariable Long id){
        return  cineService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CineDTO> crear(@RequestBody CineDTO dto){
        CineDTO created = cineService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CineDTO> actualizar(
            @PathVariable Long id,
            @RequestBody CineDTO dto
    ){
        return ResponseEntity.ok(cineService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        cineService.deletedById(id);
        return ResponseEntity.noContent().build();
    }
}
