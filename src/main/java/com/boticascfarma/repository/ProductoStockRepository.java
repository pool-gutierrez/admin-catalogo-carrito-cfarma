package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;

public interface ProductoStockRepository extends JpaRepository<ProductoStock, Integer> {
	List<ProductoStock> findByProducto(Producto producto);
	ProductoStock findByProductoAndSede(Producto producto, Sede sede);
}
