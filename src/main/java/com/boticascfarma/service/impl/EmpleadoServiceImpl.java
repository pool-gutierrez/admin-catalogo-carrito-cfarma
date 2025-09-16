package com.boticascfarma.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Rol;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.EmpleadoRepository;
import com.boticascfarma.service.EmpleadoService;

@Service
public class EmpleadoServiceImpl implements EmpleadoService, UserDetailsService {

	@Autowired
	private EmpleadoRepository empleadoRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Empleado> findAll() {
		return empleadoRepository.findAll();
	}
	
	@Override
	@Transactional
	public void insert(Empleado empleado) {
		empleadoRepository.save(empleado);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Empleado findById(Integer empleadoId) {
		return empleadoRepository.findById(empleadoId).orElse(null);
	}
	
	@Override
	@Transactional
	public void update(Empleado empleado) {
		empleadoRepository.save(empleado);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Empleado findByUsuario(String usuario) {
		return empleadoRepository.findByUsuario(usuario);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Empleado findByDni(String dni) {
		return empleadoRepository.findByDni(dni);
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {		
		Empleado empleado = findByUsuario(username);
		if(empleado!=null) {
			Collection<GrantedAuthority> authorities = new ArrayList<>();
			for (Rol privilegio : empleado.getCargo().getItemsRol()) {
				GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_"+privilegio.getNombre());
				authorities.add(authority);
			}
			
			return new User(empleado.getUsuario(), empleado.getContrasena(), empleado.getEstado(), true, true, true, authorities);
		}
		
		throw new UsernameNotFoundException("Usuario " + username + " no existe en la BD.");
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Empleado> findBySede(Sede sede) {
		return empleadoRepository.findBySede(sede);
	}
}
