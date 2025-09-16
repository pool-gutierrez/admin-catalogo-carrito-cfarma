package com.boticascfarma.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.ProductoStockRepository;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.service.ProductoStockService;
import com.boticascfarma.service.SedeService;

@Service
public class ProductoStockServiceImpl implements ProductoStockService {

	@Autowired
	private ProductoStockRepository repository;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private ProductoService productoService;

	@Override
	@Transactional(readOnly = true)
	public List<ProductoStock> findByProducto(Producto producto) {
		return repository.findByProducto(producto);
	}

	@Override
	@Transactional
	public void insert(ProductoStock productoStock) {
		repository.save(productoStock);
	}
	
	@Override
	@Transactional(readOnly = true)
	public ProductoStock findById(Integer productoStockId) {
		return repository.findById(productoStockId).orElse(null);
	}

	@Override
	@Transactional(readOnly = true)
	public ProductoStock findByProductoAndSede(Producto producto, Sede sede) {
		return repository.findByProductoAndSede(producto, sede);
	}

	@Override
	@Transactional
	public void update(ProductoStock productoStock) {
		repository.save(productoStock);
	}
	
	@Override
	@Transactional
	public void saveBySede(Sede sede) {
		ArrayList<Sede> sedes = (ArrayList<Sede>) sedeService.findAll();
		int i = 1;
		while (i<sedes.size()) {i++;}
		Sede nuevaSede = sedes.get(i-1);
		for(Producto producto : productoService.findAll()) {
			ProductoStock productoStock = new ProductoStock();
			productoStock.setProducto(producto);
			productoStock.setSede(nuevaSede);
			productoStock.setStock(0);
			insert(productoStock);
		}
	}
	
	@Override
	@Transactional
	public void updateBySede(Sede sede) {
		for(Producto producto : productoService.findAll()) {
			ProductoStock productoStock = new ProductoStock();
			productoStock.setProducto(producto);
			productoStock.setSede(sede);
			productoStock.setStock(0);
			this.insert(productoStock);
		}
	}
	
	@Override
	@Transactional
	public void deleteBySede(Sede sede) {
		for(Producto producto : productoService.findAll()) {
			repository.delete(this.findByProductoAndSede(producto, sede));
		}
	}
	
	@Override
	@Transactional
	public void updateByProducto(Producto producto, Integer stock) {
		List<ProductoStock> stocks = findByProducto(producto);
		for(ProductoStock productoStock : stocks) {
			productoStock.setStock(stock);
			insert(productoStock);
		}
	}
}
