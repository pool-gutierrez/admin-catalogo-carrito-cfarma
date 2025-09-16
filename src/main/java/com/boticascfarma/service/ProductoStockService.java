package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;

public interface ProductoStockService {
	List<ProductoStock> findByProducto(Producto producto);
	void insert(ProductoStock productoStock);
	ProductoStock findById(Integer productoStockId);
	ProductoStock findByProductoAndSede(Producto producto, Sede sede);
	void update(ProductoStock productoStock);
	void saveBySede(Sede sede);
	void updateBySede(Sede sede);
	void deleteBySede(Sede sede);
	void updateByProducto(Producto producto, Integer stock);
}
