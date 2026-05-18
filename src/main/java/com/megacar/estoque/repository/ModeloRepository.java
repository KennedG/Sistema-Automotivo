package com.megacar.estoque.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.megacar.estoque.model.Modelo;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
    List<Modelo> findByMarcaId(Long marcaId);
}
