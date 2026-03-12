package com.prueba.pruebaTecnica.repository;

import com.prueba.pruebaTecnica.entity.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CineRepository extends JpaRepository<Cine, Long> {
}
