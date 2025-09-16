package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Sede;

public interface SedeService {
	List<Sede> findAll();
	void insert(Sede sede);
	Sede findById(Integer sedeId);
	void update(Sede sede);
	List<Sede> findAllActive();
	Sede findByNombre(String nombre);
}
