package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.TipoEntrega;
import com.boticascfarma.repository.TipoEntregaRepository;
import com.boticascfarma.service.TipoEntregaService;

@Service
public class TipoEntregaServiceImpl implements TipoEntregaService {

	@Autowired
	private TipoEntregaRepository repository;

	@Override
	@Transactional(readOnly = true)
	public List<TipoEntrega> findAll() {
		return repository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public TipoEntrega findById(Integer tipoEntregaId) {
		return repository.findById(tipoEntregaId).orElse(null);
	}

	@Override
	@Transactional
	public void update(TipoEntrega tipoEntrega) {
		repository.save(tipoEntrega);
	}
}
