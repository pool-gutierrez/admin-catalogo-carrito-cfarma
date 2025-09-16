<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Subcategoría</title>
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
									El nombre de la subcategoría ya se encuentra registrado, inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Editar subcategoría
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="subcategoria" 
		                    	autocomplete="off">
		                    	<div class="col-md-6 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Nombre" required="true"
										minlength="3" maxlength="300" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Categoría</label>
								    <form:select path="categoria" cssClass="form-select select-cat" required="true">
										<form:option value="" hidden="true">Seleccione una categoría</form:option>
										<c:forEach var="categoria" items="${categorias}">
											<form:option value="${categoria.categoriaId}" label="${categoria.nombre}" selected="${subcategoria.categoria.categoriaId==categoria.categoriaId?'selected':''}"/>
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción</label>
								    <form:input type="text" path="descripcion" onkeypress="return validarLetras(event)" 
										cssClass="form-control" placeholder="Descripción"
										minlength="3" maxlength="300" />
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/subcategoria/" class="btn btn-secondary btn-lg">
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