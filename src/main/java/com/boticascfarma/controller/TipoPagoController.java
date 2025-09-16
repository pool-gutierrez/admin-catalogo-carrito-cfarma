package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.TipoPago;
import com.boticascfarma.service.TipoPagoService;

@Controller
@RequestMapping(value = "tipo-pago")
public class TipoPagoController {

	@Autowired
	private TipoPagoService tipoPagoService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarTipoPagoGet(Model model) {
		Collection<TipoPago> tipoPagos = tipoPagoService.findAll();
		model.addAttribute("tipoPagos", tipoPagos);
		return "tipo_pago_list";
	}

	@RequestMapping(value = "/actualizar/{tipoPagoId}", method = RequestMethod.GET)
	public String actualizarTipoPagoGet(@PathVariable Integer tipoPagoId, Model model) {
		model.addAttribute("tipoPago", tipoPagoService.findById(tipoPagoId));
		return "tipo_pago_update";
	}

	@RequestMapping(value = "/actualizar/{tipoPagoId}", method = RequestMethod.POST)
	public String actualizarTipoPagoPost(@PathVariable Integer tipoPagoId, TipoPago tipoPago) {
		tipoPagoService.update(tipoPago);
		return "redirect:/tipo-pago/";
	}
}
