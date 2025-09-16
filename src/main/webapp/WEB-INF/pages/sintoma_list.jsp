<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Sintoma</title>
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
		                        Listado de síntomas
		                    </h3>
				    	</div>
				    	<div class="col-6 text-end">
				      		<a href="/cfarmaadmin/sintoma/registrar" class="btn btn-outline-primary">
				      			<i class="fas fa-plus-circle"></i> Nuevo síntoma</a>
				    	</div>
					 	<hr class="mb-3" />
					 	<span class="text-secondary mb-3">El ítem "No aplica" no se puede modificar ni cambiar estado.</span>
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Nombre</th>
										<th>Descripción</th>
										<th>Estado</th>
										<th style="width:150px">Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${sintomas}">
									<tr>
										<th>${sintomas.indexOf(list)+1}</th>
										<td>${list.nombre}</td>
										<td>${list.descripcion}</td>
										<td>
											<c:if test="${list.estado == true}">
												<span class="badge bg-success">ACTIVO</span>
											</c:if> <c:if test="${list.estado == false}">
												<span class="badge bg-danger">INACTIVO</span>
											</c:if>
										</td>
										<td style="width:150px">
											<c:if test="${list.sintomaId != 1}">
												<a href="/cfarmaadmin/sintoma/actualizar/${list.sintomaId}"
													class="btn btn-warning" data-toggle="tooltip" title="Editar">
													<i class="fas fa-pen"></i></a>
											</c:if>
											<c:if test="${list.estado == true && list.sintomaId != 1}">
												<a href="/cfarmaadmin/sintoma/desactivar/${list.sintomaId}"
													class="btn btn-danger" data-toggle="tooltip" title="Desactivar">
													<i class="fas fa-ban"></i></a>
											</c:if>
											<c:if test="${list.estado == false && list.sintomaId != 1}">
												<a href="/cfarmaadmin/sintoma/activar/${list.sintomaId}"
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