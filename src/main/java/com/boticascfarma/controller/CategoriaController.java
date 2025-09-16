package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Categoria;
import com.boticascfarma.service.CategoriaService;

@Controller
@RequestMapping(value = "/categoria")
public class CategoriaController {

	@Autowired
	private CategoriaService categoriaService;

	@RequestMapping(value = { "/", "" }, method = RequestMethod.GET)
	public String listarCategoriaGet(Model model) {
		Collection<Categoria> categorias = categoriaService.findAll();
		model.addAttribute("categorias", categorias);
		return "categoria_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarCategoriaGet(Model model) {
		model.addAttribute("categoria", new Categoria());
		return "categoria_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarCategoriaPost(Categoria categoria, Model model) {
		if (categoriaService.findByNombre(categoria.getNombre().trim()) != null) {
			model.addAttribute("cargo", categoria);
			model.addAttribute("error", "error");
			return "categoria_save";
		}
		categoria.setEstado(true);
		categoria.setNombre(categoria.getNombre().trim());
		categoriaService.insert(categoria);
		return "redirect:/categoria/";
	}

	@RequestMapping(value = "/actualizar/{categoriaId}", method = RequestMethod.GET)
	public String actualizarCategoriaGet(@PathVariable Integer categoriaId, Model model) {
		Categoria categoria = categoriaService.findById(categoriaId);
		if (categoria == null) {
			return "redirect:/categoria/";
		}
		model.addAttribute("categoria", categoria);
		return "categoria_update";
	}

	@RequestMapping(value = "/actualizar/{categoriaId}", method = RequestMethod.POST)
	public String actualizarCategoriaPost(@PathVariable Integer categoriaId, Categoria categoria) {
		Categoria categoriaDb = categoriaService.findById(categoriaId);
		if (!categoriaDb.getNombre().equals(categoria.getNombre().trim()) 
				&& categoriaService.findByNombre(categoria.getNombre().trim()) != null) {
			return "redirect:/categoria/actualizar/" + categoriaId + "?error";
		}
		categoria.setEstado(categoriaDb.getEstado());
		categoria.setNombre(categoria.getNombre().trim());
		categoriaService.update(categoria);
		return "redirect:/categoria/";
	}

	@RequestMapping(value = "/desactivar/{categoriaId}", method = RequestMethod.GET)
	public String desactivarCategoria(@PathVariable Integer categoriaId) {
		Categoria categoria = categoriaService.findById(categoriaId);
		categoria.setEstado(false);
		categoriaService.update(categoria);
		return "redirect:/categoria/";
	}

	@RequestMapping(value = "/activar/{categoriaId}", method = RequestMethod.GET)
	public String activarCategoria(@PathVariable Integer categoriaId) {
		Categoria categoria = categoriaService.findById(categoriaId);
		categoria.setEstado(true);
		categoriaService.update(categoria);
		return "redirect:/categoria/";
	}
}
