<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.time.format.DateTimeFormatter" %>

<div class="table-responsive my-3">
	<table id="tblReporte2"
		class="table table-striped table-hover text-center align-middle table-borderless w-100 tbl-reporte-ventas">
		<thead class="thead-dark">
			<tr>
				<th colspan="10">Reporte de ventas detallado 
					<c:if test="${fInicio!= null}">desde ${fInicio} hasta ${fFin}</c:if>
				</th>
			</tr>
			<tr>
				<th>#</th>
				<th>Fecha</th>
				<th>Cliente</th>
				<th>Empleado</th>
				<th>Sede</th>
				<th>Comprobante</th>
				<th>Entrega</th>
				<th>Pago</th>
				<th>Producto</th>
				<th>Cantidad</th>
			</tr>
		</thead>
		<tbody class="table-group-divider">
			<c:forEach var="list" items="${reporteVentasDetallado}">
				<tr>
					<td class="align-middle">${list.pedido.pedidoId}</td>
					<td class="align-middle">${list.pedido.fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}</td>
					<td class="align-middle">${list.pedido.cliente.nombres}
						${list.pedido.cliente.apellidos}</td>
					<td class="align-middle">${list.pedido.empleado.nombres}
						${list.pedido.empleado.apellidos}</td>
					<td class="align-middle">${list.pedido.sede.nombre}</td>
					<td class="align-middle">${list.pedido.tipoComprobante.nombre}</td>
					<td class="align-middle">${list.pedido.tipoEntrega.nombre}</td>
					<td class="align-middle">${list.pedido.tipoPago.nombre}</td>
					<td class="align-middle">${list.producto.nombre}</td>
					<td class="align-middle">${list.cantidad}</td>
				</tr>
			</c:forEach>
		</tbody>
		<tfoot>
            <tr>
            	<th>#</th>
				<th>Fecha</th>
				<th>Cliente</th>
				<th>Empleado</th>
				<th>Sede</th>
				<th>Comprobante</th>
				<th>Entrega</th>
				<th>Pago</th>
				<th>Producto</th>
				<th>Cantidad</th>
            </tr>
        </tfoot>
	</table>
</div>