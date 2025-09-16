package com.boticascfarma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.PedidoService;
import com.boticascfarma.service.ProductoStockService;
import com.boticascfarma.util.PedidoEstado;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

	@Autowired
	private PedidoService pedidoService;
	@Autowired
	private ProductoStockService productoStockService;
	@Autowired
	private GeneralService generalService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarPedidosPorSede(Model model, Authentication authentication) {
		Empleado empleado = generalService.buscarEmpleado(authentication);
		model.addAttribute("pedidos", pedidoService.findBySede(empleado.getSede()));
		return "pedido_list";
	}

	@RequestMapping(value = "/atender/{pedidoId}", method = RequestMethod.GET)
	public String atenderPedido(@PathVariable Integer pedidoId, Authentication authentication) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido/";
		}
		generalService.setPedido(pedido, authentication, PedidoEstado.ATENDIDO.name());
		pedidoService.update(pedido);
		return "redirect:/pedido/";
	}

	@RequestMapping(value = "/enviar/{pedidoId}", method = RequestMethod.GET)
	public String enviarPedido(@PathVariable Integer pedidoId, Authentication authentication) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido/";
		}
		generalService.setPedido(pedido, authentication, PedidoEstado.ENVIADO.name());
		pedidoService.update(pedido);
		return "redirect:/pedido/";
	}

	@RequestMapping(value = "/cerrar/{pedidoId}", method = RequestMethod.GET)
	public String cerrarPedido(@PathVariable Integer pedidoId, Authentication authentication) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido/";
		}
		generalService.setPedido(pedido, authentication, PedidoEstado.CERRADO.name());
		pedidoService.update(pedido);
		return "redirect:/pedido/";
	}

	@RequestMapping(value = "/imprimir/comprobante/{pedidoId}", method = RequestMethod.GET)
	public String imprimirComprobante(@PathVariable Integer pedidoId, Model model) {
		Pedido pedido = pedidoService.findById(pedidoId);
		model.addAttribute("pedido", pedido);
		model.addAttribute("pedidoDetalle", generalService.obtenerDetallePedido(pedidoId));
		model.addAttribute("subtotal", generalService.calcularSubtotal(pedidoId));
		if (pedido.getTipoComprobante().getTipoComprobanteId() == 1) {
			return "pedido_comprobante_boleta";
		} else {
			return "pedido_comprobante_factura";
		}
	}
	
	@RequestMapping(value = "/cancelar/{pedidoId}", method = RequestMethod.GET)
	public String cancelarPedido(@PathVariable Integer pedidoId, Authentication authentication) {
		Pedido pedido = pedidoService.findById(pedidoId);
		if (pedido == null) {
			return "redirect:/pedido/";
		}
		pedido.setEstado(PedidoEstado.CANCELADO.name());
		pedidoService.update(pedido);
		for (PedidoDetalle pedidoDetalle : pedido.getItemsDetallePedido()) {
			ProductoStock productoStock = productoStockService.findByProductoAndSede(
					pedidoDetalle.getProducto(), pedido.getSede());
			productoStock.setStock(productoStock.getStock()+pedidoDetalle.getCantidad());
			productoStockService.update(productoStock);
		}
		return "redirect:/pedido/";
	}
}
