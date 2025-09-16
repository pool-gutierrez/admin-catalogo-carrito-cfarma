package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.TipoPago;
import com.boticascfarma.repository.TipoPagoRepository;
import com.boticascfarma.service.TipoPagoService;

@Service
public class TipoPagoServiceImpl implements TipoPagoService {

	@Autowired
	private TipoPagoRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public List<TipoPago> findAll() {
		return repository.findAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public TipoPago findById(Integer tipoPagoId) {
		return repository.findById(tipoPagoId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(TipoPago tipoPago) {
		repository.save(tipoPago);	
	}
}
