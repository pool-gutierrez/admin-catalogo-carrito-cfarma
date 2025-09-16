package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Cargo;
import com.boticascfarma.repository.CargoRepository;
import com.boticascfarma.service.CargoService;

@Service
public class CargoServiceImpl implements CargoService {

	@Autowired
	private CargoRepository cargoRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Cargo> findAll() {
		return cargoRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Cargo rol) {
		cargoRepository.save(rol);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Cargo findById(Integer rolId) {
		return cargoRepository.findById(rolId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Cargo rol) {
		cargoRepository.save(rol);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Cargo> findAllActive() {
		return cargoRepository.findByEstado(true);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Cargo findByNombre(String nombre) {
		return cargoRepository.findByNombre(nombre);
	}
}
