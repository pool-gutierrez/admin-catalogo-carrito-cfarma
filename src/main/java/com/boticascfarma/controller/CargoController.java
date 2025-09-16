package com.boticascfarma.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Rol;
import com.boticascfarma.entity.Cargo;
import com.boticascfarma.service.RolService;
import com.boticascfarma.service.CargoService;

@Controller
@RequestMapping(value = "/cargo")
public class CargoController {

	@Autowired
	private CargoService cargoService;
	@Autowired
	private RolService rolService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarCargosGet(Model model) {
		model.addAttribute("cargos", cargoService.findAll());
		return "cargo_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarCargoGet(Model model) {
		model.addAttribute("cargo", new Cargo());
		model.addAttribute("roles", rolService.findAll());
		return "cargo_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarCargoPost(Cargo cargo, @RequestParam(name = "chkRol", required = false) Integer[] chkRol, 
			Model model) {
		if (chkRol == null) {
			return "redirect:/cargo/registrar?rol";
		}
		if (cargoService.findByNombre(cargo.getNombre().trim()) != null) {
			model.addAttribute("cargo", cargo);
			model.addAttribute("roles", rolService.findAll());
			model.addAttribute("error", "error");
			return "cargo_save";
		}
		Set<Rol> roles = new HashSet<>();
		for (Integer rolId : chkRol) {
			roles.add(new Rol(rolId, "", ""));
		}
		cargo.setEstado(true);
		cargo.setNombre(cargo.getNombre().trim());
		cargo.setItemsRol(roles);
		cargoService.insert(cargo);
		return "redirect:/cargo/";
	}

	@RequestMapping(value = "/actualizar/{cargoId}", method = RequestMethod.GET)
	public String actualizarCargoGet(@PathVariable Integer cargoId, Model model) {
		Cargo cargo = cargoService.findById(cargoId);
		if (cargo == null) {
			return "redirect:/cargo/";
		}
		model.addAttribute("cargo", cargo);
		model.addAttribute("roles", rolService.findAll());
		return "cargo_update";
	}

	@RequestMapping(value = "/actualizar/{cargoId}", method = RequestMethod.POST)
	public String actualizarCargoPost(@PathVariable Integer cargoId, Cargo cargo, Model model, 
			@RequestParam(name = "chkRol", required = false) Integer[] chkRol) {
		Cargo cargoDb = cargoService.findById(cargoId);
		if (chkRol == null) {
			return "redirect:/cargo/actualizar/" + cargoId + "?rol";
		}
		if (!cargoDb.getNombre().equals(cargo.getNombre().trim()) 
				&& cargoService.findByNombre(cargo.getNombre().trim()) != null) {
			return "redirect:/cargo/actualizar/" + cargoId + "?error";
		}
		Set<Rol> roles = new HashSet<>();
		for (Integer rolId : chkRol) {
			roles.add(new Rol(rolId, "", ""));
		}
		cargo.setEstado(cargoDb.getEstado());
		cargo.setNombre(cargo.getNombre().trim());
		cargo.setItemsRol(roles);
		cargoService.update(cargo);
		return "redirect:/cargo/";
	}

	@RequestMapping(value = "/desactivar/{cargoId}", method = RequestMethod.GET)
	public String desactivarCargo(@PathVariable Integer cargoId) {
		Cargo cargo = cargoService.findById(cargoId);
		cargo.setEstado(false);
		cargoService.update(cargo);
		return "redirect:/cargo/";
	}

	@RequestMapping(value = "/activar/{cargoId}", method = RequestMethod.GET)
	public String activarCargo(@PathVariable Integer cargoId) {
		Cargo cargo = cargoService.findById(cargoId);
		cargo.setEstado(true);
		cargoService.update(cargo);
		return "redirect:/cargo/";
	}
}
