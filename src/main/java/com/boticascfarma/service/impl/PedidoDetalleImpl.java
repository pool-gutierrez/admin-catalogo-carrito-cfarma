package com.boticascfarma.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.Subcategoria;
import com.boticascfarma.repository.PedidoDetalleRepository;
import com.boticascfarma.service.PedidoDetalleService;
import com.boticascfarma.util.PedidoDashboard;
import com.boticascfarma.util.PedidoEstado;

@Service
public class PedidoDetalleImpl implements PedidoDetalleService {

	@Autowired
	private PedidoDetalleRepository detalleRepository;
	@Autowired
	private EntityManager entityManager;
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDetalle> findByPedido(Pedido pedido) {
		return detalleRepository.findByPedido(pedido);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDetalle> findByProducto(Producto producto) {
		return detalleRepository.findByProducto(producto);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByProductoIngresos() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<PedidoDetalle> query = builder.createQuery(PedidoDetalle.class);
		Root<PedidoDetalle> rootDetalle = query.from(PedidoDetalle.class);
		Join<PedidoDetalle, Pedido> rootPedido = rootDetalle.join("pedido");
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootDetalle.get("producto"));
		query.orderBy(builder.desc(builder.sum(rootDetalle.get("precioUnitario"))));
		query.multiselect(rootDetalle.get("producto"), builder.sum(rootDetalle.get("precioUnitario")));
		
		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (PedidoDetalle detalle : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					detalle.getProducto().getNombre(),
					detalle.getPrecioUnitario());
			dashboards.add(dashboard);
		}
		return dashboards;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByProductoCantidad() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<PedidoDetalle> query = builder.createQuery(PedidoDetalle.class);
		Root<PedidoDetalle> rootDetalle = query.from(PedidoDetalle.class);
		Join<PedidoDetalle, Pedido> rootPedido = rootDetalle.join("pedido");
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootDetalle.get("producto"));
		query.orderBy(builder.desc(builder.sum(rootDetalle.get("cantidad"))));
		query.multiselect(rootDetalle.get("producto"), builder.sum(rootDetalle.get("cantidad")));
		
		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (PedidoDetalle detalle : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					detalle.getProducto().getNombre(),
					detalle.getCantidad());
			dashboards.add(dashboard);
		}
		return dashboards;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findByCategoriaCantidad() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<PedidoDetalle> query = builder.createQuery(PedidoDetalle.class);
		Root<PedidoDetalle> rootDetalle = query.from(PedidoDetalle.class);
		Join<PedidoDetalle, Pedido> rootPedido = rootDetalle.join("pedido");
		Join<PedidoDetalle, Producto> rootProducto = rootDetalle.join("producto");
		Join<Producto, Subcategoria> rootSubcategoria= rootProducto.join("subcategoria");
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootSubcategoria.get("categoria"));
		query.orderBy(builder.desc(builder.sum(rootDetalle.get("cantidad"))));
		query.multiselect(rootDetalle.get("producto"), builder.sum(rootDetalle.get("cantidad")));
		
		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (PedidoDetalle detalle : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					detalle.getProducto().getSubcategoria().getCategoria().getNombre(),
					detalle.getCantidad());
			dashboards.add(dashboard);
		}
		return dashboards;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<PedidoDashboard> findBySubcategoriaCantidad() {
		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<PedidoDetalle> query = builder.createQuery(PedidoDetalle.class);
		Root<PedidoDetalle> rootDetalle = query.from(PedidoDetalle.class);
		Join<PedidoDetalle, Pedido> rootPedido = rootDetalle.join("pedido");
		Join<PedidoDetalle, Producto> rootProducto = rootDetalle.join("producto");
		query.where(builder.equal(rootPedido.get("estado"), PedidoEstado.CERRADO.name()));
		query.groupBy(rootProducto.get("subcategoria"));
		query.orderBy(builder.desc(builder.sum(rootDetalle.get("cantidad"))));
		query.multiselect(rootDetalle.get("producto"), builder.sum(rootDetalle.get("cantidad")));
		
		List<PedidoDashboard> dashboards = new ArrayList<>();
		for (PedidoDetalle detalle : entityManager.createQuery(query).setMaxResults(5).getResultList()) {
			PedidoDashboard dashboard = new PedidoDashboard(
					detalle.getProducto().getSubcategoria().getNombre(),
					detalle.getCantidad());
			dashboards.add(dashboard);
		}
		return dashboards;
	}
}
