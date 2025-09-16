package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.service.CategoriaService;
import com.boticascfarma.service.SubcategoriaService;

@Controller
@RequestMapping(value = "/subcategoria")
public class SubcategoriaController {

	@Autowired
	private SubcategoriaService subcategoriaService;
	@Autowired
	private CategoriaService categoriaService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarSubcategoriaGet(Model model) {
		Collection<Subcategoria> subcategorias = subcategoriaService.findAll();
		model.addAttribute("subcategorias", subcategorias);
		return "subcategoria_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarSubcategoriaGet(Model model) {
		model.addAttribute("subcategoria", new Subcategoria());
		model.addAttribute("categorias", categoriaService.findAllActive());
		return "subcategoria_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarSubcategoriaPost(Subcategoria subcategoria, Model model) {
		if (subcategoriaService.findByNombre(subcategoria.getNombre().trim()) != null) {
			model.addAttribute("subcategoria", subcategoria);
			model.addAttribute("categorias", categoriaService.findAllActive());
			model.addAttribute("error", "error");
			return "subcategoria_save";
		}
		subcategoria.setEstado(true);
		subcategoria.setNombre(subcategoria.getNombre().trim());
		subcategoriaService.insert(subcategoria);
		return "redirect:/subcategoria/";
	}

	@RequestMapping(value = "/actualizar/{subcategoriaId}", method = RequestMethod.GET)
	public String actualizarCategoriaGet(@PathVariable Integer subcategoriaId, Model model) {
		Subcategoria subcategoria = subcategoriaService.findById(subcategoriaId);
		if (subcategoria == null) {
			return "redirect:/subcategoria/";
		}
		model.addAttribute("subcategoria", subcategoria);
		model.addAttribute("categorias", categoriaService.findAll());
		return "subcategoria_update";
	}

	@RequestMapping(value = "/actualizar/{subcategoriaId}", method = RequestMethod.POST)
	public String actualizarCategoriaPost(@PathVariable Integer subcategoriaId, Subcategoria subcategoria) {
		Subcategoria subcategoriaDb = subcategoriaService.findById(subcategoriaId);
		if (!subcategoriaDb.getNombre().equals(subcategoria.getNombre().trim()) 
				&& subcategoriaService.findByNombre(subcategoria.getNombre().trim()) != null) {
			return "redirect:/subcategoria/actualizar/" + subcategoriaId + "?error";
		}
		subcategoria.setEstado(subcategoriaDb.getEstado());
		subcategoria.setNombre(subcategoria.getNombre().trim());
		subcategoriaService.update(subcategoria);
		return "redirect:/subcategoria/";
	}

	@RequestMapping(value = "/desactivar/{subcategoriaId}", method = RequestMethod.GET)
	public String desactivarCategoria(@PathVariable Integer subcategoriaId) {
		Subcategoria subcategoria = subcategoriaService.findById(subcategoriaId);
		subcategoria.setEstado(false);
		subcategoriaService.update(subcategoria);
		return "redirect:/subcategoria/";
	}

	@RequestMapping(value = "/activar/{subcategoriaId}", method = RequestMethod.GET)
	public String activarCategoria(@PathVariable Integer subcategoriaId) {
		Subcategoria subcategoria = subcategoriaService.findById(subcategoriaId);
		subcategoria.setEstado(true);
		subcategoriaService.update(subcategoria);
		return "redirect:/subcategoria/";
	}
}
