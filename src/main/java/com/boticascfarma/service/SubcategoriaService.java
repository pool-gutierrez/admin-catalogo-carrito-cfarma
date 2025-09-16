package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Subcategoria;

public interface SubcategoriaService {
	List<Subcategoria> findAll();
	void insert(Subcategoria subcategoria);
	Subcategoria findById(Integer subcategoriaId);
	void update(Subcategoria subcategoria);
	List<Subcategoria> findAllActive();
	Subcategoria findByNombre(String nombre);
}
