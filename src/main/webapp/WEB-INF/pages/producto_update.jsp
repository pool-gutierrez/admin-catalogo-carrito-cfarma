<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Producto</title>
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
									El nombre del producto ya se encuentra registrado, inténtelo de nuevo.
									<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
								</div>
							</div>
						</c:if>
						<h3 class="d-flex justify-content-between align-items-center mb-3">
	                        Editar producto
	                    </h3>
						<div class="col-12">
		                    <form:form cssClass="row g-3" name="" method="post" modelAttribute="producto"
								enctype="multipart/form-data" autocomplete="off">
		                    	<div class="col-md-6 mb-3">
								    <label class="form-label">Nombre</label>
								    <form:input type="text" path="nombre" onkeypress="return validarDireccion(event)" 
										cssClass="form-control" placeholder="Nombre" required="true"
										minlength="3" maxlength="100" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Subcategoría</label>
								    <form:select path="subcategoria" cssClass="form-select select-sub" required="true">
										<form:option value="" hidden="true">Seleccione una subcategoría</form:option>
										<c:forEach var="subcategoria" items="${subcategorias}">
											<form:option value="${subcategoria.subcategoriaId}"
												label="${subcategoria.nombre} - ${subcategoria.categoria.nombre}"
												selected="${producto.subcategoria.subcategoriaId==subcategoria.subcategoriaId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Marca</label>
								    <form:select path="marca" cssClass="form-select select-mar" required="true">
										<form:option value="" hidden="true">Seleccione una marca</form:option>
										<c:forEach var="marca" items="${marcas}">
											<form:option value="${marca.marcaId}" label="${marca.nombre}"
												selected="${producto.marca.marcaId==marca.marcaId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Precio de venta</label>
								    <form:input type="number" step="0.01" onkeypress="return validarDecimal(event, this)" 
								    	path="precioVenta" cssClass="form-control" placeholder="Precio de venta" 
										required="required" min="0.1" max="9999" minlength="1" maxlength="9" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">SKU</label>
								    <form:input type="text" path="sku" onkeypress="return validarDireccion(event)" 
										cssClass="form-control" placeholder="SKU" required="true"
										minlength="6" maxlength="8" />
								</div>
								<div class="col-md-6 mb-3">
								    <label class="form-label">Imagen (Déjelo en blanco si no va a cambiar de imagen)</label>
								    <input type="file" accept="image/*" name="img" class="form-control"/>
								</div>
								
								<div class="col-md-12 mb-3">
									<img alt="${producto.nombre}" src="${producto.imagen}" width="100"/>
								</div>
								
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción corta</label>
								    <form:textarea type="text" path="descripcionCorta" 
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Ingrese una descripción"
										required="required" minlength="3" maxlength="250" rows="2" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Descripción larga</label>
								    <form:textarea type="text" path="descripcionLarga" 
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Ingrese una descripción completa"
										required="required" minlength="3" maxlength="500" rows="2" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Contraindicaciones</label>
								    <form:textarea type="text" path="contraindicacion"
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Ingrese las contraindicaciones del producto"
										required="required" minlength="3" maxlength="500" rows="2" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Advertencia</label>
								    <form:textarea type="text" path="advertencia"
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Ingrese advertencia sobre el producto"
										required="required" minlength="3" maxlength="500" rows="2" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Modo de uso</label>
								    <form:textarea type="text" path="modoUso" 
										cssClass="form-control" onkeypress="return validarAlfanumerico(event)" 
										placeholder="Ingrese el modo de uso"
										minlength="3" maxlength="500" rows="2" />
								</div>
								<div class="col-md-12 mb-3">
								    <label class="form-label">Síntoma (Seleccione "No aplica"" en caso no sea un medicamento)</label>
								    <form:select path="sintoma" cssClass="form-select select-sin" required="true">
										<form:option value="" hidden="true">Seleccione solo si el producto cubre un síntoma</form:option>
										<c:forEach var="sintoma" items="${sintomas}">
											<form:option value="${sintoma.sintomaId}"
												label="${sintoma.nombre}"
												selected="${producto.sintoma.sintomaId==sintoma.sintomaId?'selected':''}" />
										</c:forEach>
									</form:select>
								</div>
								<hr class="mb-4" />
								<div class="text-end">
									<button type="submit" class="btn btn-warning btn-lg">
										<i class="fas fa-pen"></i> Actualizar
									</button>
									<a href="/cfarmaadmin/producto/" class="btn btn-secondary btn-lg">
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