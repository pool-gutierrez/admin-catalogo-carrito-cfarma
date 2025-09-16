package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Cliente;

public interface ClienteService {
	List<Cliente> findAll();
	Cliente findById(Integer clienteId);
}
