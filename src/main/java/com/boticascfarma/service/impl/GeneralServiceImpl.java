package com.boticascfarma.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.TipoComprobante;
import com.boticascfarma.service.EmpleadoService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.PedidoDetalleService;
import com.boticascfarma.service.TipoComprobanteService;
import com.boticascfarma.util.PedidoDashboard;
import com.boticascfarma.util.PedidoEstado;
import com.google.gson.Gson;


@Service
public class GeneralServiceImpl implements GeneralService {

	@Autowired
	private EmpleadoService empleadoService;
	@Autowired
	private PedidoDetalleService pedidoDetalleService;
	@Autowired
	private TipoComprobanteService comprobanteService;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Override
	public Empleado buscarEmpleado(Authentication authentication) {
		return empleadoService.findByUsuario(authentication.getName());
	}

	@Override
	public void setPedido(Pedido pedido, Authentication authentication, String estado) {
		pedido.setEmpleado(buscarEmpleado(authentication));
		pedido.setEstado(estado);
		if (estado == PedidoEstado.ATENDIDO.name()) {
			pedido.setFechaAtencion(LocalDateTime.now());
			pedido.setSerieComprobante(obtenerSerieComprobante(pedido.getTipoComprobante().getTipoComprobanteId()));
			pedido.setNumeroComprobante(generarNumeroComprobante(pedido.getTipoComprobante()));
		} else if (estado == PedidoEstado.ENVIADO.name()) {
			pedido.setFechaEnvio(LocalDateTime.now());
		} else if (estado == PedidoEstado.CERRADO.name()) {
			pedido.setFechaCierre(LocalDateTime.now());
		}
	}

	@Override
	public Double calcularSubtotal(Integer pedidoId) {
		List<PedidoDetalle> detalles = obtenerDetallePedido(pedidoId);
		Double subtotal = 0.0;
		for (PedidoDetalle pedidoDetalle : detalles) {
			subtotal = subtotal + (pedidoDetalle.getCantidad() * pedidoDetalle.getPrecioUnitario());
		}
		return subtotal;
	}

	@Override
	public List<PedidoDetalle> obtenerDetallePedido(Integer pedidoId) {
		Pedido pedido = new Pedido();
		pedido.setPedidoId(pedidoId);
		return pedidoDetalleService.findByPedido(pedido);
	}

	private String obtenerSerieComprobante(Integer tipoComprobanteId) {
		return comprobanteService.findById(tipoComprobanteId).getSerie();
	}

	private String generarNumeroComprobante(TipoComprobante tipoComprobante) {
		Integer dato = tipoComprobante.getCorrelativo() + 1;
		String numero = "";
		if ((dato >= 1000000) && (dato <= 10000000)) {
			numero = "" + dato;
		}
		if ((dato >= 100000) && (dato <= 1000000)) {
			numero = "0" + dato;
		}
		if ((dato >= 10000) && (dato <= 100000)) {
			numero = "00" + dato;
		}
		if ((dato >= 1000) && (dato <= 10000)) {
			numero = "000" + dato;
		}
		if ((dato >= 100) && (dato <= 1000)) {
			numero = "0000" + dato;
		}
		if ((dato >= 10) && (dato <= 100)) {
			numero = "00000" + dato;
		}
		if (dato < 10) {
			numero = "000000" + dato;
		}
		tipoComprobante.setCorrelativo(tipoComprobante.getCorrelativo()+1);
		comprobanteService.update(tipoComprobante);
		return numero;
	}
	
	@Override
	public LocalDateTime agregarHoraInicio(String fecha) {
		LocalDate fechaFormato = LocalDate.parse(fecha);
		return LocalDateTime.of(fechaFormato.getYear(), fechaFormato.getMonth(), fechaFormato.getDayOfMonth(), 0, 0, 1);
	}
	
	@Override
	public LocalDateTime agregarHoraFinal(String fecha) {
		LocalDate fechaFormato = LocalDate.parse(fecha);
		return LocalDateTime.of(fechaFormato.getYear(), fechaFormato.getMonth(), fechaFormato.getDayOfMonth(), 23, 59, 59);
	}
	
	@Override
	public String cifrarContrasena(String contrasena) {
		return bCryptPasswordEncoder.encode(contrasena);
	}
	
	@Override
	public Double limitarDecimal(Double numero) {
		if (numero == null) {
			numero = 0.0;
		}
		return new BigDecimal(numero).setScale(2, RoundingMode.HALF_UP).doubleValue();
	}

	@Override
	public List<PedidoDashboard> nombrarMeses(List<PedidoDashboard> pedidos) {
		List<PedidoDashboard> setPedidos = new ArrayList<>();
		for (PedidoDashboard pedido : pedidos) {
			switch (pedido.getDato()) {
			case "January":
				pedido.setDato("Enero");
				break;
			case "February ":
				pedido.setDato("Febrero");
				break;
			case "March ":
				pedido.setDato("Marzo");
				break;
			case "April":
				pedido.setDato("Abril");
				break;
			case "May":
				pedido.setDato("Mayo");
				break;
			case "June":
				pedido.setDato("Junio");
				break;
			case "July":
				pedido.setDato("Julio");
				break;
			case "August":
				pedido.setDato("Agosto");
				break;
			case "September":
				pedido.setDato("Setiembre");
				break;
			case "Octuber":
				pedido.setDato("Octubre");
				break;
			case "November":
				pedido.setDato("Noviembre");
				break;
			case "December ":
				pedido.setDato("Diciembre");
				break;
			}
			setPedidos.add(pedido);
		}
		return setPedidos;
	}

	@Override
	public String convertirArrayDato(List<PedidoDashboard> datos) {
		Gson gson = new Gson();
		List<String> arrayText = new ArrayList<>();
		for (PedidoDashboard dashboard : datos) {
			arrayText.add(dashboard.getDato());
		}
		return gson.toJson(arrayText);
	}

	@Override
	public String convertirArrayIngresos(List<PedidoDashboard> datos) {
		Gson gson = new Gson();
		List<Double> arrayText = new ArrayList<>();
		for (PedidoDashboard dashboard : datos) {
			arrayText.add(dashboard.getIngreso());
		}
		return gson.toJson(arrayText);
	}

	@Override
	public String convertirArrayCantidades(List<PedidoDashboard> datos) {
		Gson gson = new Gson();
		List<Integer> arrayText = new ArrayList<>();
		for (PedidoDashboard dashboard : datos) {
			arrayText.add(dashboard.getCantidad());
		}
		return gson.toJson(arrayText);
	}

	@Override
	public List<PedidoDashboard> calcularPorcentaje(List<PedidoDashboard> list, Double total) {
		List<PedidoDashboard> pedidoDashboards = new ArrayList<>();
		for (PedidoDashboard pedidoDashboard : list) {
			PedidoDashboard dashboard = new PedidoDashboard(limitarDecimal((pedidoDashboard.getIngreso() / total) * 100));
			pedidoDashboards.add(dashboard);
		}
		return pedidoDashboards;
	}
}
