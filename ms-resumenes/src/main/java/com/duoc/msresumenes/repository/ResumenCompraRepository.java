package com.duoc.msresumenes.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.msresumenes.model.ResumenCompra;

public interface ResumenCompraRepository extends JpaRepository<ResumenCompra, Long> {

    boolean existsByNumeroResumen(Long numeroResumen);

    Optional<ResumenCompra> findByNumeroResumen(Long numeroResumen);

    List<ResumenCompra> findByUsuarioId(String usuarioId);
}