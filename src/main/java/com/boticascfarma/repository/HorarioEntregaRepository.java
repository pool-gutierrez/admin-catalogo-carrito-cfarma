package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.TipoEntrega;

public interface HorarioEntregaRepository extends JpaRepository<HorarioEntrega, Integer> {
	List<HorarioEntrega> findByTipoEntrega(TipoEntrega tipoEntrega);
}
