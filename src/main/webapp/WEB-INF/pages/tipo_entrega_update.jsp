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
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Editar tipo de entrega
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="g-3" name="" method="post" modelAttribute="tipoEntrega" 
		                    	autocomplete="off">
		                    	<div class="col-md-12 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" readonly="true" 
										cssClass="form-control" placeholder="Nombre" required="true" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Precio</label>
								    <form:input type="number" step="0.01" path="precio"
										cssClass="form-control" placeholder="Precio" 
										onkeypress="return validarDecimal(event, this)" 
										required="required" min="0.1" max="9999" minlength="1" maxlength="9" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción</label>
								    <form:input type="text" path="descripcion" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Descripción" required="true"
										minlength="3" maxlength="300" />
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/tipo-entrega/registrar-horario/${tipoEntrega.tipoEntregaId}" 
										class="btn btn-primary btn-lg">
										<i class="fa-solid fa-clock"></i> Registrar horario
									</a>
									<a href="/cfarmaadmin/tipo-entrega/" class="btn btn-secondary btn-lg">
										<i class="fas fa-times-circle"></i> Cancelar
									</a>
								</div>
							</form:form>
		                </div>
		                
		                <h3>Horarios de entrega</h3>
		                <hr class="mb-3" />
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>#</th>
										<th>Hora inicial</th>
										<th>Hora final</th>
										<th>Descripción</th>
										<th>Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${tipoEntrega.itemsHorarioEntrega}">
										<tr>
											<th>${tipoEntrega.itemsHorarioEntrega.indexOf(list)+1}</th>
											<td>${list.horaInicial}</td>
											<td>${list.horaFinal}</td>
											<td>${list.descripcion}</td>
											<td>
												<a href="/cfarmaadmin/tipo-entrega/actualizar-horario/${list.horarioEntregaId}"
													class="btn btn-warning"><i class="fas fa-pen"></i>
												</a>
												<a href="/cfarmaadmin/tipo-entrega/eliminar-horario/${list.horarioEntregaId}"
													class="btn btn-danger"><i class="fas fa-trash"></i></a>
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