package com.boticascfarma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.Producto;

public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalle, Integer> {
	List<PedidoDetalle> findByPedido(Pedido pedido);
	List<PedidoDetalle> findByProducto(Producto producto);
}
