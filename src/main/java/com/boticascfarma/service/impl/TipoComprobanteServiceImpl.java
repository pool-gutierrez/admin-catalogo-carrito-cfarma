package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.TipoComprobante;
import com.boticascfarma.repository.TipoComprobanteRepository;
import com.boticascfarma.service.TipoComprobanteService;

@Service
public class TipoComprobanteServiceImpl implements TipoComprobanteService {

	@Autowired
	private TipoComprobanteRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public List<TipoComprobante> findAll() {
		return repository.findAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public TipoComprobante findById(Integer tipoComprobanteId) {
		return repository.findById(tipoComprobanteId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(TipoComprobante tipoComprobante) {
		repository.save(tipoComprobante);
	}
}
