<%@ page language="java" contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="servlet.EstadoSesion"%>
<%@page import="servidorcentral.DtDetalleUsuario"%>


<div class="container-fluid text-white" style="background-color: #0e3d69;">
	<div class="row align-items-center">	
		<div class="col-3">
			<h1><a href="${pageContext.request.contextPath}/home" class=" text-reset text-decoration-none">eventos.uy</a></h1>
		</div>
		<div class="col-6">
			<%
				String texto = (String) request.getAttribute("texto");
			%>
			<form method="POST" action="home?action=search" class="d-flex mt-3 mb-3" role="search">
		        <input class="form-control me-2" type="search" name="text" placeholder="Buscar . . ." aria-label="buscar" value="<%= texto != null ? texto : "" %>" />
		        <button class="btn btn-outline-light" type="submit">Buscar</button>
		     </form>
		</div>
		<%
			DtDetalleUsuario usr = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
			if (usr != null) {
				EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
				if (estado.equals(EstadoSesion.organizador) || estado.equals(EstadoSesion.asistente)) {
		%>
		<div class="col-3 d-flex justify-content-end">
			<div class="dropdown">
				<button class="btn btn-outline-light dropdown-toggle d-flex align-items-center" type="button" data-bs-toggle="dropdown" aria-expanded="false">
			  		<img src="<%= request.getContextPath()%>/Imagenes?id=<%= usr.getImagen() %>" alt="foto de perfil" class="rounded-circle me-2" width="30" height="30">
					<%= usr.getNickname()%>
				</button>
				<ul class="dropdown-menu">
					<li><a class="dropdown-item" href="${pageContext.request.contextPath}/usuario?action=consultaUsuario&user=<%= usr.getNickname()%>">Ver perfil</a></li>
					<li><hr class="dropdown-divider"></li>
					<li><a class="dropdown-item" href="#" id="cerrarSesionLink">Cerrar sesión</a></li>
				</ul>
			</div>
		</div>
		<%
			} 
		} 
		else {
		%>
		<div class="col-3 text-end">
			<a class="btn btn-outline-light" id="iniciar-sesion" href="${pageContext.request.contextPath}/home?action=login">Iniciar sesión</a>
			<a class="btn btn-light btn-registrarse" id="registrarse" href="${pageContext.request.contextPath}/home?action=register">Registrarse</a>
		</div>
		<%
		}
		%>
	</div>
</div>

<div class="modal fade" id="cerrarSesion" tabindex="-1" aria-labelledby="cerrarSesionLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<h1 class="modal-title fs-5" id="exampleModalLabel">Cerrar Sesión</h1>
				<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
			</div>
			<div class="modal-body">¿Estás seguro que quieres cerrar sesión?</div>
			<div class="modal-footer">
				<a href="${pageContext.request.contextPath}/home?action=logout" class="btn btn-primary">Sí</a>
				<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
			</div>
		</div>
	</div>
</div>

<script>
document.addEventListener("DOMContentLoaded", function() {
  document.getElementById("cerrarSesionLink").addEventListener("click", function(e) {
    e.preventDefault();
    var modal = new bootstrap.Modal(document.getElementById("cerrarSesion"));
    modal.show();
  });
});
</script>
