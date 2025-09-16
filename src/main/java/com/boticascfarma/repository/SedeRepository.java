package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Sede;

public interface SedeRepository extends JpaRepository<Sede, Integer> {
	List<Sede> findByEstado(Boolean estado);
	Sede findByNombre(String nombre);
}
