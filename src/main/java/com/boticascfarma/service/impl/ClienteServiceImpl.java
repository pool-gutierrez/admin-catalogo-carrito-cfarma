package com.boticascfarma.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.repository.ClienteRepository;
import com.boticascfarma.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Cliente> findAll() {
		return clienteRepository.findAll();
	}
	
	@Override
	@Transactional(readOnly = true)
	public Cliente findById(Integer clienteId) {
		return clienteRepository.findById(clienteId).orElse(null);
	}
}
