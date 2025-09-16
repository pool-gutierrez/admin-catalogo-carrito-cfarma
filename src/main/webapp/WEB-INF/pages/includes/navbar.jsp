<%@taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>

<nav class="navbar navbar-expand-lg navbar-dark color-back border-bottom">
	<div class="container-fluid">
		<button class="btn btn-outline-light" id="sidebarToggle"><i class="fas fa-bars"></i></button>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav ms-auto mt-2 mt-lg-0">
				<li class="nav-item"><a class="nav-link color-text" href="/cfarmaadmin/pedido/">Pedidos</a></li>
				<sec:authentication property="principal.username" var="username"/>
				<li class="nav-item dropdown">
					<a class="nav-link color-text dropdown-toggle" id="navbarDropdown" href="#" role="button" data-bs-toggle="dropdown" 
						aria-haspopup="true" aria-expanded="false"><i class="fa-solid fa-circle-user fs-5 me-2"></i>${username}</a>
                    <div class="dropdown-menu dropdown-menu-end shadow">
                        <a class="dropdown-item" href="/cfarmaadmin/cuenta"><i class="fas fa-address-book me-2"></i>Mi cuenta</a>
				        <a class="dropdown-item" href="/cfarmaadmin/logout"><i class="fas fa-sign-out-alt me-2"></i>Cerrar sesión</a>
                    </div>
                </li>
			</ul>
		</div>
	</div>
</nav>