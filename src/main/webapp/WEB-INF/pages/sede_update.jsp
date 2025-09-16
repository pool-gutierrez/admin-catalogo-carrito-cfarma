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
						<c:if test="${param.error != null}">
							<div class="alert alert-danger d-flex align-items-center mb-4"
								role="alert">
								<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
								<div class="alert-dismissible fade show">
									El nombre de la sede ya se encuentra registrado, inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Editar sede
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="sede" 
		                    	autocomplete="off">
		                    	<div class="col-md-6 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" 
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Nombre" required="true"
										minlength="3" maxlength="50" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Distrito</label>
								    <form:select path="distrito" cssClass="form-select select-dis" id="floatingSelect"
										aria-label="Floating label select example" required="true">
										<form:option value="" hidden="true">Seleccione un distrito</form:option>
										<c:forEach var="distrito" items="${distritos}">
											<form:option value="${distrito.distritoId}" label="${distrito.nombre}" 
											selected="${sede.distrito.distritoId==distrito.distritoId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Dirección</label>
								    <form:input type="text" path="direccion" 
										cssClass="form-control" onkeypress="return validarDireccion(event)" 
										placeholder="Descripción" required="true"
										minlength="3" maxlength="200" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Referencia</label>
								    <form:input type="text" path="referencia" 
										cssClass="form-control" onkeypress="return validarDireccion(event)" 
										placeholder="Referencia" required="true"
										minlength="3" maxlength="100" />
								</div>								
								<c:if test="${sede.estado==false}">
									<div class="col-md-12 row g-3 mb-3">
										<label>La sede está inactiva, no puede recepcionar pedidos</label>
										<div class="col">
											<div class="form-check">									
												<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
													value="true" id="rbTrue" disabled="true"/>
												<label class="form-check-label" for="rbTrue">Si</label>
											</div>
										</div>
										<div class="col">
											<div class="form-check">
												<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
													checked="true" value="false" id="rbFalse" disabled="true"/>
												<label class="form-check-label" for="rbFalse">No</label>
											</div>
										</div>
									</div>
								</c:if>
								<c:if test="${sede.estado==true}">
									<div class="col-md-12 row g-3 mb-3">
										<label>¿Esta sede recepcionará pedidos?</label>
										<c:if test="${sede.recepcionPedido==true}">
											<div class="col">
												<div class="form-check">									
													<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
														checked="true" value="true" id="rbTrue"/>
													<label class="form-check-label" for="rbTrue">Si</label>
												</div>
											</div>
											<div class="col">
												<div class="form-check">
													<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
														value="false" id="rbFalse"/>
													<label class="form-check-label" for="rbFalse">No</label>
												</div>
											</div>
										</c:if>
										<c:if test="${sede.recepcionPedido==false}">
											<div class="col">
												<div class="form-check">									
													<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
														value="true" id="rbTrue"/>
													<label class="form-check-label" for="rbTrue">Si</label>
												</div>
											</div>
											<div class="col">
												<div class="form-check">
													<form:radiobutton path="recepcionPedido" cssClass="form-check-input" 
														checked="true" value="false" id="rbFalse"/>
													<label class="form-check-label" for="rbFalse">No</label>
												</div>
											</div>
										</c:if>
									</div>
								</c:if>
								
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/sede/" class="btn btn-secondary btn-lg">
										<i class="fas fa-times-circle"></i> Cancelar
									</a>
								</div>
							</form:form>
		                </div>
					</div>
			    </div>
			</section>
	    </div>
	</div>
	
	<%@include file="includes/footer.jsp" %>
</body>
</html>