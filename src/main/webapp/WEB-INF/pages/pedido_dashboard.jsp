<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Dashboard</title>
	<script src="https://cdn.jsdelivr.net/npm/chart.js@3.8.0/dist/chart.min.js"></script>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
						<%@include file="dashboard_views/ventas_numeros.jsp"%>
						<%@include file="dashboard_views/ventas_empleado.jsp"%>
						<%@include file="dashboard_views/ventas_cliente.jsp"%>
						<%@include file="dashboard_views/ventas_producto.jsp"%>
						<%@include file="dashboard_views/ventas_region.jsp"%>
						<%@include file="dashboard_views/ventas_historico.jsp"%>
						<%@include file="dashboard_views/ventas_categoria.jsp"%>
						<%@include file="dashboard_views/ventas_tipo_entrega.jsp"%>
					</div>
			    </div>
			</section>
	    </div>
	</div>
	
	<%@include file="includes/footer.jsp" %>
</body>
</html>