package com.boticascfarma.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.PedidoDetalleService;
import com.boticascfarma.service.PedidoService;
import com.boticascfarma.util.PedidoDashboard;
import com.boticascfarma.util.PedidoEstado;

@Controller
@RequestMapping("/dashboard")
public class PedidoDashboardController {

	@Autowired
	private PedidoService pedidoService;
	@Autowired
	private PedidoDetalleService detalleService;
	@Autowired
	private GeneralService generalService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String generarDashboardEmpleadoIngresos(Model model) {
		Double total = pedidoService.findByTotalIngresos().getIngreso();
		Integer cerrados = pedidoService.findByEstado(PedidoEstado.CERRADO.name()).size();
		Integer pendientes = pedidoService.findByEstado(PedidoEstado.PENDIENTE.name()).size();
		Double promedio = 0.0;
		if (!(total == null || cerrados == null)) {
			promedio = generalService.limitarDecimal(total / cerrados);
		}

		List<PedidoDashboard> ingresosPorEmpleado = pedidoService.findByEmpleadoIngresos();
		List<PedidoDashboard> ingresosPorCliente = pedidoService.findByClienteIngresos();
		List<PedidoDashboard> cantidadesPorCliente = pedidoService.findByClienteCantidad();
		List<PedidoDashboard> ingresosPorProducto = detalleService.findByProductoIngresos();
		List<PedidoDashboard> cantidadesPorProducto = detalleService.findByProductoCantidad();
		List<PedidoDashboard> ingresosPorDistrito = pedidoService.findByDistritoIngresos();
		List<PedidoDashboard> ingresosPorSede = pedidoService.findBySedeIngresos();
		List<PedidoDashboard> ingresosPorMeses = pedidoService.findByFechaIngresos();
		List<PedidoDashboard> cantidadesPorMeses = pedidoService.findByFechaCantidad();
		List<PedidoDashboard> cantidadesPorCategoria = detalleService.findByCategoriaCantidad();
		List<PedidoDashboard> cantidadesPorSubcategoria = detalleService.findBySubcategoriaCantidad();
		List<PedidoDashboard> ingresosPorTipoEntrega = pedidoService.findByTipoEntregaIngresos();

		List<PedidoDashboard> porcentajePorEmpleado = generalService.calcularPorcentaje(ingresosPorEmpleado, total);
		List<PedidoDashboard> porcentajePorDistrito = generalService.calcularPorcentaje(ingresosPorDistrito, total);
		List<PedidoDashboard> porcentajePorSede = generalService.calcularPorcentaje(ingresosPorSede, total);
		List<PedidoDashboard> porcentajePorTipoEntrega = generalService.calcularPorcentaje(ingresosPorTipoEntrega,
				total);

		model.addAttribute("empleadoIngresosNombre", generalService.convertirArrayDato(ingresosPorEmpleado));
		model.addAttribute("empleadoIngresosDinero", generalService.convertirArrayIngresos(ingresosPorEmpleado));
		model.addAttribute("empleadoIngresosPorcentaje", generalService.convertirArrayIngresos(porcentajePorEmpleado));

		model.addAttribute("clienteIngresosNombre", generalService.convertirArrayDato(ingresosPorCliente));
		model.addAttribute("clienteIngresosDinero", generalService.convertirArrayIngresos(ingresosPorCliente));
		model.addAttribute("clienteCantidadNombre", generalService.convertirArrayDato(cantidadesPorCliente));
		model.addAttribute("clienteCantidadNumero", generalService.convertirArrayIngresos(cantidadesPorCliente));

		model.addAttribute("productoIngresosNombre", generalService.convertirArrayDato(ingresosPorProducto));
		model.addAttribute("productoIngresosDinero", generalService.convertirArrayIngresos(ingresosPorProducto));
		model.addAttribute("productoCantidadNombre", generalService.convertirArrayDato(cantidadesPorProducto));
		model.addAttribute("productoCantidadNumero", generalService.convertirArrayCantidades(cantidadesPorProducto));

		model.addAttribute("distritoIngresosNombre", generalService.convertirArrayDato(ingresosPorDistrito));
		model.addAttribute("distritoIngresosIngresos", generalService.convertirArrayIngresos(ingresosPorDistrito));
		model.addAttribute("sedeIngresosNombre", generalService.convertirArrayDato(ingresosPorSede));
		model.addAttribute("sedeIngresosIngresos", generalService.convertirArrayIngresos(ingresosPorSede));
		model.addAttribute("distritoIngresosPorcentaje", generalService.convertirArrayIngresos(porcentajePorDistrito));
		model.addAttribute("sedeIngresosPorcentaje", generalService.convertirArrayIngresos(porcentajePorSede));

		model.addAttribute("mesesIngresosNombre",
				generalService.convertirArrayDato(generalService.nombrarMeses(ingresosPorMeses)));
		model.addAttribute("mesesIngresosDinero", generalService.convertirArrayIngresos(ingresosPorMeses));
		model.addAttribute("mesesCantidadNombre",
				generalService.convertirArrayDato(generalService.nombrarMeses(cantidadesPorMeses)));
		model.addAttribute("mesesCantidadNumero", generalService.convertirArrayIngresos(cantidadesPorMeses));

		model.addAttribute("categoriaCantidadNombre", generalService.convertirArrayDato(cantidadesPorCategoria));
		model.addAttribute("categoriaCantidadNumero", generalService.convertirArrayCantidades(cantidadesPorCategoria));
		model.addAttribute("subcategoriaCantidadNombre", generalService.convertirArrayDato(cantidadesPorSubcategoria));
		model.addAttribute("subcategoriaCantidadNumero",
				generalService.convertirArrayCantidades(cantidadesPorSubcategoria));

		model.addAttribute("tipoEntregaIngresosNombre", generalService.convertirArrayDato(ingresosPorTipoEntrega));
		model.addAttribute("tipoEntregaIngresosDinero", generalService.convertirArrayIngresos(ingresosPorTipoEntrega));
		model.addAttribute("tipoEntregaIngresosPorcentaje",
				generalService.convertirArrayIngresos(porcentajePorTipoEntrega));
		model.addAttribute("total", total);
		model.addAttribute("cerrados", cerrados);
		model.addAttribute("pendientes", pendientes);
		model.addAttribute("promedio", promedio);

		return "pedido_dashboard";
	}
}
