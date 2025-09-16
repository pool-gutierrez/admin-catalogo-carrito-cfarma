package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Sede;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
	Empleado findByUsuario(String usuario);
	List<Empleado> findBySede(Sede sede);
	Empleado findByDni(String dni);
}
