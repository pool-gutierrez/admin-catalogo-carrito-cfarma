package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Sede;

public interface EmpleadoService {
	List<Empleado> findAll();
	void insert(Empleado empleado);
	Empleado findById(Integer empleadoId);
	void update(Empleado empleado);
	Empleado findByUsuario(String usuario);
	List<Empleado> findBySede(Sede sede);
	Empleado findByDni(String dni);
}
