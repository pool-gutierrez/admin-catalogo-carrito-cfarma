<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
	<%@include file="includes/head.jsp"%>
	<title>Login Boticas C Farma</title>
</head>
<body>
	<section class="vh-100 bg-secondary bg-opacity-10">
		<div class="container py-5 h-100">
			<div class="row d-flex justify-content-center align-items-center h-100">
				<div class="col-12 col-md-8 col-lg-6 col-xl-5">
					<div class="card shadow-lg rounded">
						<div class="card-body p-5">
							<c:if test="${param.error != null}">
								<div class="alert alert-danger d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i
										class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Acceso denegado!</strong> Su nombre de usuario o contraseña no
										es correcta.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>

							<c:if test="${param.logout != null && param.redirect==null}">
								<div class="alert alert-success d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i
										class="fa-solid fa-circle-check"></i></span>
									<div class="alert-dismissible fade show">
										Sesión cerrada correctamente
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>

							<c:if test="${param.denied!= null}">
								<div class="alert alert-danger d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i
										class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Acceso denegado!</strong> No cuenta con permisos para
										acceder.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>
							
							<c:if test="${param.redirect!= null}">
								<div class="alert alert-success d-flex align-items-center mb-4"
									role="alert">
									<span class="bi flex-shrink-0 me-3"><i class="fa-solid fa-triangle-exclamation"></i></span>
									<div class="alert-dismissible fade show">
										<strong>¡Credenciales actualizadas!</strong> Inicie sesión con sus nuevos datos para validar sus credenciales.
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</div>
							</c:if>
							
							<div class="text-center mb-4">
								<h3>Iniciar Sesión</h3>
							</div>
							<div class="text-center mb-4">
								<img src="<c:url value='/img/logo.png'/>" alt="BOTICAS C FARMA" height="200"/>
							</div>
							
							<form action="/cfarmaadmin/login" method="post" class="needs-validation" novalidate 
								autocomplete="off">
								<input type="hidden" name="${_csrf.parameterName}"
									value="${_csrf.token}" />

								<div class="input-group input-group-lg mb-3">
									<input type="text" name="usuario" class="form-control"
										placeholder="Nombre de usuario" required="required" /> <span
										class="input-group-text text-secondary"><i
										class="fa-solid fa-user"></i></span>
									<div class="valid-feedback">¡Correcto!</div>
									<div class="invalid-feedback">Por favor, ingrese su
										nombre de usuario.</div>
								</div>

								<div class="input-group input-group-lg mb-3">
									<input type="password" name="contrasena" class="form-control"
										placeholder="Contraseña" required="required" /> <span
										class="input-group-text text-secondary"><i
										class="fa-solid fa-lock"></i></span>
									<div class="valid-feedback">¡Correcto!</div>
									<div class="invalid-feedback">Por favor, ingrese su
										contraseña.</div>
								</div>

								<div class="checkbox mb-4 text-center">
									<label> <input type="checkbox" name="chkRemenber" />
										Recuérdame
									</label>
								</div>

								<div class="d-grid gap-2 mb-4">
									<button type="submit" class="btn btn-primary btn-lg">
										<i class="fas fa-sign-in-alt"></i> Iniciar sesión
									</button>
								</div>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>
	
	<%@include file="includes/footer-ref.jsp"%>
</body>
</html>