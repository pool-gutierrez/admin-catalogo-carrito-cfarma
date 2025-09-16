package com.boticascfarma.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.Sede;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
	List<Pedido> findBySedeOrderByPedidoIdDesc(Sede sede);
	List<Pedido> findByEstado(String estado);
	List<Pedido> findByFechaRegistroBetweenAndEstado(LocalDateTime fechaInicio, LocalDateTime fechaFinal,
			String estado);
	List<Pedido> findBySedeAndFechaRegistroBetweenAndEstado(Sede sede, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal, String estado);
	List<Pedido> findBySedeAndEmpleadoAndFechaRegistroBetweenAndEstado(Sede sede, Empleado empleado,
			LocalDateTime fechaInicio, LocalDateTime fechaFinal, String estado);
	List<Pedido> findByClienteAndEstado(Cliente cliente, String estado);	
	List<Pedido> findByClienteAndFechaRegistroBetweenAndEstado(Cliente cliente, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal, String estado);
}
