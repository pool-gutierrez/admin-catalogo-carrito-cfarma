package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Distrito;
import com.boticascfarma.repository.DistritoRepository;
import com.boticascfarma.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {

	@Autowired
	private DistritoRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Distrito> findAll() {
		return repository.findAll();
	}
}
