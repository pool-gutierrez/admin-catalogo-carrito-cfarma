$(document).ready(function() {
	var table = $('table.tbl-reporte-ventas').DataTable({
		language: {
			"sProcessing": "Procesando...",
			"sLengthMenu": "Mostrar _MENU_ registros",
			"sZeroRecords": "No se encontraron resultados",
			"sEmptyTable": "No hay datos para el reporte",
			"sInfo": "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
			"sInfoEmpty": "Mostrando registros del 0 al 0 de un total de 0 registros",
			"sInfoFiltered": "(filtrado de un total de _MAX_ registros)",
			"sSearch": "Buscar:",
			"sInfoThousands": ",",
			"sLoadingRecords": "Cargando...",
			"oPaginate": {
				"sFirst": "Primero",
				"sLast": "Último",
				"sNext": "Siguiente",
				"sPrevious": "Previo"
			},
			"oAria": {
				"sSortAscending": ": Activar para ordenar la columna de manera ascendente",
				"sSortDescending": ": Activar para ordenar la columna de manera descendente"
			},
			"buttons": {
				"copy": "Copiar",
				"colvis": "Visibilidad"
			}
		}, dom: "Bfrtlp",
		buttons: {
			dom: {
				button: {
					className: 'btn'
				}
			},
			buttons: [
				{
					extend: "copy",
					text: '<i class="fas fa-copy"></i>',
					titleAttr: 'Copiar datos',
					className: 'btn btn-primary'
				},
				{
					extend: "csv",
					text: '<i class="fas fa-file-csv"></i>',
					titleAttr: 'Descargar CSV',
					className: 'btn btn-primary'
				},
				{
					extend: "excel",
					text: '<i class="fas fa-file-excel"></i>',
					titleAttr: 'Descargar en Excel',
					className: 'btn btn-primary',
					excelStyles: {
						"template": [
							"blue_medium",
							"header_blue",
							"title_medium"
						]

					}
				},
				{
					extend: "pdf",
					text: '<i class="fas fa-file-pdf"></i>',
					titleAttr: 'Descargar en PDF',
					className: 'btn btn-primary'
				},
				{
					extend: "print",
					text: '<i class="fas fa-print"></i>',
					titleAttr: 'Imprimir',
					className: 'btn btn-success'
				}
			]
		}, scrollX: true, responsive: true,

	});
	$("#search").change(function() {
		var texto = $("#search").val();
		table.search(texto).draw();
	});

	$('#tblSede').DataTable({
		language: returnLenguaje(), info: false, bPaginate: false
	});
	$("#tblSede tbody tr").click(function() {
		var id = $(this).find("td:first-child").text();
		var sede = $(this).find("td:nth-child(2)").text();
		$('#sedeId').val(id);
		$('#sedeNombre').val(sede);
		$('#sedeModal').modal('hide');
		location.href = "/cfarmaadmin/reporte/sede/" + id;
	});

	$('#tblEmpleado').DataTable({
		language: returnLenguaje(), info: false, bPaginate: false
	});
	$("#tblEmpleado tbody tr").click(function() {
		var id = $(this).find("td:first-child").text();
		var nombre = $(this).find("td:nth-child(2)").text();
		var apellidos = $(this).find("td:nth-child(3)").text();
		$('#empleadoId').val(id);
		$('#empleadoNombre').val(nombre + " " + apellidos);
		$('#empleadoModal').modal('hide');
		table.search(nombre + " " + apellidos).draw();
	});

	$('#tblProducto').DataTable({
		language: returnLenguaje(), info: false, bPaginate: false
	});
	$("#tblProducto tbody tr").click(function() {
		var id = $(this).find("td:first-child").text();
		var nombre = $(this).find("td:nth-child(3)").text();
		$('#productoId').val(id);
		$('#productoNombre').val(nombre);
		$('#productoModal').modal('hide');
		table.search(nombre).draw();
	});

	$('#tblCliente').DataTable({
		language: returnLenguaje(), info: false, bPaginate: false
	});
	$("#tblCliente tbody tr").click(function() {
		var id = $(this).find("td:first-child").text();
		var nombre = $(this).find("td:nth-child(2)").text();
		var apellidos = $(this).find("td:nth-child(3)").text();
		$('#clienteId').val(id);
		$('#clienteNombre').val(nombre + " " + apellidos);
		$('#clienteModal').modal('hide');
		table.search(nombre + " " + apellidos).draw();
	});

	$('#tblList').DataTable({
		language: returnLenguaje(), info: false
	});
	
	$('#tblPedidos').DataTable({
		language: returnLenguaje(), info: false, order: [[0, 'desc']],
	});
	$('input.column_filter').on('keyup click', function () {
        filterColumn($(this).parents('tr').attr('data-column'));
    });

	$("#sedeNombre").on('paste', function(e) {
		e.preventDefault();
	})
	$("#clienteNombre").on('paste', function(e) {
		e.preventDefault();
	})
	$("#empleadoNombre").on('paste', function(e) {
		e.preventDefault();
	})
	$("#productoNombre").on('paste', function(e) {
		e.preventDefault();
	})
});

function filterColumn(i) {
    $('#tblPedidos')
        .DataTable()
        .column(i)
        .search(
            $('#col' + i + '_filter').val(),
        )
        .draw();
}

function returnLenguaje() {
    response = JSON.stringify({
			"sProcessing": "Procesando...",
			"sLengthMenu": "Mostrar _MENU_ registros",
			"sZeroRecords": "No se encontraron resultados",
			"sEmptyTable": "No se han encontrado datos",
			"sInfo": "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
			"sInfoEmpty": "Mostrando registros del 0 al 0 de un total de 0 registros",
			"sInfoFiltered": "(filtrado de un total de _MAX_ registros)",
			"sSearch": "Buscar:",
			"sInfoThousands": ",",
			"sLoadingRecords": "Cargando...",
			"oPaginate": {
				"sFirst": "Primero",
				"sLast": "Último",
				"sNext": "Siguiente",
				"sPrevious": "Anterior"
			},
			"oAria": {
				"sSortAscending": ": Activar para ordenar la columna de manera ascendente",
				"sSortDescending": ": Activar para ordenar la columna de manera descendente"
			},
			"buttons": {
				"copy": "Copiar",
				"colvis": "Visibilidad"
			}
		});
	return JSON.parse(response);
}