package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Marca;

public interface MarcaService {
	List<Marca> findAll();
	void insert(Marca marca);
	Marca findById(Integer marcaId);
	void update(Marca marca);
	List<Marca> findAllActive();
	Marca findByNombre(String nombre);
}
