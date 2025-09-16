package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Sintoma;
import com.boticascfarma.repository.SintomaRepository;
import com.boticascfarma.service.SintomaService;

@Service
public class SintomaServiceImpl implements SintomaService {

	@Autowired
	private SintomaRepository sintomaRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Sintoma> findAll() {
		return sintomaRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Sintoma sintoma) {
		sintomaRepository.save(sintoma);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Sintoma findById(Integer sintomaId) {
		return sintomaRepository.findById(sintomaId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Sintoma sintoma) {
		sintomaRepository.save(sintoma);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Sintoma> findAllActive() {
		return sintomaRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Sintoma findByNombre(String nombre) {
		return sintomaRepository.findByNombre(nombre);
	}
}
