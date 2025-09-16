<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="modal fade" id="sedeModal" tabindex="-1"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Seleccione una
					sede</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<div class="modal-body">
					<table id="tblSede"
						class="table table-striped table-hover text-center">
						<thead class="thead-dark">
							<tr>
								<th>#</th>
								<th>Sede</th>
								<th>Distrito</th>
								<th>Acción</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="sede" items="${sedes}">
								<tr>
									<td class="align-middle">${sede.sedeId}</td>
									<td class="align-middle">${sede.nombre}</td>
									<td class="align-middle">${sede.distrito.nombre}</td>
									<td class="align-middle">
										<button class="btn btn-success">
											<i class="fa fa-check-square"></i>
										</button>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>


<div class="modal fade" id="empleadoModal" tabindex="-1"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Seleccione un
					empleado</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<div class="modal-body">
					<table id="tblEmpleado"
						class="table table-striped table-hover text-center">
						<thead class="thead-dark">
							<tr>
								<th>#</th>
								<th>Nombres</th>
								<th>Apellidos</th>
								<th>DNI</th>
								<th>Acción</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="empleado" items="${empleados}">
								<tr>
									<td class="align-middle">${empleado.empleadoId}</td>
									<td class="align-middle">${empleado.nombres}</td>
									<td class="align-middle">${empleado.apellidos}</td>
									<td class="align-middle">${empleado.dni}</td>
									<td class="align-middle">
										<button class="btn btn-success">
											<i class="fa fa-check-square"></i>
										</button>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>


<div class="modal fade" id="productoModal" tabindex="-1"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog modal-xl">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Seleccione un producto</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<div class="modal-body">
					<table id="tblProducto"
						class="table table-striped table-hover text-center">
						<thead class="thead-dark">
							<tr>
								<th>#</th>
								<th>SKU</th>
								<th>Nombre</th>
								<th>Subcategoría</th>
								<th>Acción</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="producto" items="${productos}">
								<tr>
									<td class="align-middle">${producto.productoId}</td>
									<td class="align-middle">${producto.sku}</td>
									<td class="align-middle">${producto.nombre}</td>
									<td class="align-middle">${producto.subcategoria.nombre}</td>
									<td class="align-middle">
										<button class="btn btn-success">
											<i class="fa fa-check-square"></i>
										</button>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>


<div class="modal fade" id="clienteModal" tabindex="-1"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog modal-dialog modal-lg">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Seleccione un cliente</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<div class="modal-body">
					<table id="tblCliente"
						class="table table-striped table-hover text-center">
						<thead class="thead-dark">
							<tr>
								<th>#</th>
								<th>Nombres</th>
								<th>Apellidos</th>
								<th>DNI</th>
								<th>Acción</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="cliente" items="${clientes}">
								<tr>
									<td class="align-middle">${cliente.clienteId}</td>
									<td class="align-middle">${cliente.nombres}</td>
									<td class="align-middle">${cliente.apellidos}</td>
									<td class="align-middle">${cliente.dni}</td>
									<td class="align-middle">
										<button class="btn btn-success">
											<i class="fa fa-check-square"></i>
										</button>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Close</button>
			</div>
		</div>
	</div>
</div>