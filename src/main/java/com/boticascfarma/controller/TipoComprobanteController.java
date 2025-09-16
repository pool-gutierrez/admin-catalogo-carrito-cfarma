package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.TipoComprobante;
import com.boticascfarma.service.TipoComprobanteService;

@Controller
@RequestMapping(value = "tipo-comprobante")
public class TipoComprobanteController {

	@Autowired
	private TipoComprobanteService tipoComprobanteService;
	
	@RequestMapping(value = {"","/"}, method = RequestMethod.GET)
	public String listarTipoComprobante(Model model) {
		Collection<TipoComprobante> comprobantes = tipoComprobanteService.findAll();
		model.addAttribute("comprobantes", comprobantes);
		return "tipo_comprobante_list";
	}
	
	@RequestMapping(value = "/actualizar/{tipoComprobanteId}", method = RequestMethod.GET)
	public String actualizarTipoComprobanteGet(@PathVariable Integer tipoComprobanteId, Model model) {
		model.addAttribute("tipoComprobante", tipoComprobanteService.findById(tipoComprobanteId));
		return "tipo_comprobante_update";
	}
	
	@RequestMapping(value = "/actualizar/{tipoComprobanteId}", method = RequestMethod.POST)
	public String actualizartipoComprobantePost(@PathVariable Integer tipoComprobanteId, TipoComprobante tipoComprobante) {
		tipoComprobante.setCorrelativo(0);
		tipoComprobanteService.update(tipoComprobante);
		return "redirect:/tipo-comprobante/";
	}
}
