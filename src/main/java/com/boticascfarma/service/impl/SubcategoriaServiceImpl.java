package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.repository.SubcategoriaRepository;
import com.boticascfarma.service.SubcategoriaService;

@Service
public class SubcategoriaServiceImpl implements SubcategoriaService {

	@Autowired
	private SubcategoriaRepository subcategoriaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Subcategoria> findAll() {
		return subcategoriaRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Subcategoria subcategoria) {
		subcategoriaRepository.save(subcategoria);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Subcategoria findById(Integer subcategoriaId) {
		return subcategoriaRepository.findById(subcategoriaId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Subcategoria subcategoria) {
		subcategoriaRepository.save(subcategoria);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Subcategoria> findAllActive() {
		return subcategoriaRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Subcategoria findByNombre(String nombre) {
		return subcategoriaRepository.findByNombre(nombre);
	}
}
