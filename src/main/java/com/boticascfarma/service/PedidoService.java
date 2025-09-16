package com.boticascfarma.service;

import java.time.LocalDateTime;
import java.util.List;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.util.PedidoDashboard;

public interface PedidoService {
	List<Pedido> findAll();
	List<Pedido> findBySede(Sede sede);
	Pedido findById(Integer pedidoId);
	void update(Pedido pedido);
	List<Pedido> findByEstado(String estado);
	List<Pedido> findByFechaRegistroBetween(LocalDateTime fechaInicio, LocalDateTime fechaFinal);
	List<Pedido> findBySedeAndFechaRegistroBetween(Sede sede, LocalDateTime fechaInicio, LocalDateTime fechaFinal);
	List<Pedido> findBySedeAndEmpleadoAndFechaRegistroBetween(Sede sede, Empleado empleado, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal);
	List<Pedido> findByCliente(Cliente cliente);
	List<Pedido> findByClienteAndFechaRegistroBetween(Cliente cliente, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal);
	PedidoDashboard findByTotalIngresos();
	List<PedidoDashboard> findByEmpleadoIngresos();
	List<PedidoDashboard> findByClienteIngresos();
	List<PedidoDashboard> findByClienteCantidad();
	List<PedidoDashboard> findByDistritoIngresos();
	List<PedidoDashboard> findBySedeIngresos();
	List<PedidoDashboard> findByFechaIngresos();
	List<PedidoDashboard> findByFechaCantidad();
	List<PedidoDashboard> findByTipoEntregaIngresos();
}
