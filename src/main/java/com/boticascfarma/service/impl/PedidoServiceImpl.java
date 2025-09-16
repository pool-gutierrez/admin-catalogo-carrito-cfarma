package com.boticascfarma.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Cliente;
import com.boticascfarma.entity.Empleado;
import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.repository.PedidoRepository;
import com.boticascfarma.service.PedidoService;
import com.boticascfarma.util.PedidoDashboard;
import com.boticascfarma.util.PedidoEstado;

@Service
public class PedidoServiceImpl implements PedidoService {

	@Autowired
	private PedidoRepository pedidoRepository;
	@Autowired
	private EntityManager entityManager;
	private String estado = PedidoEstado.CERRADO.name();

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findAll() {
		return pedidoRepository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findBySede(Sede sede) {
		return pedidoRepository.findBySedeOrderByPedidoIdDesc(sede);
	}

	@Override
	@Transactional(readOnly = true)
	public Pedido findById(Integer pedidoId) {
		return pedidoRepository.findById(pedidoId).orElse(null);
	}

	@Override
	@Transactional
	public void update(Pedido pedido) {
		pedidoRepository.save(pedido);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findByEstado(String estado) {
		return pedidoRepository.findByEstado(estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findByFechaRegistroBetween(LocalDateTime fechaInicio, LocalDateTime fechaFinal) {
		return pedidoRepository.findByFechaRegistroBetweenAndEstado(fechaInicio, fechaFinal, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findBySedeAndFechaRegistroBetween(Sede sede, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal) {
		return pedidoRepository.findBySedeAndFechaRegistroBetweenAndEstado(sede, fechaInicio, fechaFinal, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findBySedeAndEmpleadoAndFechaRegistroBetween(Sede sede, Empleado empleado,
			LocalDateTime fechaInicio, LocalDateTime fechaFinal) {
		return pedidoRepository.findBySedeAndEmpleadoAndFechaRegistroBetweenAndEstado(sede, empleado, fechaInicio,
				fechaFinal, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findByCliente(Cliente cliente) {
		return pedidoRepository.findByClienteAndEstado(cliente, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> findByClienteAndFechaRegistroBetween(Cliente cliente, LocalDateTime fechaInicio,
			LocalDateTime fechaFinal) {
		return pedidoRepository.findByClienteAndFechaRegistroBetweenAndEstado(cliente, fechaInicio, fechaFinal, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public PedidoDashboard findByTotalIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.multiselect(builder.sum(rootPedido.get("montoTotal")));
		PedidoDashboard dashboard = new PedidoDashboard(
				entityManager.createQuery(query).getSingleResult().getMontoTotal());
		return dashboard;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByEmpleadoIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootPedido.get("empleado"));
		query.orderBy(builder.desc(builder.sum(rootPedido.get("montoTotal"))));
		query.multiselect(rootPedido.get("empleado"), builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					pedido.getEmpleado().getNombres() + " " + pedido.getEmpleado().getApellidos(),
					pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByClienteIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootPedido.get("cliente"));
		query.orderBy(builder.desc(builder.sum(rootPedido.get("montoTotal"))));
		query.multiselect(rootPedido.get("cliente"), builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					pedido.getCliente().getNombres() + " " + pedido.getCliente().getApellidos(),
					pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByClienteCantidad() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		Join<Pedido, PedidoDetalle> rootDetalle = rootPedido.join("itemsDetallePedido");
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootPedido.get("cliente"));
		query.orderBy(builder.desc(builder.sum(rootDetalle.get("cantidad"))));
		query.multiselect(rootPedido.get("cliente"), builder.sum(rootDetalle.get("cantidad")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					pedido.getCliente().getNombres() + " " + pedido.getCliente().getApellidos(),
					pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByDistritoIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		Join<Pedido, Sede> rootSede = rootPedido.join("sede");

		Expression<Integer> fechaCierre = builder.function("YEAR", Integer.class, rootPedido.get("fechaCierre"));
		Predicate estado = builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name());
		Predicate fecha = builder.equal(fechaCierre, LocalDateTime.now().getYear());
		Predicate consultaFinal = builder.and(estado, fecha);

		query.where(consultaFinal);
		query.groupBy(rootSede.get("distrito"));
		query.orderBy(builder.desc(builder.sum(rootPedido.get("montoTotal"))));
		query.multiselect(rootPedido.get("sede"), builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(pedido.getSede().getDistrito().getNombre(),
					pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findBySedeIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);

		Expression<Integer> fechaCierre = builder.function("YEAR", Integer.class, rootPedido.get("fechaCierre"));
		Predicate estado = builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name());
		Predicate fecha = builder.equal(fechaCierre, LocalDateTime.now().getYear());
		Predicate consultaFinal = builder.and(estado, fecha);

		query.where(consultaFinal);
		query.groupBy(rootPedido.get("sede"));
		query.orderBy(builder.desc(builder.sum(rootPedido.get("montoTotal"))));
		query.multiselect(rootPedido.get("sede"), builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(pedido.getSede().getNombre(), pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByFechaIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);

		Expression<String> nombreMes = builder.function("MONTHNAME", String.class, rootPedido.get("fechaCierre"));
		Expression<Integer> fechaCierre = builder.function("YEAR", Integer.class, rootPedido.get("fechaCierre"));
		Predicate estado = builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name());
		Predicate fecha = builder.equal(fechaCierre, LocalDateTime.now().getYear());
		Predicate consultaFinal = builder.and(estado, fecha);

		query.where(consultaFinal);
		query.groupBy(nombreMes);
		query.orderBy(builder.desc(nombreMes));
		query.multiselect(nombreMes, builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(pedido.getDireccionEntrega(), pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByFechaCantidad() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		Join<Pedido, PedidoDetalle> rootDetalle = rootPedido.join("itemsDetallePedido");

		Expression<String> nombreMes = builder.function("MONTHNAME", String.class, rootPedido.get("fechaCierre"));
		Expression<Integer> fechaCierre = builder.function("YEAR", Integer.class, rootPedido.get("fechaCierre"));
		Predicate estado = builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name());
		Predicate fecha = builder.equal(fechaCierre, LocalDateTime.now().getYear());
		Predicate consultaFinal = builder.and(estado, fecha);

		query.where(consultaFinal);
		query.groupBy(nombreMes);
		query.orderBy(builder.desc(nombreMes));
		query.multiselect(nombreMes, builder.sum(rootDetalle.get("cantidad")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(pedido.getDireccionEntrega(), pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByTipoEntregaIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);
		Root<Pedido> rootPedido = query.from(Pedido.class);
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootPedido.get("tipoEntrega"));
		query.orderBy(builder.desc(builder.sum(rootPedido.get("montoTotal"))));
		query.multiselect(rootPedido.get("tipoEntrega"), builder.sum(rootPedido.get("montoTotal")));

		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (Pedido pedido : entityManager.createQuery(query).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(pedido.getTipoEntrega().getNombre(),
					pedido.getMontoTotal());
			dashboards.add(dashboard);
		}
		return dashboards;
	}
}
