package com.boticascfarma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
	Producto findByNombre(String nombre);
}
