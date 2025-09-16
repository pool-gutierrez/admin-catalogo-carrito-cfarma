package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.SedeRepository;
import com.boticascfarma.service.SedeService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SedeServiceImpl implements SedeService {

	@Autowired
	private SedeRepository sedeRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Sede> findAll() {
		return sedeRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Sede sede) {
		sedeRepository.save(sede);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Sede findById(Integer sedeId) {
		return sedeRepository.findById(sedeId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Sede sede) {
		sedeRepository.save(sede);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Sede> findAllActive() {
		return sedeRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Sede findByNombre(String nombre) {
		return sedeRepository.findByNombre(nombre);
	}
}
