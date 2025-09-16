$('#chkUpdatePassword').on('change', function() {
	if ($(this).is(':checked')) {
		$('#formUpdatePassword').show();
		$('#newPassword').prop('required', true);
		$('#newPasswordConfirm').prop('required', true);
	} else {
		$('#formUpdatePassword').hide();
		$('#newPassword').prop('required', false);
		$('#newPasswordConfirm').prop('required', false);
	}
});

$(document).on('change', 'input[type="file"]', function() {
	var fileName = this.files[0].name;
	var fileSize = this.files[0].size;
	if (fileSize > 2000000) {
		toastr.warning('La imagen no debe superar los 2MB.', 'Imagen muy grande');
		this.value = '';
		this.files[0].name = '';
	} else {
		var ext = fileName.split('.').pop();
		ext = ext.toLowerCase();
		switch (ext) {
			case 'jpg':
			case 'jpeg':
			case 'png': break;
			default:
				toastr.warning('El archivo no tiene la extensión adecuada.', 'Archivo incorrecto');
				this.value = '';
				this.files[0].name = '';
		}
	}
});

$( document ).ready(function() {
    $('[data-toggle="tooltip"]').tooltip();
    
    $('.select-sub').select2({
    	placeholder: "Seleccione una subcategoría", 
    	allowClear: true, 
    	theme: "bootstrap-5"
    });
    $('.select-mar').select2({
    	placeholder: "Seleccione una marca", 
    	allowClear: true, 
    	theme: "bootstrap-5"
    });
    $('.select-sin').select2({
    	placeholder: "Seleccione un síntoma que el producto cubre", 
    	allowClear: true, 
    	theme: "bootstrap-5"
    });
    $('.select-pro').select2({
		placeholder: "Seleccione uno o varios productos", 
		allowClear: true, 
		theme: "bootstrap-5", closeOnSelect: false
	});
	$('.select-cat').select2({
		placeholder: "Seleccione un categoría", 
		allowClear: true, 
		theme: "bootstrap-5", closeOnSelect: false
	});
	$('.select-dis').select2({
		placeholder: "Seleccione un distrito", 
		allowClear: true, 
		theme: "bootstrap-5", closeOnSelect: false
	});
	$('.select-car').select2({
		placeholder: "Seleccione un cargo", 
		allowClear: true, 
		theme: "bootstrap-5", closeOnSelect: false
	});
	$('.select-sed').select2({
		placeholder: "Seleccione una sede", 
		allowClear: true, 
		theme: "bootstrap-5", closeOnSelect: false
	});
});

