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
				    	<div class="col-6">
				      		<h3 class="d-flex justify-content-between align-items-center mb-3">
		                        Listado de productos
		                    </h3>
				    	</div>
				    	<div class="col-6 text-end">
				    		<button type="button" class="btn btn-outline-primary" data-bs-toggle="modal" data-bs-target="#stockModal">
					            <i class="fa-solid fa-cubes"></i> Stock masivo
					        </button>
				      		<a href="/cfarmaadmin/producto/registrar" class="btn btn-outline-primary">
				      			<i class="fas fa-plus-circle"></i> Nuevo producto</a>
				    	</div>
					 	<hr class="mb-3" />
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>SKU</th>
										<th>Nombre</th>
										<th>Subcategoría</th>
										<th>Marca</th>
										<th>Precio</th>
										<th>Imagen</th>
										<th>Estado</th>
										<th style="width:150px">Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${productos}">
									<tr>
										<th>${list.sku}</th>
										<td>${list.nombre}</td>
										<td>${list.subcategoria.nombre}</td>
										<td>${list.marca.nombre}</td>
										<td>${list.precioVenta}</td>
										<td><img alt="${list.nombre}" src="${list.imagen}" width="100" /></td>
										<td>
											<c:if test="${list.estado == true}">
												<span class="badge bg-success">ACTIVO</span>
											</c:if> <c:if test="${list.estado == false}">
												<span class="badge bg-danger">INACTIVO</span>
											</c:if>
										</td>
										<td style="width:150px">
											<a href="/cfarmaadmin/producto/actualizar/${list.productoId}"
												class="btn btn-warning" data-toggle="tooltip" title="Editar">
												<i class="fas fa-pen"></i>
											</a>
											<c:if test="${list.estado == true}">
												<a href="/cfarmaadmin/producto/desactivar/${list.productoId}" 
													class="btn btn-danger" data-toggle="tooltip" title="Desactivar">
													<i class="fas fa-ban"></i></a>
											</c:if>
											<c:if test="${list.estado == false}">
												<a href="/cfarmaadmin/producto/activar/${list.productoId}" 
													class="btn btn-success" data-toggle="tooltip" title="Activar">
													<i class="fas fa-check-circle"></i></a>
											</c:if>
											<a href="/cfarmaadmin/producto/stock/${list.productoId}" 
												class="btn btn-info" data-toggle="tooltip" title="Ver stock">
												<i class="fas fa-boxes"></i></a>
										</td>
									</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
						<div class="modal fade" id="stockModal" tabindex="-1" aria-hidden="true">
				            <div class="modal-dialog modal-dialog-centered modal-lg">
				                <div class="modal-content">
				                    <div class="modal-header">
				                        <h5 class="modal-title">Stock masivo</h5>
				                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				                    </div>
				                    <form:form action="/cfarmaadmin/producto/actualizar-stock-masivo" name="" method="post">
				                    <div class="modal-body">
				                    	<div class="mb-3">
				                    		<div class="alert alert-warning" role="alert">
												<i class="fa-solid fa-circle-exclamation me-2"></i>Se aplicará el mismo stock a todos los productos que usted seleccione.
											</div>
				                        </div>
				                        <div class="mb-3">
										    <label class="form-label">Productos</label>
									    	<select class="form-select select-pro" required="required" multiple="multiple" 
										    	name="productoId">
												<option value="" hidden="true">Seleccione uno o varios productos</option>
												<c:forEach var="pro" items="${productos}">
													<option value="${pro.productoId}">${pro.nombre}</option>
												</c:forEach>
											</select>
										</div>
				                        <div class="mb-3">
				                        	<label class="form-label">Stock</label>
				                        	<input type="number" min="1" max="99999" onkeypress="return validarNumeros(event)" value="1"
			                                	name="stockUpdate" class="form-control" required="required" placeholder="Nuevo stock">
				                        </div>
				                    </div>
				                    <div class="modal-footer">
				                        <button type="submit" class="btn btn-warning">
											<i class="fas fa-pen"></i> Actualizar
										</button>
										<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
											<i class="fas fa-times-circle"></i> Cancelar</button>
				                    </div>
				                    </form:form>
				                </div>
				            </div>
				        </div>
					</div>
			    </div>
			</section>
	    </div>
	</div>
	
	<%@include file="includes/footer.jsp" %>
</body>
</html>