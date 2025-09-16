<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div class="modal fade" id="pendiente${list.pedidoId}" tabindex="-1"
	aria-labelledby="labelPendiente${list.pedidoId}" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Atender pedido</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">¿Está seguro que quiere atender el
				pedido seleccionado?</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<a href="/cfarmaadmin/pedido/atender/${list.pedidoId}"
					class="btn btn-primary">Aceptar</a>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="atendido${list.pedidoId}" tabindex="-1"
	aria-labelledby="labelAtendido${list.pedidoId}" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Enviar pedido</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">¿Está seguro que quiere enviar el
				pedido seleccionado?</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<a href="/cfarmaadmin/pedido/enviar/${list.pedidoId}"
					class="btn btn-primary">Aceptar</a>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="enviado${list.pedidoId}" tabindex="-1"
	aria-labelledby="labelEnviado${list.pedidoId}" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Cerrar pedido</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">¿Está seguro que quiere cerrar el
				pedido seleccionado?</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<a href="/cfarmaadmin/pedido/cerrar/${list.pedidoId}"
					class="btn btn-primary">Aceptar</a>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="cancelarModal" tabindex="-1" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Cancelar pedido</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				¿Estás seguro de que quieres cancelar este pedido? 
                Debe verificar bien los datos antes de cancelar el pedido, y en lo posible comunicarse 
                con el cliente para explicarle el motivo de la cancelación.
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
				<a href="/cfarmaadmin/pedido/cancelar/${list.pedidoId}" class="btn btn-primary">
                	Aceptar</a>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="califModal" tabindex="-1" aria-hidden="true">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title">Calificación del pedido</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<c:if test="${list.calificacion == null}">
					Aún no se ha calificado el pedido.
				</c:if>
				<c:if test="${list.calificacion.pedido.pedidoId == list.pedidoId}">
					<label class="form-label me-2">Productos:</label>
					<span>${list.calificacion.calificacionProductos}</span><br/>
					<label class="form-label me-2">Empleado:</label>
					<span>${list.calificacion.calificacionProductos}</span><br/>
					<label class="form-label me-2">Servicio:</label>
					<span>${list.calificacion.calificacionProductos}</span><br/>
					<label class="form-label">Comentario:</label>
					<textarea class="form-control" placeholder="Comentario" rows="2"
						readonly="readonly">${list.calificacion.comentario}</textarea>
				</c:if>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="detalle${list.pedidoId}" tabindex="-1"
	aria-labelledby="labelDetalle${list.pedidoId}" aria-hidden="true">
	<div
		class="modal-dialog modal-dialog-centered modal-dialog-scrollable modal-xl">
		<div class="modal-content">
			<div class="modal-header">
				<p class="modal-title fs-4">Detalle del pedido <span class="fw-bold">N° ${list.pedidoId}</span>&nbsp;</p>  
				<c:if test="${list.estado == 'PENDIENTE'}">
					<span class="badge bg-warning fs-5">${list.estado}</span>
				</c:if>
				<c:if test="${list.estado == 'ATENDIDO'}">
					<span class="badge bg-primary fs-5">${list.estado}</span>
				</c:if>
				<c:if test="${list.estado == 'ENVIADO'}">
					<span class="badge bg-secondary fs-5">${list.estado}</span>
				</c:if>
				<c:if test="${list.estado == 'CERRADO'}">
					<span class="badge bg-success fs-5">${list.estado}</span>
				</c:if>
				<c:if test="${list.estado == 'CANCELADO'}">
					<span class="badge bg-danger fs-5">${list.estado}</span>
				</c:if>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body text-start">
				<div class="row g-2 p-2">
					<c:if test="${list.estado!='PENDIENTE'}">
						<div class="col mb-3">
							<label class="form-label">Trabajador asignado</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.empleado.nombres} ${list.empleado.apellidos}">
						</div>
					</c:if>
					<div class="col">
						<label class="form-label">Fecha de registro</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.fechaRegistro.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}">
					</div>
					<div class="col">
						<label class="form-label">Hora de registro</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.fechaRegistro.format(DateTimeFormatter.ofPattern('hh:mm a'))}">
					</div>
				</div>
				<hr class="mb-3">
				<h5>Datos del cliente</h5>
				<div class="row g-2 p-2">
					<div class="col-md-12">
						<label class="form-label">Cliente</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.cliente.nombres} ${list.cliente.apellidos}">
					</div>
					<div class="col-md-6">
						<label class="form-label">DNI</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.cliente.dni}">
					</div>
					<div class="col-md-6">
						<label class="form-label">Celular</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.cliente.celular}">
					</div>
				</div>
				
				<hr class="mb-3">
				<h5>Datos de entrega</h5>
				<c:if test="${list.tipoEntrega.tipoEntregaId!=3}">
					<div class="row g-2 p-2">
						<div class="col-md-4">
							<label class="form-label">Tipo</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.tipoEntrega.nombre}">
						</div>
						<c:if test="${list.tipoEntrega.tipoEntregaId==1}">
							<div class="col-md-4">
								<label class="form-label">Fecha seleccionada</label>
								<input type="text" class="form-control" readonly="readonly"
									value="${list.fechaEntrega.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}">
							</div>
							<div class="col-md-4">
								<label class="form-label">Horario seleccionado</label>
								<input type="text" class="form-control" readonly="readonly"
									value="${list.horarioEntrega}">
							</div>
						</c:if>
						<c:if test="${list.tipoEntrega.tipoEntregaId==2}">
							<div class="col-md-4">
								<label class="form-label">Fecha seleccionada</label>
								<input type="text" class="form-control" readonly="readonly"
									value="${list.fechaEntrega.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))}">
							</div>
							<div class="col-md-4">
								<label class="form-label">Hora máxima</label>
								<input type="text" class="form-control" readonly="readonly"
									value="En 90 minutos máximo.">
							</div>
						</c:if>
						<div class="col-md-4">
							<label class="form-label">Distrito</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.sede.distrito.nombre}">
						</div>
						<div class="col-md-8">
							<label class="form-label">Dirección</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.direccionEntrega}">
						</div>
						<div class="col-md-12">
							<label class="form-label">Referencia</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.referenciaEntrega}">
						</div>
					</div>
				</c:if>
				<c:if test="${list.tipoEntrega.tipoEntregaId==3}">
					<div class="row g-2 p-2">
						<div class="col-md-6">
							<label class="form-label">Tipo</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.tipoEntrega.nombre}">
						</div>
						<div class="col-md-6">
							<label class="form-label">Sede seleccionada</label>
							<input type="text" class="form-control" readonly="readonly"
								value="${list.sede.nombre}">
						</div>
					</div>	
				</c:if>
				
				<hr class="mb-3">
				<h5>Datos de pago</h5>
				<div class="row g-2 p-2">
					<div class="col-md-6">
						<label class="form-label">Comprobante</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.tipoComprobante.nombre}">
					</div>
					<div class="col-md-6">
						<label class="form-label">Tipo</label>
						<input type="text" class="form-control" readonly="readonly"
							value="${list.tipoPago.nombre}">
					</div>
				</div>
				<div class="row g-2 p-2">
					<div class="col">
						<label class="form-label">Monto total</label>
						<input type="text" class="form-control" readonly="readonly"
							value="S/ ${list.montoTotal}">
					</div>
					<c:if test="${list.tipoPago.tipoPagoId==2}">
						<div class="col">
							<label class="form-label">Monto a pagar</label>
							<input type="text" class="form-control" readonly="readonly"
								value="S/ ${list.montoPago}">
						</div>
						<div class="col">
							<label class="form-label">Vuelto</label>
							<input type="text" class="form-control" readonly="readonly"
								value="S/ ${Math.round((list.montoPago-list.montoTotal)*100.0)/100.0}">
						</div>
					</c:if>
				</div>
				
				<hr class="mb-2"/>
				<h5>Productos solicitados</h5>

				<div class="table-responsive mb-3">
					<table id="tblList" class="table table-striped table-hover text-center align-middle">
						<thead>
							<tr>
								<th>#</th>
								<th>Producto</th>
								<th>Cantidad</th>
								<th>Precio unitario</th>
								<th>Subtotal</th>
							</tr>
						</thead>
						<tbody class="table-group-divider">
							<c:forEach var="detalle" items="${list.itemsDetallePedido}">
							<tr>
								<th>${list.itemsDetallePedido.indexOf(detalle)+1}</th>
								<td>${detalle.producto.nombre}</td>
								<td>S/ ${Math.round((detalle.precioUnitario)*100.0)/100.0}</td>
								<td>${detalle.cantidad}</td>
								<td>S/ ${Math.round((detalle.precioUnitario*detalle.cantidad)*100.0)/100.0}</td>
							</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
				<c:if test="${list.calificacion.pedido.pedidoId == list.pedidoId}">
					<hr class="mb-2"/>
					<h5>Calificación del pedido</h5>
					<div class="row g-2 p-2">
						<div class="col-4">
							<label class="form-label me-2">Productos:</label>
							<span>${list.calificacion.calificacionProductos}</span>
						</div>
						<div class="col-4">
							<label class="form-label me-2">Empleado:</label>
							<span>${list.calificacion.calificacionEmpleado}</span>
						</div>
						<div class="col-4">
							<label class="form-label me-2">Servicio:</label>
							<span>${list.calificacion.calificacionServicio}</span>
						</div>
						<c:if test="${list.calificacion.comentario != ''}">
							<div class="col-12">
								<label class="form-label">Comentario:</label>
								<textarea class="form-control" rows="2" readonly="readonly">${list.calificacion.comentario}</textarea>
							</div>
						</c:if>
					</div>
				</c:if>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cerrar</button>
				<c:if test="${list.estado != 'PENDIENTE' && list.estado != 'CANCELADO'}">
					<a href="/cfarmaadmin/pedido/imprimir/comprobante/${list.pedidoId}"
						class="btn btn-primary">Imprimir comprobante</a>
				</c:if>
				<c:if test="${list.estado != 'CANCELADO' && list.estado != 'CERRADO'}">
					<button type="button" class="btn btn-danger" data-bs-toggle="modal" 
						data-bs-target="#cancelarModal">Cancelar pedido</button>
				</c:if>
				<c:if test="${list.estado == 'PENDIENTE'}">
					<button type="button" class="btn btn-primary" data-bs-toggle="modal" 
						data-bs-target="#pendiente${list.pedidoId}">
						Atender pedido</button>
				</c:if>
				<c:if test="${list.estado == 'ATENDIDO'}">
					<button type="button" class="btn btn-secondary" data-bs-toggle="modal" 
						data-bs-target="#atendido${list.pedidoId}">
						Enviar pedido</button>
				</c:if>
				<c:if test="${list.estado == 'ENVIADO'}">
					<button type="button" class="btn btn-success" data-bs-toggle="modal" 
						data-bs-target="#enviado${list.pedidoId}">
						Cerrar pedido</button>
				</c:if>
			</div>
		</div>
	</div>
</div>