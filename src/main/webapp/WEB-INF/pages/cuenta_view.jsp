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
						<div class="col-6 text-start">
							<h3 class="mb-3">
		                        Mi cuenta
		                    </h3>
						</div>
						<div class="col-6 text-end mb-3">
							<a href="/cfarmaadmin/cuenta/" class="btn btn-warning">
								<i class="fas fa-pen"></i> Editar</a>
						</div>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="empleado">
								<div class="col-md-6 mb-3">
								    <label class="form-label">Nombres</label>
								    <form:input type="text" path="nombres" readonly="true"
										cssClass="form-control" placeholder="Nombres" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Apellidos</label>
								    <form:input type="text" path="apellidos" readonly="true"
										cssClass="form-control" placeholder="Apellidos" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">DNI</label>
								    <form:input type="text" path="dni" readonly="true"
										cssClass="form-control" placeholder="DNI" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Celular</label>
								    <form:input type="text" path="celular" readonly="true"
										cssClass="form-control" placeholder="Celular" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Correo</label>
								    <form:input type="email" path="correo" readonly="true"
										cssClass="form-control" placeholder="Correo"  />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Dirección</label>
								    <form:input type="text" path="direccion" readonly="true"
										cssClass="form-control" placeholder="Dirección"  />
								</div>
								
								<div class="col-md-6 mb-3">
								    <label class="form-label">Nombre de usuario</label>
								    <form:input type="text" path="usuario" readonly="true"
										cssClass="form-control" placeholder="Nombre de usuario" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Cargo</label>
								    <form:input path="cargo.nombre" readonly="true"
										cssClass="form-control" placeholder="Cargo"/>
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Sede</label>
								    <form:input path="sede.nombre" readonly="true"
										cssClass="form-control" placeholder="Sede" />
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