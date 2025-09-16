<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Sede</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
				    	<div class="col-6">
				      		<h3 class="d-flex justify-content-between align-items-center mb-3">
		                        Listado de sedes
		                    </h3>
				    	</div>
				    	<div class="col-6 text-end">
				      		<a href="/cfarmaadmin/sede/registrar" class="btn btn-outline-primary">
				      			<i class="fas fa-plus-circle"></i> Nueva sede</a>
				    	</div>
					 	<hr class="mb-3" />
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Nombre</th>
										<th>Distrito</th>
										<th>Dirección</th>
										<th>Recepción de pedidos</th>
										<th>Estado</th>
										<th style="width:150px">Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${sedes}">
									<tr>
										<th>${sedes.indexOf(list)+1}</th>
										<td>${list.nombre}</td>
										<td>${list.distrito.nombre}</td>
										<td>${list.direccion}</td>
										<td>
											<c:if test="${list.recepcionPedido == true}">SI</c:if>
											<c:if test="${list.recepcionPedido == false}">NO</c:if>
										</td>
										<td>
											<c:if test="${list.estado == true}">
												<span class="badge bg-success">ACTIVO</span>
											</c:if>
											<c:if test="${list.estado == false}">
												<span class="badge bg-danger">INACTIVO</span>
											</c:if>
										</td>
										<td style="width:150px">
											<a href="/cfarmaadmin/sede/actualizar/${list.sedeId}"
												class="btn btn-warning" data-toggle="tooltip" title="Editar">
												<i class="fas fa-pen"></i>
											</a>
											<c:if test="${list.estado == true}">
												<a href="/cfarmaadmin/sede/desactivar/${list.sedeId}"
													class="btn btn-danger" data-toggle="tooltip" title="Desactivar">
													<i class="fas fa-ban"></i></a>
											</c:if>
											<c:if test="${list.estado == false}">
												<a href="/cfarmaadmin/sede/activar/${list.sedeId}"
													class="btn btn-success" data-toggle="tooltip" title="Activar">
													<i class="fas fa-check-circle"></i></a>
											</c:if>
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