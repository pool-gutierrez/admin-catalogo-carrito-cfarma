package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.TipoComprobante;

public interface TipoComprobanteService {
	List<TipoComprobante> findAll();
	TipoComprobante findById(Integer tipoComprobanteId);
	void update(TipoComprobante tipoComprobante);
}
