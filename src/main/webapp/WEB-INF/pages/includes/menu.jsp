<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<div class="border-end bg-white" id="sidebar-wrapper">
    <div class="sidebar-heading border-bottom bg-light">
    	<img src="<c:url value='/img/logo.png'/>" alt="BOTICAS C FARMA" height="80" /> C FARMA
    </div>
    <div class="list-group list-group-flush">
    	<sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('WAREHOUSE')">
    		<a class="list-group-item list-group-item-action p-3 efect" 
	    		data-bs-toggle="collapse" href="#collapseCat" 
	    		role="button" aria-expanded="false" aria-controls="collapseExample">
	    			<i class="fas fa-box-open me-2"></i> Categorías <span class="float-end"><i class="fas fa-angle-down"></i></span></a>
	        <div class="collapse" id="collapseCat">
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/categoria/">Categorías</a>
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/subcategoria/">Subcategorías</a>
	        </div>
	        <a class="list-group-item list-group-item-action p-3 efect" 
	    		data-bs-toggle="collapse" href="#collapseProd" 
	    		role="button" aria-expanded="false" aria-controls="collapseExample">
	    			<i class="fas fa-boxes me-2"></i> Productos y stock <span class="float-end"><i class="fas fa-angle-down"></i></span></a>
	        <div class="collapse" id="collapseProd">
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/marca/">Marcas</a>
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/sintoma/">Síntomas</a>
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/producto/">Productos</a>
	        </div>
		</sec:authorize>
    	<sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_USER') or hasRole('ADMIN_CONFIG')">
    		<a class="list-group-item list-group-item-action p-3 efect" 
	    		data-bs-toggle="collapse" href="#collapseSed" 
	    		role="button" aria-expanded="false" aria-controls="collapseExample">
	    			<i class="fas fa-users-cog me-2"></i> Sedes y usuarios <span class="float-end"><i class="fas fa-angle-down"></i></span></a>
	        <div class="collapse" id="collapseSed">
	        	<sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')">
	        		<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/sede/">Sedes</a>
	        	</sec:authorize>
	        	<sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_USER')">
	        		<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/cargo/">Cargos</a>
	        	<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/empleado/">Empleados</a>
	        	</sec:authorize>
	        </div>
		</sec:authorize>
        <sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('ADMIN_CONFIG')">
    		<a class="list-group-item list-group-item-action p-3 efect" 
	    		data-bs-toggle="collapse" href="#collapseOpc" 
	    		role="button" aria-expanded="false" aria-controls="collapseExample">
	    			<i class="fas fa-paste me-2"></i> Opciones de pedido <span class="float-end"><i class="fas fa-angle-down"></i></span></a>
	        <div class="collapse shadow-lg" id="collapseOpc">
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/tipo-comprobante/">Tipos de comprobante</a>
	        	<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/tipo-entrega/">Tipos de entrega</a>
	        	<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/tipo-pago/">Tipos de pago</a>
	        </div>
		</sec:authorize>
        <sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('ORDER')">
       		<a class="list-group-item list-group-item-action p-3 efect" href="/cfarmaadmin/pedido/">
        		<i class="fas fa-cash-register me-2"></i> Pedidos</a>
       	</sec:authorize>
        <sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('REPORT')">
       		<a class="list-group-item list-group-item-action p-3 efect" 
	    		data-bs-toggle="collapse" href="#collapseRepo" 
	    		role="button" aria-expanded="false" aria-controls="collapseExample">
	    			<i class="fas fa-file-invoice me-2"></i> Reportes <span class="float-end"><i class="fas fa-angle-down"></i></span></a>
	        <div class="collapse" id="collapseRepo">
	            <a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/reporte/general">Ventas general</a>
	        	<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/reporte/sede">Ventas por sede</a>
	        	<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/reporte/producto">Ventas por producto</a>
	       		<a class="list-group-item list-group-item-action list-group-item-light p-3" href="/cfarmaadmin/reporte/cliente">ventas por cliente</a>
	        </div>
       	</sec:authorize>
        <sec:authorize access="hasRole('ADMIN_SYSTEM') or hasRole('REPORT')">
       		<a class="list-group-item list-group-item-action p-3 efect" href="/cfarmaadmin/dashboard">
        		<i class="fas fa-chart-line me-2"></i> Dashboard de ventas</a>
       	</sec:authorize>
    </div>
</div>