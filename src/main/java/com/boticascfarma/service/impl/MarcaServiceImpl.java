package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Marca;
import com.boticascfarma.repository.MarcaRepository;
import com.boticascfarma.service.MarcaService;

@Service
public class MarcaServiceImpl implements MarcaService {

	@Autowired
	private MarcaRepository marcaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Marca> findAll() {
		return marcaRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Marca marca) {
		marcaRepository.save(marca);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Marca findById(Integer marcaId) {
		return marcaRepository.findById(marcaId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Marca marca) {
		marcaRepository.save(marca);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Marca> findAllActive() {
		return marcaRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Marca findByNombre(String nombre) {
		return marcaRepository.findByNombre(nombre);
	}
}
