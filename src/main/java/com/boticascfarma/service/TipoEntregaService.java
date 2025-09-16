package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.TipoEntrega;

public interface TipoEntregaService {
	List<TipoEntrega> findAll();
	TipoEntrega findById(Integer tipoEntregaId);
	void update(TipoEntrega tipoEntrega);
}
