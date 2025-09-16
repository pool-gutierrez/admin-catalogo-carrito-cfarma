<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.time.format.DateTimeFormatter" %>

<div class="table-responsive my-3">
	<table id="tblReporteProducto"
		class="table table-striped table-hover text-center align-middle table-borderless w-100 tbl-reporte-ventas">
		<thead>
			<tr>
				<th colspan="10">Reporte de ventas por producto 
					<c:if test="${fInicio!= null}">desde ${fInicio} hasta ${fFin}</c:if>
				</th>
			</tr>
			<tr>
				<th>#</th>
				<th>Fecha</th>
				<th>Distrito de venta</th>
				<th>Entrega</th>
				<th>Producto</th>
				<th>Subcategoría</th>
				<th>Cantidad</th>
				<th>Precio unitario</th>
				<th>Monto</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="list" items="${reporteVentasDetallado}">
				<tr>
					<td class="align-middle">${list.pedido.pedidoId}</td>
					<td class="align-middle">${list.pedido.fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}</td>
					<td class="align-middle">${list.pedido.sede.distrito.nombre}</td>
					<td class="align-middle">${list.pedido.tipoEntrega.nombre}</td>
					<td class="align-middle">${list.producto.nombre}</td>
					<td class="align-middle">${list.producto.subcategoria.nombre}</td>
					<td class="align-middle">${list.cantidad}</td>
					<td class="align-middle">S/ ${list.precioUnitario}</td>
					<td class="align-middle">S/ ${list.cantidad*list.precioUnitario}</td>
				</tr>
			</c:forEach>
		</tbody>
		<tfoot>
            <tr>
            	<th>#</th>
				<th>Fecha</th>
				<th>Distrito de venta</th>
				<th>Entrega</th>
				<th>Producto</th>
				<th>Subcategoría</th>
				<th>Cantidad</th>
				<th>Precio unitario</th>
				<th>Monto</th>
            </tr>
        </tfoot>
	</table>
</div>