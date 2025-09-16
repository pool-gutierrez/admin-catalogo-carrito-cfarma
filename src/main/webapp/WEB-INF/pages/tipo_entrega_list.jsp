<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Tipo de entrega</title>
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
		                        Listado de tipos de entrega
		                    </h3>
				    	</div>
				    	<div class="col text-end">
				      		Solo puede modificar precio, descripción y los horarios correspondientes a cada tipo de entrega
				    	</div>
					 	<hr class="mb-3" />
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Nombre</th>
										<th>Precio</th>
										<th>Descripción</th>
										<th>Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${tipoEntregas}">
										<tr>
											<th>${tipoEntregas.indexOf(list)+1}</th>
											<td>${list.nombre}</td>
											<td>S/ ${list.precio}</td>
											<td>${list.descripcion}</td>
											<td><a href="/cfarmaadmin/tipo-entrega/actualizar/${list.tipoEntregaId}" 
													class="btn btn-warning" data-toggle="tooltip" title="Editar">
													<i class="fas fa-pen"></i></a>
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