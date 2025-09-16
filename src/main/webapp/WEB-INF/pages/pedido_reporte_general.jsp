<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp" %>
	<title>Reporte de ventas en general</title>
</head>
<body>
	<div class="d-flex" id="wrapper">
	    <%@include file="includes/menu.jsp" %>
	    
	    <div id="page-content-wrapper" class="bg-secondary bg-opacity-10">
	        <%@include file="includes/navbar.jsp" %>
	        
	        <section class="p-4">
				<div class="container-fluid">
					<div class="bg-white row p-4 rounded">
				    	<div class="col-12">
				      		<h3 class="d-flex justify-content-between align-items-center mb-3">
		                        Reporte de ventas en general
		                    </h3>
				    	</div>
				    	<form:form name="" method="post">
				    		<div class="col-12 mb-3 border">
								<h4 class="m-3">Fecha</h4>
								<hr/>
								<div class="row mb-3 px-3">
									<div class="col-md-6">
										<label class="form-label">Fecha inicial</label> <input type="date" name="fInicio"
											value="${fInicio}" class="form-control" required="required" />
									</div>
									<div class="col-md-6">
										<label class="form-label">Fecha final</label> <input type="date" name="fFin"
											value="${fFin}" class="form-control" required="required" />
									</div>
								</div>
								<div class="mb-3 px-3">
									<button class="btn btn-info btn-block">
										Filtrar <i class="fa fa-filter"></i>
									</button>
									<a href="/cfarmaadmin/reporte/general"
										class="btn btn-secondary btn-block">Limpiar <i class="fa-solid fa-broom"></i></a>
								</div>
				    		</div>
						</form:form>
						
						<hr class="mb-3"/>
					 	
					 	<div class="mb-3">
					 		<label class="form-label" for="search">Buscar por tipo de entrega</label>
							<select id='search' class="form-control"
								aria-label="Floating label select example">
								<option value="" hidden="true">Seleccione un tipo de entrega</option>
								<option value='Delivery regular' label="Delivery regular" />
								<option value='Delivery express' label="Delivery express" />
								<option value='Recojo en botica' label="Recojo en botica" />
							</select>
					 	</div>
					 	
						<%@include file="includes/reporte_cabecera_tabla.jsp"%>
						
						<%@include file="includes/reporte_detalle_tabla.jsp"%>
					</div>
			    </div>
			</section>
	    </div>
	</div>
	
	<%@include file="includes/footer.jsp" %>
</body>
</html>