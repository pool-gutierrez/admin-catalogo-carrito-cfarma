<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Empleado</title>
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
									Las contraseñas no coinciden, inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<c:if test="${param.user != null}">
							<div class="alert alert-danger d-flex align-items-center mb-4"
								role="alert">
								<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
								<div class="alert-dismissible fade show">
									El nombre de usuario o el DNI ya está registrado para otro usuario, 
									inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Editar empleado
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="empleado" 
		                    	autocomplete="off">
		                    	<div class="col-md-6 mb-3">
								    <label class="form-label">Nombres</label>
								    <form:input type="text" path="nombres" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Nombres" required="true"
										minlength="3" maxlength="50" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Apellidos</label>
								    <form:input type="text" path="apellidos" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Apellidos" required="true"
										minlength="3" maxlength="50" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">DNI</label>
								    <form:input type="text" path="dni" onkeypress="return validarNumeros(event)" 
										cssClass="form-control" placeholder="DNI" required="true"
										minlength="8" maxlength="8" onblur="validarDni()" id="dni"/>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Celular</label>
								    <form:input type="text" path="celular" onkeypress="return validarNumeros(event)" 
										cssClass="form-control" placeholder="Celular" required="true"
										minlength="9" maxlength="9" onblur="validarCelular()" id="celular"/>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Correo</label>
								    <form:input type="email" path="correo" onkeypress="return validarCorreo(event)" 
										cssClass="form-control" placeholder="Correo" required="true"
										minlength="3" maxlength="100" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Dirección</label>
								    <form:input type="text" path="direccion" onkeypress="return validarDireccion(event)" 
										cssClass="form-control" placeholder="Dirección" required="true"
										minlength="3" maxlength="200" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Cargo</label>
								    <form:select path="cargo" cssClass="form-select select-car" required="true">
										<form:option value="" hidden="true">Seleccione un cargo</form:option>
										<c:forEach var="cargo" items="${cargos}">
											<form:option value="${cargo.cargoId}" label="${cargo.nombre}"
												selected="${empleado.cargo.cargoId==cargo.cargoId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Sede</label>
								    <form:select path="sede" cssClass="form-select select-sed" required="true">
										<form:option value="" hidden="true">Seleccione una sede</form:option>
										<c:forEach var="sede" items="${sedes}">
											<form:option value="${sede.sedeId}" label="${sede.nombre}"
												selected="${empleado.sede.sedeId==sede.sedeId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Nombre de usuario</label>
								    <form:input type="text" path="usuario" onkeypress="return validarUsuario(event)" 
										cssClass="form-control" placeholder="Nombre de usuario" required="true"
										minlength="3" maxlength="50" />
								</div>
								<span class="text-secondary">Si no desea cambiar la contraseña del empleado, deje el campo vacío.</span>
								<hr class="mb-3">
								<div class="col-md-6 mb-3">
								    <label class="form-label">Contraseña nueva</label>
								    <form:password path="contrasena" 
										cssClass="form-control" placeholder="Contraseña nueva" 
										minlength="8" maxlength="100" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Confirmar contraseña nueva</label>
								    <input type="password" name="newPassword" class="form-control" 
								    	placeholder="Confirmar contraseña nueva" minlength="8" maxlength="100" />
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/empleado/" class="btn btn-secondary btn-lg">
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