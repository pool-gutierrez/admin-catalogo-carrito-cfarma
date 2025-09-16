package com.boticascfarma.service;

import java.util.List;

import com.boticascfarma.entity.Pedido;
import com.boticascfarma.entity.PedidoDetalle;
import com.boticascfarma.entity.Producto;
import com.boticascfarma.util.PedidoDashboard;

public interface PedidoDetalleService {
	List<PedidoDetalle> findByPedido(Pedido pedido);
	List<PedidoDetalle> findByProducto(Producto producto);
	List<PedidoDashboard> findByProductoIngresos();
	List<PedidoDashboard> findByProductoCantidad();
	List<PedidoDashboard> findByCategoriaCantidad();
	List<PedidoDashboard> findBySubcategoriaCantidad();
}
