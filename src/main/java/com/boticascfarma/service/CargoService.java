package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Cargo;

public interface CargoService {
	List<Cargo> findAll();
	void insert(Cargo rol);
	Cargo findById(Integer rolId);
	void update(Cargo rol);
	List<Cargo> findAllActive();
	Cargo findByNombre(String nombre);
}
