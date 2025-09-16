package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Producto;

public interface ProductoService {
	List<Producto> findAll();
	void insert(Producto producto);
	Producto findById(Integer productoId);
	void update(Producto producto);
	Producto findByNombre(String nombre);
}
