<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.time.format.DateTimeFormatter" %>

<div class="table-responsive my-3">
	<table id="tblReporte1"
		class="table table-striped table-hover text-center align-middle table-borderless w-100 tbl-reporte-ventas">
		<thead>
			<tr>
				<th colspan="9">Reporte de ventas general 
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
				<th>Monto total</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="list" items="${reporteVentasGeneral}">
				<tr>
					<td class="align-middle">${list.pedidoId}</td>
					<td class="align-middle">${list.fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}</td>
					<td class="align-middle">${list.cliente.nombres}
						${list.cliente.apellidos}</td>
					<td class="align-middle">${list.empleado.nombres}
						${list.empleado.apellidos}</td>
					<td class="align-middle">${list.sede.nombre}</td>
					<td class="align-middle">${list.tipoComprobante.nombre}</td>
					<td class="align-middle">${list.tipoEntrega.nombre}</td>
					<td class="align-middle">${list.tipoPago.nombre}</td>
					<td class="align-middle">S/ ${list.montoTotal}</td>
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
				<th>Monto total</th>
            </tr>
        </tfoot>
	</table>
</div>