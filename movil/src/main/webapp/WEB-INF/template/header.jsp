<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="servlet.EstadoSesion"%>
<%@page import="servidorcentral.DtDetalleUsuario"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<style>
  html { scrollbar-gutter: stable both-edges; }
  body { overflow-y: scroll; }

  .topbar {
    background-color: #0e3d69;
  }
  .sticky-top.topbar { z-index: 1030; }

  .btn-sesion {
    border-color: #0e3d69;
    color: #0e3d69;
    background-color: transparent;
  }
  .btn-sesion:hover,
  .btn-sesion:focus {
    border-color: #0e3d69;
    color: #0e3d69;
    background-color: transparent;
  }
  .btn-sesion.dropdown-toggle::after {
    border-top-color: #0e3d69 !important;
  }
  .btn-sesion.dropdown-toggle:hover::after,
  .btn-sesion.dropdown-toggle:focus::after {
    border-top-color: #ffffff !important;
  }
  html, body {
    height: 100%;
    margin: 0;
	}
	
	.page-wrapper {
	    min-height: 100%;
	    display: flex;
	    flex-direction: column;
	}
	
	.content {
	    flex: 1;
	}
</style>
</head>
<body>

<div class="container-fluid text-white topbar sticky-top">
  <div class="row align-items-center py-2">
    <div class="col-3">
      <h1 class="m-0">
        <a href="${pageContext.request.contextPath}/movil?action=home">
          <img src="<%= request.getContextPath()%>/Imagenes?id=home.png" alt="Inicio" class="rounded-circle me-2" width="30" height="30">
        </a>
      </h1>
    </div>

    <div class="col-6 text-center">
      <div class="fw-semibold">eventos.uy</div>
    </div>

    <%
      DtDetalleUsuario usr = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
      if (usr != null) {
    %>
    <div class="col-3 d-flex justify-content-end">
      <div class="dropdown">
        <button
          class="btn btn-sesion dropdown-toggle d-flex align-items-center me-0 pe-0"
          type="button"
          data-bs-toggle="dropdown"
          data-bs-display="static"
          aria-expanded="false">
          <img src="<%= request.getContextPath()%>/Imagenes?id=<%= usr.getImagen().toString() %>"
               alt="foto de perfil" class="rounded-circle me-2" width="30" height="30">
        </button>
        <ul class="dropdown-menu dropdown-menu-end">
          <li><a class="dropdown-item" href="${pageContext.request.contextPath}/movil?action=registros">Mis registros</a></li>
          <li><hr class="dropdown-divider"></li>
          <li><a class="dropdown-item" href="#" id="cerrarSesionLink">Cerrar sesión</a></li>
        </ul>
      </div>
    </div>
    <% } %>
  </div>
</div>

<div class="modal fade" id="cerrarSesion" tabindex="-1" aria-labelledby="cerrarSesionLabel" aria-hidden="true" data-bs-backdrop="static">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h1 class="modal-title fs-5" id="cerrarSesionLabel">Cerrar sesión</h1>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
      </div>
      <div class="modal-body">¿Estás seguro que quieres cerrar sesión?</div>
      <div class="modal-footer">
        <a href="${pageContext.request.contextPath}/movil?action=logout" class="btn btn-primary">Sí</a>
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
      </div>
    </div>
  </div>
</div>

<script>
document.addEventListener("DOMContentLoaded", function () {
  var link = document.getElementById("cerrarSesionLink");
  if (link) {
    link.addEventListener("click", function (e) {
      e.preventDefault();
      var modal = new bootstrap.Modal(document.getElementById("cerrarSesion"));
      modal.show();
    });
  }
});
</script>

</body>
</html>
