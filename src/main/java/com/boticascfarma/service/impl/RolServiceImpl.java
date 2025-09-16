package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Rol;
import com.boticascfarma.repository.RolRepository;
import com.boticascfarma.service.RolService;

@Service
public class RolServiceImpl implements RolService {

	@Autowired
	private RolRepository repository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Rol> findAll() {
		return repository.findAll();
	}
}
