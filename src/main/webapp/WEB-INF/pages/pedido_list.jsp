<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page import="java.time.format.DateTimeFormatter"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Pedidos</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
				    	<div class="col">
				      		<h3 class="d-flex justify-content-between align-items-center mb-3">
		                        Listado de pedidos
		                    </h3>
				    	</div>
				    	<div class="col text-end">
				      		Aquí podrás visulizar todos los pedidos registrados en tu sede de trabajo.
				    	</div>
					 	<hr class="mb-3" />
					 	<div class="table-responsive mb-3">
					 		<div class="row">
					 			<div class="col-md-6">
					 				<table class="table table-borderless align-middle">
							            <tr id="filter_col1" data-column="2">
							                <td class="text-end">Buscar por DNI cliente </td>
							                <td><input type="text" class="ms-2 form-control column_filter" id="col2_filter"></td>
							            </tr>
								    </table>
					 			</div>
					 			<div class="col-md-6">
					 				<table class="table table-borderless align-middle">
							            <tr id="filter_col2" data-column="7">
							                <td class="text-end">Buscar por estado </td>
							                <td><input type="text" class="ms-2 form-control column_filter" id="col7_filter"></td>
							            </tr>
								    </table>
					 			</div>
					 		</div>
							<table id="tblPedidos" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Fecha de pedido</th>
										<th>DNI Cliente</th>
										<th>Monto total</th>
										<th>Tipo entrega</th>
										<th>Fecha entrega</th>
										<th>Horario entrega</th>
										<th>Estado</th>
										<th style="width:150px">Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${pedidos}">
									<tr>
										<th>${list.pedidoId}</th>
										<td>${list.fechaRegistro.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}</td>
										<td>${list.cliente.dni}</td>
										<td>S/ ${list.montoTotal}</td>
										<td>${list.tipoEntrega.nombre}</td>
										<td>
											<c:if test="${list.fechaEntrega == null}">--</c:if>
											<c:if test="${list.fechaEntrega != null}">
												${list.fechaEntrega.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}</c:if>
										</td>
										<td>
											<c:if test="${list.horarioEntrega == null}">--</c:if>
											<c:if test="${list.horarioEntrega != null}">${list.horarioEntrega}</c:if>
										</td>
										<td>
											<c:if test="${list.estado == 'PENDIENTE'}">
												<span class="badge bg-warning">${list.estado}</span>
											</c:if>
											<c:if test="${list.estado == 'ATENDIDO'}">
												<span class="badge bg-primary">${list.estado}</span>
											</c:if>
											<c:if test="${list.estado == 'ENVIADO'}">
												<span class="badge bg-secondary">${list.estado}</span>
											</c:if>
											<c:if test="${list.estado == 'CERRADO'}">
												<span class="badge bg-success">${list.estado}</span>
											</c:if>
											<c:if test="${list.estado == 'CANCELADO'}">
												<span class="badge bg-danger">${list.estado}</span>
											</c:if>
										</td>
										<td style="width:150px">
											<c:if test="${list.estado == 'PENDIENTE'}">
												<button type="button" class="btn btn-primary" data-bs-toggle="modal" 
													data-bs-target="#pendiente${list.pedidoId}" 
													data-toggle="tooltip" title="Atender pedido">
													<i class="fas fa-clipboard-check"></i></button>
											</c:if>
											<c:if test="${list.estado == 'ATENDIDO'}">
												<button type="button" class="btn btn-secondary" data-bs-toggle="modal" 
													data-bs-target="#atendido${list.pedidoId}" 
													data-toggle="tooltip" title="Enviar pedido">
													<i class="fas fa-paper-plane"></i></button>
											</c:if>
											<c:if test="${list.estado == 'ENVIADO'}">
												<button type="button" class="btn btn-success" data-bs-toggle="modal" 
													data-bs-target="#enviado${list.pedidoId}" 
													data-toggle="tooltip" title="Cerrar pedido">
													<i class="fas fa-cash-register"></i></button>
											</c:if>
											<button type="button" class="btn btn-info" data-bs-toggle="modal" 
													data-bs-target="#detalle${list.pedidoId}" 
													data-toggle="tooltip" title="Ver detalle">
													<i class="fas fa-eye"></i></button>
											<%@include file="includes/pedido_modal.jsp" %>
										</td>
									</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
					</div>
			    </div>
			</section>
	    </div>
	</div>
	
	<%@include file="includes/footer.jsp" %>
</body>
</html>