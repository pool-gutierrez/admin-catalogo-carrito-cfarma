package com.boticascfarma.service.impl;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.repository.CategoriaRepository;
import com.boticascfarma.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public Collection<Categoria> findAll() {
		return categoriaRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Categoria categoria) {
		categoriaRepository.save(categoria);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Categoria findById(Integer categoriaId) {
		return categoriaRepository.findById(categoriaId).orElse(null);
	}

	@Override
	@Transactional
	public void update(Categoria categoria) {
		categoriaRepository.save(categoria);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Collection<Categoria> findAllActive() {
		return categoriaRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Categoria findByNombre(String nombre) {
		return categoriaRepository.findByNombre(nombre);
	}
}
