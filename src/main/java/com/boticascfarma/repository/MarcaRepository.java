package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {
	List<Marca> findByEstado(Boolean estado);
	Marca findByNombre(String nombre);
}
