<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Stock de ${producto.nombre}</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
				    	<div class="col-md-8">
				      		<h3 class="d-flex justify-content-between align-items-center mb-3">
		                        Stock de ${producto.nombre}
		                    </h3>
				    	</div>
				    	<div class="col-md-4 text-end">
				      		<button type="button" class="btn btn-outline-primary" data-bs-toggle="modal" data-bs-target="#stockModal">
					            <i class="fa-solid fa-cubes"></i> Stock general
					        </button>
				      		<a href="/cfarmaadmin/producto/" class="btn btn-outline-secondary">
				      			<i class="fas fa-undo"></i> Volver</a>
				    	</div>
					 	<hr class="mb-3" />
					 	<div class="table-responsive mb-3">
							<table id="tblList" class="table table-striped table-hover text-center align-middle">
								<thead>
									<tr>
										<th>Stock</th>
										<th>Sede</th>
										<th>Acción</th>
									</tr>
								</thead>
								<tbody class="table-group-divider">
									<c:forEach var="list" items="${stocks}">
									<tr>
										<th>${list.stock} unid.</th>
										<td>${list.sede.nombre}</td>
										<td>
											<button type="button" class="btn btn-warning" data-bs-toggle="modal" data-bs-target="#stock${list.productoStockId}">
									            <i class="fas fa-pen"></i>
									        </button>
									        <div class="modal fade" id="stock${list.productoStockId}" tabindex="-1" aria-hidden="true">
									            <div class="modal-dialog modal-dialog-centered">
									                <div class="modal-content">
									                    <div class="modal-header">
									                        <h5 class="modal-title">Editar stock</h5>
									                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
									                    </div>
									                    <form:form action="/cfarmaadmin/producto/actualizar-stock/" name="" method="post">
									                    <div class="modal-body">
									                        <input type="hidden" name="productoStockId" value="${list.productoStockId}"/>
									                        <div class="mb-3 text-start">
								                                <label class="form-label">Producto</label>
								                                <input type="text" class="form-control" required="required" 
								                                	value="${producto.nombre}, ${producto.subcategoria.nombre}" 
								                                	readonly="readonly" />
								                            </div>
								                            <div class="mb-3 text-start">
								                                <label class="form-label">Sede</label>
								                                <input type="text" class="form-control" 
																	required="required" value="${list.sede.nombre}" readonly="readonly" />
								                            </div>
								                            <div class="mb-3 text-start">
								                                <label class="form-label">Nuevo stock</label>
								                                <input type="number" min="1" max="99999" onkeypress="return validarNumeros(event)" 
								                                	name="stockUpdate" class="form-control" 
																	required="required" placeholder="Nuevo stock" value="${list.stock}" />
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
										</td>
									</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
						<div class="modal fade" id="stockModal" tabindex="-1" aria-hidden="true">
				            <div class="modal-dialog modal-dialog-centered">
				                <div class="modal-content">
				                    <div class="modal-header">
				                        <h5 class="modal-title">Stock general</h5>
				                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				                    </div>
				                    <form:form action="/cfarmaadmin/producto/actualizar-stock-general" name="" method="post">
				                    <div class="modal-body">
				                    	<div class="mb-3">
				                        	Se aplicará el mismo stock a todas la sedes.
				                        	<input type="hidden" name="productoId" value="${producto.productoId}"/>
				                        </div>
				                        <div class="mb-3">
				                        	<label class="form-label">Producto</label>
				                        	<input type="text" readonly="readonly" value="${producto.nombre}" class="form-control"/>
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