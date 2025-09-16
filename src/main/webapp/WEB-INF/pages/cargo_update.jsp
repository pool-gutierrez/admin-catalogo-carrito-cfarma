<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Cargo</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
						<c:if test="${param.rol != null}">
							<div class="alert alert-danger d-flex align-items-center mb-4"
								role="alert">
								<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
								<div class="alert-dismissible fade show">
									Debe seleccionar al menos un rol para el cargo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<c:if test="${param.error != null}">
							<div class="alert alert-danger d-flex align-items-center mb-4"
								role="alert">
								<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
								<div class="alert-dismissible fade show">
									El nombre del cargo ya se encuentra registrado, inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Actualizar cargo
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="g-3" name="" method="post" modelAttribute="cargo" 
		                    	autocomplete="off">
		                    	<div class="col-md-12 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Nombre" required="true"
										minlength="3" maxlength="30" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción</label>
								    <form:input type="text" path="descripcion" onkeypress="return validarAlfanumerico(event)" 
										cssClass="form-control" placeholder="Descripción"
										minlength="3" maxlength="100" />
								</div>
								<div class="col-md-12 mb-3">
									<label class="form-label">Roles</label><br/>
								    <c:forEach var="rol" items="${roles}">
										<input type="checkbox" id="chk${rol.rolId}" name="chkRol"
											value="${rol.rolId}" class="ms-3" 
												<c:forEach var="itemRol" items="${cargo.itemsRol}">
													${itemRol.rolId==rol.rolId?'checked':''}
												</c:forEach> />
										<label for="chk${rol.rolId}">${rol.nombre} - ${rol.descripcion}</label><br>
									</c:forEach>
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-primary btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/cargo/" class="btn btn-secondary btn-lg">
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