<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servlet.EstadoSesion"%>
<%@ page import="servidorcentral.StringArray" %>

<HEAD>
	<link rel="stylesheet" type="text/css" href="media/css/consultaEvento.css">
</HEAD>

<div class="col-3">
	<div class="container-fluid">
		<%
		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");

		if (estado == EstadoSesion.organizador) {
		%>
		<div class="d-flex justify-content-between mb-3">
				<a href="${pageContext.request.contextPath}/evento?action=altaEvento" class="btn btn-nueva-edicion flex-fill me-1">+ Evento</a>
				<a href="${pageContext.request.contextPath}/institucion?action=altaInstitucion" class="btn btn-nueva-edicion flex-fill ms-1">+ Institución</a>
		</div>
		<%
		}
		%>
		<h4 style="color: #0e3d69;">Categorías</h4>
		<div class="list-group mb-5">
			<a href="${pageContext.request.contextPath}/home" class="list-group-item list-group-item-action" aria-current="true">Todas</a>
			<% StringArray categorias = (StringArray) request.getAttribute("categorias");
				if((categorias != null) && (categorias.getItem() != null)){
					for(String cat: categorias.getItem()){
			%>	
			
						<a href="<%= request.getContextPath() %>/home?categoria=<%= cat %>" class="list-group-item list-group-item-action"><%= cat %></a>
			<% 		
					}
				}
			%>			
		</div>
	</div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	<script>
	  const listGroupItems = document.querySelectorAll('.list-group-item');
	
	  listGroupItems.forEach(item => {
	    item.addEventListener('click', function (e) {	
	    	listGroupItems.forEach(el => el.classList.remove('active'));
			this.classList.add('active');
	    });
	  });
	</script>
	<script>
	  const params = new URLSearchParams(window.location.search);
	  const categoria = params.get("categoria");
	
	  if (categoria) {
	    const items = document.querySelectorAll(".list-group-item");
	
	    items.forEach(item => {
	      // Marca como activa la categoría de la URL.
	      if (item.textContent.trim() === categoria) {
	        items.forEach(el => el.classList.remove("active"));
	        item.classList.add("active");
	      }
	    });
	  }
	</script>