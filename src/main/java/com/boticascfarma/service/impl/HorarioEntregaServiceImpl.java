package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.TipoEntrega;
import com.boticascfarma.repository.HorarioEntregaRepository;
import com.boticascfarma.service.HorarioEntregaService;

@Service
public class HorarioEntregaServiceImpl implements HorarioEntregaService {

	@Autowired
	private HorarioEntregaRepository repository;

	@Override
	@Transactional(readOnly = true)
	public List<HorarioEntrega> findAll() {
		return repository.findAll();
	}

	@Override
	@Transactional
	public void insert(HorarioEntrega horarioEntrega) {
		repository.save(horarioEntrega);
	}

	@Override
	@Transactional(readOnly = true)
	public HorarioEntrega findById(Integer horarioEntregaId) {
		return repository.findById(horarioEntregaId).orElse(null);
	}

	@Override
	@Transactional
	public void update(HorarioEntrega horarioEntrega) {
		repository.save(horarioEntrega);	
	}

	@Override
	@Transactional(readOnly = true)
	public List<HorarioEntrega> findByTipoEntrega(TipoEntrega tipoEntrega) {
		return repository.findByTipoEntrega(tipoEntrega);
	}
	
	@Override
	@Transactional
	public void delete(Integer horarioEntregaId) {
		repository.deleteById(horarioEntregaId);
	}
}
