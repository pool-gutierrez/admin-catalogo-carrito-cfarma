<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Tipo de comprobante</title>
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
	                        Editar comprobante
	                    </h3>
	                    <span class="text-secondary mb-3">Al cambiar el número de serie, se reiniciará el contador de comprobantes.</span>
						<div class="col-12">
		                    <form:form cssClass="g-3" name="" method="post" modelAttribute="tipoComprobante" 
		                    	autocomplete="off">
		                    	<div class="col-md-12 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" 
										cssClass="form-control" required="true" readonly="true" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Serie</label>
								    <form:input type="text" path="serie" onkeypress="return validarAlfanumerico(event)" 
										cssClass="form-control" placeholder="Serie de comprobante" required="true"
										minlength="3" maxlength="4" />
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/tipo-comprobante/" class="btn btn-secondary btn-lg">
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