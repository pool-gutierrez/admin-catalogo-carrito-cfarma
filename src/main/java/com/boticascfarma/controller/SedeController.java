package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Sede;
import com.boticascfarma.service.DistritoService;
import com.boticascfarma.service.ProductoStockService;
import com.boticascfarma.service.SedeService;

@Controller
@RequestMapping(value = "/sede")
public class SedeController {

	@Autowired
	private SedeService sedeService;
	@Autowired
	private DistritoService distritoService;
	@Autowired
	private ProductoStockService productoStockService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarSede(Model model) {
		Collection<Sede> sedes = sedeService.findAll();
		model.addAttribute("sedes", sedes);
		return "sede_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarSedeGet(Model model) {
		model.addAttribute("sede", new Sede());
		model.addAttribute("distritos", distritoService.findAll());
		return "sede_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarSedePost(Sede sede, Model model) {
		if (sedeService.findByNombre(sede.getNombre().trim()) != null) {
			model.addAttribute("sede", sede);
			model.addAttribute("distritos", distritoService.findAll());
			model.addAttribute("error", "error");
			return "sede_save";
		}
		sede.setEstado(true);
		sede.setNombre(sede.getNombre().trim());
		sedeService.insert(sede);
		if (sede.getRecepcionPedido().booleanValue() == true) {
			productoStockService.saveBySede(sede);
		}
		return "redirect:/sede/";
	}

	@RequestMapping(value = "/actualizar/{sedeId}", method = RequestMethod.GET)
	public String actualizarSedeGet(@PathVariable Integer sedeId, Model model) {
		Sede sede = sedeService.findById(sedeId);
		if (sede == null) {
			return "redirect:/sede/";
		}
		model.addAttribute("sede", sede);
		model.addAttribute("distritos", distritoService.findAll());
		return "sede_update";
	}

	@RequestMapping(value = "/actualizar/{sedeId}", method = RequestMethod.POST)
	public String actualizarSedePost(@PathVariable Integer sedeId, Sede sede) {
		Sede sedeDb = sedeService.findById(sedeId);
		if (!sedeDb.getNombre().equals(sede.getNombre().trim()) 
				&& sedeService.findByNombre(sede.getNombre().trim()) != null) {
			return "redirect:/sede/actualizar/" + sedeId + "?error";
		}
		sede.setEstado(sedeDb.getEstado());
		sede.setNombre(sede.getNombre().trim());
		if (sedeDb.getEstado().booleanValue() == false) {
			sede.setRecepcionPedido(false);
		}
		sedeService.update(sede);
		if (sede.getRecepcionPedido().booleanValue() == true) {
			if (sede.getRecepcionPedido().booleanValue() != sedeDb.getRecepcionPedido().booleanValue()) {
				productoStockService.updateBySede(sede);
			}
		} else {
			if (sede.getRecepcionPedido().booleanValue() != sedeDb.getRecepcionPedido().booleanValue()) {
				productoStockService.deleteBySede(sede);
			}
		}
		return "redirect:/sede/";
	}

	@RequestMapping(value = "/desactivar/{sedeId}", method = RequestMethod.GET)
	public String desactivarSede(@PathVariable Integer sedeId) {
		Sede sede = sedeService.findById(sedeId);
		sede.setEstado(false);
		sede.setRecepcionPedido(false);
		sedeService.update(sede);
		productoStockService.deleteBySede(sede);
		return "redirect:/sede/";
	}

	@RequestMapping(value = "/activar/{sedeId}", method = RequestMethod.GET)
	public String activarSede(@PathVariable Integer sedeId) {
		Sede sede = sedeService.findById(sedeId);
		sede.setEstado(true);
		sedeService.update(sede);
		productoStockService.updateBySede(sede);
		return "redirect:/sede/";
	}
}
