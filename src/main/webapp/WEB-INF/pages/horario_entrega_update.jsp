<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Horario de entrega</title>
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
	                        Editar horario de entrega
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="horarioEntrega" 
		                    	autocomplete="off">
		                    	<div class="col-md-12 mb-3">
								    <label class="form-label">Tipo de entrega</label>
								    <input type="text" value="${horarioEntrega.tipoEntrega.nombre}" 
										class="form-control" required="required" readonly="readonly"/>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Hora inicial</label>
								    <form:input type="time" path="horaInicial" 
										cssClass="form-control" placeholder="Hora inicial" 
										required="true" value="${horarioEntrega.horaInicial}"/>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Hora final</label>
								    <form:input type="time" path="horaFinal" 
										cssClass="form-control" placeholder="Hora final" required="true" 
										value="${horarioEntrega.horaFinal}"/>
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción</label>
								    <form:input type="text" path="descripcion" onkeypress="return validarAlfanumerico(event)" 
										cssClass="form-control" placeholder="Descripción" required="true"
										minlength="3" maxlength="30" />
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-success btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/tipo-entrega/actualizar/${horarioEntrega.tipoEntrega.tipoEntregaId}" 
										class="btn btn-secondary btn-lg">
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