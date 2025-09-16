package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.TipoEntrega;

public interface HorarioEntregaService {
	List<HorarioEntrega> findAll();
	void insert(HorarioEntrega horarioEntrega);
	HorarioEntrega findById(Integer horarioEntregaId);
	void update(HorarioEntrega horarioEntrega);
	List<HorarioEntrega> findByTipoEntrega(TipoEntrega tipoEntrega);
	void delete(Integer horarioEntregaId);
}
