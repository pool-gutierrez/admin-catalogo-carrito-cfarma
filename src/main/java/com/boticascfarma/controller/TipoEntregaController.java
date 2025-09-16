package com.boticascfarma.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.boticascfarma.entity.HorarioEntrega;
import com.boticascfarma.entity.TipoEntrega;
import com.boticascfarma.service.HorarioEntregaService;
import com.boticascfarma.service.TipoEntregaService;

@Controller
@RequestMapping(value = "/tipo-entrega")
public class TipoEntregaController {

	@Autowired
	private TipoEntregaService tipoEntregaService;
	@Autowired
	private HorarioEntregaService horarioEntregaService;

	@RequestMapping(value = { "", "/" }, method = RequestMethod.GET)
	public String listarTipoEntrega(Model model) {
		Collection<TipoEntrega> tipoEntregas = tipoEntregaService.findAll();
		model.addAttribute("tipoEntregas", tipoEntregas);
		return "tipo_entrega_list";
	}

	@RequestMapping(value = "/actualizar/{tipoEntregaId}", method = RequestMethod.GET)
	public String actualizarCategoriaGet(@PathVariable Integer tipoEntregaId, Model model) {
		model.addAttribute("tipoEntrega", tipoEntregaService.findById(tipoEntregaId));
		return "tipo_entrega_update";
	}

	@RequestMapping(value = "/actualizar/{tipoEntregaId}", method = RequestMethod.POST)
	public String actualizarCategoriaPost(@PathVariable Integer tipoEntregaId, TipoEntrega tipoEntrega) {
		tipoEntregaService.update(tipoEntrega);
		return "redirect:/tipo-entrega/";
	}

	/*------------------------------------------------------------------------------------------*/

	@RequestMapping(value = "/registrar-horario/{tipoEntregaId}", method = RequestMethod.GET)
	public String registrarHorarioEntrega(@PathVariable Integer tipoEntregaId, Model model) {
		model.addAttribute("horarioEntrega", new HorarioEntrega());
		model.addAttribute("tipoEntrega", tipoEntregaService.findById(tipoEntregaId));
		return "horario_entrega_save";
	}

	@RequestMapping(value = "/registrar-horario/{tipoEntregaId}", method = RequestMethod.POST)
	public String registrarHorarioEntregaPost(@PathVariable Integer tipoEntregaId, HorarioEntrega horarioEntrega) {
		TipoEntrega tipoEntrega = tipoEntregaService.findById(tipoEntregaId);
		horarioEntrega.setTipoEntrega(tipoEntrega);
		horarioEntregaService.insert(horarioEntrega);
		return "redirect:/tipo-entrega/actualizar/" + tipoEntregaId;
	}

	@RequestMapping(value = "/actualizar-horario/{horarioEntregaId}", method = RequestMethod.GET)
	public String actualizarHorarioEntregaGet(@PathVariable Integer horarioEntregaId, Model model) {
		model.addAttribute("horarioEntrega", horarioEntregaService.findById(horarioEntregaId));
		return "horario_entrega_update";
	}

	@RequestMapping(value = "/actualizar-horario/{horarioEntregaId}", method = RequestMethod.POST)
	public String actualizarHorarioEntregaPost(@PathVariable Integer horarioEntregaId, HorarioEntrega horarioEntrega) {
		TipoEntrega tipoEntrega = horarioEntregaService.findById(horarioEntregaId).getTipoEntrega();
		horarioEntrega.setTipoEntrega(tipoEntrega);
		horarioEntregaService.update(horarioEntrega);
		return "redirect:/tipo-entrega/actualizar/" + tipoEntrega.getTipoEntregaId();
	}

	@RequestMapping(value = "/eliminar-horario/{horarioEntregaId}", method = RequestMethod.GET)
	public String eliminarHorarioEntrega(@PathVariable Integer horarioEntregaId, Model model) {
		Integer tipoEntregaId = horarioEntregaService.findById(horarioEntregaId).getTipoEntrega().getTipoEntregaId();
		horarioEntregaService.delete(horarioEntregaId);
		return "redirect:/tipo-entrega/actualizar/" + tipoEntregaId;
	}
}
