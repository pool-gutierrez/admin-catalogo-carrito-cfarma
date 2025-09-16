package com.boticascfarma.service;

import java.util.Collection;

import com.boticascfarma.entity.Categoria;

public interface CategoriaService {
	Collection<Categoria> findAll();
	void insert(Categoria categoria);
	Categoria findById(Integer categoraId);
	void update(Categoria categoria);
	Collection<Categoria> findAllActive();
	Categoria findByNombre(String nombre);
}
