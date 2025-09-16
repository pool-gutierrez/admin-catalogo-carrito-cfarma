<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="modal modal-alert fade" tabindex="-1" role="dialog" id="modalInactive">
	<div class="modal-dialog modal-dialog-centered">
		<div class="modal-content rounded-3 shadow">
			<div class="modal-body m-2 text-center">
				<h3 class="mb-4">¿Está seguro que desea desactivar el registro?</h3>
				<p class="mb-4">
					<strong>"${list.nombre}"</strong> se desactivará y no podrá
					utilizarse para futuros registros.
				</p>
				<div class="row">
					<div class="col-6 d-grid gap-2">
						<a href="/cfarmaadmin/categoria/desactivar/${list.categoriaId}"
							class="btn btn-success"><i class="fas fa-thumbs-up"></i> Aceptar</a>
					</div>
					<div class="col-6 d-grid gap-2">
						<button type="button" class="btn btn-danger"
							data-bs-dismiss="modal"><i class="fas fa-thumbs-down"></i> Cancelar</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>