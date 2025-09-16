package com.boticascfarma.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.Authentication;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.util.PedidoDashboard;

public interface GeneralService {
	Empleado buscarEmpleado(Authentication authentication);
	void setPedido(Pedido pedido, Authentication authentication, String estado);
	Double calcularSubtotal(Integer pedidoId);
	List<PedidoDetalle> obtenerDetallePedido(Integer pedidoId);
	LocalDateTime agregarHoraInicio(String fecha);
	LocalDateTime agregarHoraFinal(String fecha);
	String cifrarContrasena(String contrasena);
	Double limitarDecimal(Double numero);
	List<PedidoDashboard> nombrarMeses(List<PedidoDashboard> pedidos);
	String convertirArrayDato(List<PedidoDashboard> datos);
	String convertirArrayIngresos(List<PedidoDashboard> datos);
	String convertirArrayCantidades(List<PedidoDashboard> datos);
	List<PedidoDashboard> calcularPorcentaje(List<PedidoDashboard> list, Double total);
}
