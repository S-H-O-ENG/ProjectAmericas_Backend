package com.betancourt.backend.repository;

import com.betancourt.backend.model.TareaMecanico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaMecanicoRepository extends JpaRepository<TareaMecanico, Long> {
    List<TareaMecanico> findByMecanico_IdusuarioOrderByIdDesc(Integer idusuario);
    List<TareaMecanico> findAllByOrderByIdDesc();
}