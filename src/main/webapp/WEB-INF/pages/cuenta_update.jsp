<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Cuenta</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
						<c:if test="${mensaje != null}">
							<div class="alert alert-danger d-flex align-items-center mb-4"
								role="alert">
								<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
								<div class="alert-dismissible fade show">
									${mensaje}
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Mi cuenta
	                    </h3>
	                    <span class="text-secondary mb-4">Solo los siguientes campos pueden ser editados, consultar con el 
	                    	administrador para modificar sus nombres, apellidos, dni, cargo y sede.</span>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="empleado" 
		                    	autocomplete="off">
								<div class="col-md-6 mb-3">
								    <label class="form-label">Celular</label>
								    <form:input type="text" path="celular" onkeypress="return validarNumeros(event)" 
										cssClass="form-control" placeholder="Celular" required="true"
										minlength="9" maxlength="9" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Correo</label>
								    <form:input type="email" path="correo" onkeypress="return validarCorreo(event)" 
										cssClass="form-control" placeholder="Correo" required="true"
										minlength="3" maxlength="100" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Dirección</label>
								    <form:input type="text" path="direccion" onkeypress="return validarDireccion(event)" 
										cssClass="form-control" placeholder="Dirección" required="true"
										minlength="3" maxlength="150" />
								</div>
								<hr class="mb-4" />
								
								<div class="col-md-6 mb-3">
								    <label class="form-label">Nombre de usuario</label>
								    <form:input type="text" path="usuario" onkeypress="return validarAlfanumerico(event)"
										cssClass="form-control" placeholder="Nombre de usuario" required="true"
										minlength="3" maxlength="50" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Contraseña</label>
								    <form:password path="contrasena" required="true" 
										cssClass="form-control" placeholder="Contraseña nueva" 
										minlength="8" maxlength="100" />
								</div>
								
								<div class="form-check mb-4">
									<input class="form-check-input" type="checkbox" name="chkUpdatePassword" id="chkUpdatePassword">
									<label class="form-check-label" for="chkUpdatePassword"> Cambiar contraseña</label>
								</div>
					
								<div id="formUpdatePassword" class="row" style="display: none;">
									<div class="col-md-6">
										<div class="mb-3">
											<label class="form-label">Nueva contraseña</label>
										    <input type="password" id="newPassword" name="newPassword"
												placeholder="Ingrese nueva contraseña"
												class="form-control" minlength="8" maxlength="100" />
										</div>
									</div>
									<div class="col-md-6">
										<div class="mb-3">
										    <label class="form-label">Confirmar nueva contraseña</label>
										    <input type="password" id="newPasswordConfirm" name="newPasswordConfirm"
												placeholder="Confirmar contraseña nueva"
												class="form-control" minlength="8" maxlength="100" />
										</div>
									</div>
								</div>
								<hr class="mb-4" />
								
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/cuenta" class="btn btn-secondary btn-lg">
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