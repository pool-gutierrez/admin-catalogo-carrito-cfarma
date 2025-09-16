package com.boticascfarma.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.service.ClienteService;
import com.boticascfarma.service.EmpleadoService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.PedidoDetalleService;
import com.boticascfarma.service.PedidoService;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.service.SedeService;
import com.boticascfarma.util.PedidoEstado;

@Controller
@RequestMapping("/reporte")
public class PedidoReporteController {

	@Autowired
	private PedidoService pedidoService;
	@Autowired
	private GeneralService generalService;
	@Autowired
	private PedidoDetalleService detalleService;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private EmpleadoService empleadoService;
	@Autowired
	private ProductoService productoService;
	@Autowired
	private ClienteService clienteService;
	private String estado = PedidoEstado.CERRADO.name();

	@RequestMapping(value = "", method = RequestMethod.GET)
	public String generarReporte(Model model) {
		return "redirect:/reporte/general";
	}
	
	@RequestMapping(value = { "/", "/general" }, method = RequestMethod.GET)
	public String generarReporteGeneral(Model model) {
		List<Pedido> pedidos = pedidoService.findByEstado(estado);
		List<PedidoDetalle> detallePedidos = new ArrayList<>();
		for (Pedido pedido : pedidos) {
			for (PedidoDetalle detalle : detalleService.findByPedido(pedido)) {
				detallePedidos.add(detalle);
			}
		}
		model.addAttribute("reporteVentasGeneral", pedidos);
		model.addAttribute("reporteVentasDetallado", detallePedidos);
		return "pedido_reporte_general";
	}

	@RequestMapping(value = { "/", "/general" }, method = RequestMethod.POST)
	public String generarReporteGeneralPost(Model model,
			@RequestParam(name = "fInicio", required = false) String fInicio,
			@RequestParam(name = "fFin", required = false) String fFin) {
		if (fInicio == null || fFin == null) {
			return "redirect:/reporte/general";
		} else {
			List<Pedido> pedidos = pedidoService.findByFechaRegistroBetween(generalService.agregarHoraInicio(fInicio),
					generalService.agregarHoraFinal(fFin));
			List<PedidoDetalle> detallePedidos = new ArrayList<>();
			for (Pedido pedido : pedidos) {
				for (PedidoDetalle detalle : detalleService.findByPedido(pedido)) {
					detallePedidos.add(detalle);
				}
			}
			model.addAttribute("fInicio", fInicio);
			model.addAttribute("fFin", fFin);
			model.addAttribute("reporteVentasGeneral", pedidos);
			model.addAttribute("reporteVentasDetallado", detallePedidos);
			return "pedido_reporte_general";
		}
	}

	@RequestMapping(value = "/sede", method = RequestMethod.GET)
	public String generarReporteSede(Model model) {
		List<Pedido> pedidos = pedidoService.findByEstado(estado);
		List<PedidoDetalle> detallePedidos = new ArrayList<>();
		for (Pedido pedido : pedidos) {
			for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
				detallePedidos.add(detalle);
			}
		}
		model.addAttribute("sedes", sedeService.findAll());
		model.addAttribute("reporteVentasGeneral", pedidos);
		model.addAttribute("reporteVentasDetallado", detallePedidos);
		return "pedido_reporte_sede";
	}

	@RequestMapping(value = "/sede/{sedeId}", method = RequestMethod.GET)
	public String generarReporteSedeEmpleado(Model model, @PathVariable("sedeId") Integer sedeId) {
		Sede sede = sedeService.findById(sedeId);
		List<Pedido> pedidos = pedidoService.findBySede(sede);
		List<PedidoDetalle> detallePedidos = new ArrayList<>();
		for (Pedido pedido : pedidos) {
			for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
				detallePedidos.add(detalle);
			}
		}
		model.addAttribute("empleados", empleadoService.findBySede(sede));
		model.addAttribute("sedeId", sedeId);
		model.addAttribute("sedeNombre", sede.getNombre());
		model.addAttribute("sedes", sedeService.findAll());
		model.addAttribute("reporteVentasGeneral", pedidos);
		model.addAttribute("reporteVentasDetallado", detallePedidos);
		return "pedido_reporte_sede";
	}

	@RequestMapping(value = "/sede", method = RequestMethod.POST)
	public String generarReporteSedePost(Model model, @RequestParam(name = "sedeId", required = false) Integer sedeId,
			@RequestParam(name = "empleadoId", required = false) Integer empleadoId,
			@RequestParam(name = "fInicio", required = false) String fInicio,
			@RequestParam(name = "fFin", required = false) String fFin) {
		if (sedeId == null || fInicio == null || fFin == null) {
			return "redirect:/reporte/sede";
		} else {
			Sede sede = sedeService.findById(sedeId);
			List<Pedido> pedidos = new ArrayList<>();
			if (empleadoId == null) {
				pedidos = pedidoService.findBySedeAndFechaRegistroBetween(sede, generalService.agregarHoraInicio(fInicio),
						generalService.agregarHoraFinal(fFin));
			} else {
				Empleado empleado = empleadoService.findById(empleadoId);
				pedidos = pedidoService.findBySedeAndEmpleadoAndFechaRegistroBetween(sede, empleado,
						generalService.agregarHoraInicio(fInicio), generalService.agregarHoraFinal(fFin));
				model.addAttribute("empleadoNombre", empleado.getNombres() + empleado.getApellidos());
				model.addAttribute("empleadoId", empleadoId);
			}

			List<PedidoDetalle> detallePedidos = new ArrayList<>();
			for (Pedido pedido : pedidos) {
				for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
					detallePedidos.add(detalle);
				}
			}
			model.addAttribute("sedes", sedeService.findAll());
			model.addAttribute("empleados", empleadoService.findBySede(sede));
			model.addAttribute("fInicio", fInicio);
			model.addAttribute("fFin", fFin);
			model.addAttribute("sedeId", sedeId);
			model.addAttribute("sedeNombre", sede.getNombre());
			model.addAttribute("reporteVentasGeneral", pedidos);
			model.addAttribute("reporteVentasDetallado", detallePedidos);
			return "pedido_reporte_sede";
		}
	}

	@RequestMapping(value = "/producto", method = RequestMethod.GET)
	public String generarReporteProducto(Model model) {
		List<Pedido> pedidos = pedidoService.findByEstado(estado);
		List<PedidoDetalle> detallePedidos = new ArrayList<>();
		for (Pedido pedido : pedidos) {
			for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
				detallePedidos.add(detalle);
			}
		}
		model.addAttribute("productos", productoService.findAll());
		model.addAttribute("reporteVentasDetallado", detallePedidos);
		return "pedido_reporte_producto";
	}

	@RequestMapping(value = "/producto", method = RequestMethod.POST)
	public String generarReporteProductoPost(Model model,
			@RequestParam(name = "productoId", required = false) Integer productoId,
			@RequestParam(name = "fInicio", required = false) String fInicio,
			@RequestParam(name = "fFin", required = false) String fFin) {
		if (productoId == null || fInicio == null || fFin == null) {
			return "redirect:/reporte/producto";
		} else {
			Producto producto = productoService.findById(productoId);
			LocalDateTime fechaInicio = generalService.agregarHoraInicio(fInicio);
			LocalDateTime fechaFin = generalService.agregarHoraFinal(fFin);

			List<PedidoDetalle> pedidoDetalles = detalleService.findByProducto(producto);
			List<PedidoDetalle> pedidoDetallesFiltro1 = new ArrayList<>();
			List<PedidoDetalle> pedidoDetallesFiltro2 = new ArrayList<>();
			for (PedidoDetalle detalle : pedidoDetalles) {
				if (detalle.getPedido().getEstado().equals(PedidoEstado.CERRADO.toString())) {
					pedidoDetallesFiltro1.add(detalle);
				}
			}
			for (PedidoDetalle detalle : pedidoDetallesFiltro1) {
				LocalDateTime fechaRegistro = detalle.getPedido().getFechaRegistro();
				if ((fechaRegistro.isAfter(fechaInicio) && fechaRegistro.isBefore(fechaFin))) {
					pedidoDetallesFiltro2.add(detalle);
				}
			}
			model.addAttribute("fInicio", fInicio);
			model.addAttribute("fFin", fFin);
			model.addAttribute("productoId", productoId);
			model.addAttribute("productoNombre", producto.getNombre());
			model.addAttribute("productos", productoService.findAll());
			model.addAttribute("reporteVentasDetallado", pedidoDetallesFiltro2);
			return "pedido_reporte_producto";
		}
	}

	@RequestMapping(value = "/cliente", method = RequestMethod.GET)
	public String generarReporteCliente(Model model) {
		List<Pedido> pedidos = pedidoService.findByEstado(estado);
		List<PedidoDetalle> detallePedidos = new ArrayList<>();
		for (Pedido pedido : pedidos) {
			for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
				detallePedidos.add(detalle);
			}
		}
		model.addAttribute("clientes", clienteService.findAll());
		model.addAttribute("reporteVentasGeneral", pedidos);
		model.addAttribute("reporteVentasDetallado", detallePedidos);
		return "pedido_reporte_cliente";
	}

	@RequestMapping(value = "/cliente", method = RequestMethod.POST)
	public String generarReporteClientePost(Model model, 
			@RequestParam(name = "clienteId", required = false) Integer clienteId,
			@RequestParam(name = "fInicio", required = false) String fInicio,
			@RequestParam(name = "fFin", required = false) String fFin) {
		if (clienteId == null || fInicio == null || fFin == null) {
			return "redirect:/reporte/cliente";
		} else {
			Cliente cliente = clienteService.findById(clienteId);
			List<Pedido> pedidos = pedidoService.findByClienteAndFechaRegistroBetween(cliente, generalService.agregarHoraInicio(fInicio),
					generalService.agregarHoraFinal(fFin));

			List<PedidoDetalle> detallePedidos = new ArrayList<>();
			for (Pedido pedido : pedidos) {
				for (PedidoDetalle detalle : pedido.getItemsDetallePedido()) {
					detallePedidos.add(detalle);
				}
			}
			model.addAttribute("fInicio", fInicio);
			model.addAttribute("fFin", fFin);
			model.addAttribute("clienteId", clienteId);
			model.addAttribute("clienteNombre", cliente.getNombres() + " " + cliente.getApellidos());
			model.addAttribute("clientes", clienteService.findAll());
			model.addAttribute("reporteVentasGeneral", pedidos);
			model.addAttribute("reporteVentasDetallado", detallePedidos);
			return "pedido_reporte_cliente";
		}
	}
}
