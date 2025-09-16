package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Marca;
import com.boticascfarma.service.MarcaService;

@Controller
@RequestMapping(value = "marca")
public class MarcaController {

	@Autowired
	private MarcaService marcaService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarMarca(Model model) {
		Collection<Marca> marcas = marcaService.findAll();
		model.addAttribute("marcas", marcas);
		return "marca_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarMarcaGet(Model model) {
		model.addAttribute("marca", new Marca());
		return "marca_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarMarcaPost(Marca marca, Model model) {
		if (marcaService.findByNombre(marca.getNombre().trim()) != null) {
			model.addAttribute("marca", marca);
			model.addAttribute("error", "error");
			return "marca_save";
		}
		marca.setEstado(true);
		marca.setNombre(marca.getNombre().trim());
		marcaService.insert(marca);
		return "redirect:/marca/";
	}

	@RequestMapping(value = "/actualizar/{marcaId}", method = RequestMethod.GET)
	public String actualizarMarcaGet(@PathVariable Integer marcaId, Model model) {
		Marca marca = marcaService.findById(marcaId);
		if (marca == null) {
			return "redirect:/marca/";
		}
		model.addAttribute("marca", marca);
		return "marca_update";
	}

	@RequestMapping(value = "/actualizar/{marcaId}", method = RequestMethod.POST)
	public String actualizarMarcaPost(@PathVariable Integer marcaId, Marca marca) {
		Marca marcaDb = marcaService.findById(marcaId);
		if (!marcaDb.getNombre().equals(marca.getNombre().trim()) 
				&& marcaService.findByNombre(marca.getNombre().trim()) != null) {
			return "redirect:/marca/actualizar/" + marcaId + "?error";
		}
		marca.setEstado(marcaDb.getEstado());
		marca.setNombre(marca.getNombre().trim());
		marcaService.update(marca);
		return "redirect:/marca/";
	}

	@RequestMapping(value = "/desactivar/{marcaId}", method = RequestMethod.GET)
	public String desactivarMarca(@PathVariable Integer marcaId) {
		Marca marca = marcaService.findById(marcaId);
		marca.setEstado(false);
		marcaService.update(marca);
		return "redirect:/marca/";
	}

	@RequestMapping(value = "/activar/{marcaId}", method = RequestMethod.GET)
	public String activarMarca(@PathVariable Integer marcaId) {
		Marca marca = marcaService.findById(marcaId);
		marca.setEstado(true);
		marcaService.update(marca);
		return "redirect:/marca/";
	}
}
