package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.repository.ProductoRepository;
import com.boticascfarma.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

	@Autowired
	private ProductoRepository productoRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Producto> findAll() {
		return productoRepository.findAll();
	}

	@Override
	@Transactional
	public void insert(Producto producto) {
		productoRepository.save(producto);
	}

	@Override
	@Transactional(readOnly = true)
	public Producto findById(Integer productoId) {
		return productoRepository.findById(productoId).orElse(null);
	}

	@Override
	@Transactional
	public void update(Producto producto) {
		productoRepository.save(producto);
	}

	@Override
	@Transactional(readOnly = true)
	public Producto findByNombre(String nombre) {
		return productoRepository.findByNombre(nombre);
	}
}
