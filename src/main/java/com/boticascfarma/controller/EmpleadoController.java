package com.boticascfarma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.service.EmpleadoService;
import com.boticascfarma.service.GeneralService;
import com.boticascfarma.service.CargoService;
import com.boticascfarma.service.SedeService;

@Controller
@RequestMapping(value = "/empleado")
public class EmpleadoController {

	@Autowired
	private EmpleadoService empleadoService;
	@Autowired
	private CargoService cargoService;
	@Autowired
	private SedeService sedeService;
	@Autowired
	private GeneralService generalService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarEmpleado(Model model) {
		model.addAttribute("empleados", empleadoService.findAll());
		return "empleado_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarEmpleadoGet(Model model) {
		model.addAttribute("empleado", new Empleado());
		model.addAttribute("cargos", cargoService.findAllActive());
		model.addAttribute("sedes", sedeService.findAllActive());
		return "empleado_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarEmpleadoPost(Empleado empleado, Model model) {
		if (empleadoService.findByUsuario(empleado.getUsuario().trim()) != null 
				|| empleadoService.findByDni(empleado.getDni().trim()) != null) {
			model.addAttribute("empleado", empleado);
			model.addAttribute("cargos", cargoService.findAllActive());
			model.addAttribute("sedes", sedeService.findAllActive());
			model.addAttribute("error", "error");
			return "empleado_save";
		}
		empleado.setContrasena(generalService.cifrarContrasena(empleado.getContrasena()));
		empleado.setEstado(true);
		empleado.setUsuario(empleado.getUsuario().trim());
		empleado.setDni(empleado.getDni().trim());
		empleadoService.insert(empleado);
		return "redirect:/empleado/";
	}

	@RequestMapping(value = "/actualizar/{empleadoId}", method = RequestMethod.GET)
	public String actualizarEmpleadoGet(@PathVariable Integer empleadoId, Model model) {
		Empleado empleado = empleadoService.findById(empleadoId);
		if (empleado == null) {
			return "redirect:/empleado/";
		}
		empleado.setContrasena("");
		model.addAttribute("empleado", empleado);
		model.addAttribute("cargos", cargoService.findAll());
		model.addAttribute("sedes", sedeService.findAll());
		return "empleado_update";
	}

	@RequestMapping(value = "/actualizar/{empleadoId}", method = RequestMethod.POST)
	public String actualizarEmpleadoPost(@PathVariable Integer empleadoId, Empleado empleado, Model model,
			@RequestParam(name = "newPassword", required = false) String newPassword) {
		Empleado empleadoDb = empleadoService.findById(empleadoId);
		if (empleado.getContrasena().equals("")) {
			if (!empleadoDb.getUsuario().equals(empleado.getUsuario().trim())  
					&& empleadoService.findByUsuario(empleado.getUsuario()) != null) {
				return "redirect:/empleado/actualizar/"+ empleadoId +"?user";
			}
			if (!empleadoDb.getDni().equals(empleado.getDni().trim())
					&& empleadoService.findByDni(empleado.getDni()) != null) {
				return "redirect:/empleado/actualizar/"+ empleadoId +"?user";
			}
			empleado.setContrasena(empleadoDb.getContrasena());
			empleado.setEstado(empleadoDb.getEstado());
			empleado.setUsuario(empleado.getUsuario().trim());
			empleado.setDni(empleado.getDni().trim());
			empleadoService.update(empleado);
			return "redirect:/empleado/";
		} else {
			if (empleado.getContrasena().equals(newPassword)) {
				if (!empleadoDb.getUsuario().equals(empleado.getUsuario().trim())  
						&& empleadoService.findByUsuario(empleado.getUsuario()) != null) {
					return "redirect:/empleado/actualizar/"+ empleadoId +"?user";
				}
				if (!empleadoDb.getDni().equals(empleado.getDni().trim())
						&& empleadoService.findByDni(empleado.getDni()) != null) {
					return "redirect:/empleado/actualizar/"+ empleadoId +"?user";
				}
				empleado.setContrasena(generalService.cifrarContrasena(empleado.getContrasena()));
				empleado.setEstado(empleadoDb.getEstado());
				empleado.setUsuario(empleado.getUsuario().trim());
				empleado.setDni(empleado.getDni().trim());
				empleadoService.update(empleado);
				return "redirect:/empleado/";
			} else {
				return "redirect:/empleado/actualizar/" + empleado.getEmpleadoId() + "?error";
			}
		}
	}

	@RequestMapping(value = "/desactivar/{empleadoId}", method = RequestMethod.GET)
	public String desactivarEmpleado(@PathVariable Integer empleadoId) {
		Empleado empleado = empleadoService.findById(empleadoId);
		empleado.setEstado(false);
		empleadoService.update(empleado);
		return "redirect:/empleado/";
	}

	@RequestMapping(value = "/activar/{empleadoId}", method = RequestMethod.GET)
	public String activarEmpleado(@PathVariable Integer empleadoId) {
		Empleado empleado = empleadoService.findById(empleadoId);
		empleado.setEstado(true);
		empleadoService.update(empleado);
		return "redirect:/empleado/";
	}
}
