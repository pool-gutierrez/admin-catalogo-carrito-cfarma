package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Sintoma;

public interface SintomaService {
	List<Sintoma> findAll();
	void insert(Sintoma sintoma);
	Sintoma findById(Integer sintomaId);
	void update(Sintoma sintoma);
	List<Sintoma> findAllActive();
	Sintoma findByNombre(String nombre);
}
