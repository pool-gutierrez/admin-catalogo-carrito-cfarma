package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.Sintoma;
import com.boticascfarma.service.SintomaService;

@Controller
@RequestMapping(value = "/sintoma")
public class SintomaController {

	@Autowired
	private SintomaService sintomaService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarSintoma(Model model) {
		Collection<Sintoma> sintomas = sintomaService.findAll();
		model.addAttribute("sintomas", sintomas);
		return "sintoma_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarSintomaGet(Model model) {
		model.addAttribute("sintoma", new Sintoma());
		return "sintoma_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarSintomaPost(Sintoma sintoma, Model model) {
		if (sintomaService.findByNombre(sintoma.getNombre().trim()) != null) {
			model.addAttribute("sintoma", sintoma);
			model.addAttribute("error", "error");
			return "sintoma_save";
		}
		sintoma.setEstado(true);
		sintoma.setNombre(sintoma.getNombre().trim());
		sintomaService.insert(sintoma);
		return "redirect:/sintoma/";
	}

	@RequestMapping(value = "/actualizar/{sintomaId}", method = RequestMethod.GET)
	public String actualizarSintomaGet(@PathVariable Integer sintomaId, Model model) {
		Sintoma sintoma = sintomaService.findById(sintomaId);
		if (sintoma == null) {
			return "redirect:/sintoma/";
		}
		model.addAttribute("sintoma", sintoma);
		return "sintoma_update";
	}

	@RequestMapping(value = "/actualizar/{sintomaId}", method = RequestMethod.POST)
	public String actualizarSintomaPost(@PathVariable Integer sintomaId, Sintoma sintoma) {
		Sintoma sintomaDb = sintomaService.findById(sintomaId);
		if (!sintomaDb.getNombre().equals(sintoma.getNombre().trim()) 
				&& sintomaService.findByNombre(sintoma.getNombre().trim()) != null) {
			return "redirect:/sintoma/actualizar/" + sintomaId + "?error";
		}
		sintoma.setEstado(sintomaDb.getEstado());
		sintoma.setNombre(sintoma.getNombre().trim());
		sintomaService.update(sintoma);
		return "redirect:/sintoma/";
	}

	@RequestMapping(value = "/desactivar/{sintomaId}", method = RequestMethod.GET)
	public String desactivarSintoma(@PathVariable Integer sintomaId) {
		Sintoma sintoma = sintomaService.findById(sintomaId);
		sintoma.setEstado(false);
		sintomaService.update(sintoma);
		return "redirect:/sintoma/";
	}

	@RequestMapping(value = "/activar/{sintomaId}", method = RequestMethod.GET)
	public String activarSintoma(@PathVariable Integer sintomaId) {
		Sintoma sintoma = sintomaService.findById(sintomaId);
		sintoma.setEstado(true);
		sintomaService.update(sintoma);
		return "redirect:/sintoma/";
	}
}
