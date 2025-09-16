package com.boticascfarma.util;

public class PedidoDashboard {

	private String dato;
	private Double ingreso;
	private Integer cantidad;
	
	public PedidoDashboard() {
		
	}
	
	public PedidoDashboard(Double ingreso) {
		this.ingreso = ingreso;
	}
	
	public PedidoDashboard(String dato, Double ingreso) {
		this.dato = dato;
		this.ingreso = ingreso;
	}
	
	public PedidoDashboard(String dato, Integer cantidad) {
		this.dato = dato;
		this.cantidad = cantidad;
	}

	public String getDato() {
		return dato;
	}

	public void setDato(String dato) {
		this.dato = dato;
	}

	public Double getIngreso() {
		return ingreso;
	}

	public void setIngreso(Double ingreso) {
		this.ingreso = ingreso;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
}
