package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Cargo;

public interface CargoRepository extends JpaRepository<Cargo, Integer>{
	List<Cargo> findByEstado(Boolean estado);
	Cargo findByNombre(String nombre);
}
