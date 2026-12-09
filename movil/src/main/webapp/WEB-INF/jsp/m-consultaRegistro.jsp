<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtRegistro"%>
<%@page import="servidorcentral.DtEdicion"%>
<%@page import="servidorcentral.DtAsistente"%>
<%@page import="servidorcentral.DtDetalleEdicion"%>
<%@page import="servidorcentral.DtTipoRegistro"%>
<%@page import="servidorcentral.DtRegistro"%>
<%@page import="servidorcentral.DtPatrocinio"%>
<%@page import="java.time.LocalDate" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@page import="java.util.List" %>
<!DOCTYPE html>
<html>
	<head>
	<meta charset="UTF-8">
	<title>Mi Registro</title>
	<style>
	.img-banner {
	  width: 100%;
	  height: 200px;
	  background-size: cover;
	  background-position: center;
	}
	  p {
	    margin-bottom: 0;
	    line-height: 1.0;
	  }
	  strong {
	    margin-bottom: 0;
	  }
	  .panel-datos {
	  	display: row;
	  	align-items: flex-start;
	  	background-color: #f8f8f8;
	  	border: 1px solid #ddd;
	  	border-radius: 8px;
	  	padding: 20px;
	  	margin-bottom: 20px;
	}
	</style>
</head>
<body>
<div class="page-wrapper">
<div class="content">
	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>
	<%
		DtAsistente usu = (DtAsistente) session.getAttribute("usuario_logueado");
		DtRegistro reg = (DtRegistro) request.getAttribute("registro");
		DtDetalleEdicion edicion = (DtDetalleEdicion) request.getAttribute("edicion");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	%>
	<div class="container-fluid p-0">
		<div class="img-banner" style="background-image: url('<%= request.getContextPath() %>/Imagenes?id=<%= edicion.getImagen() %>');"></div>
		<div class="m-3">
	  		<div class="panel-datos">
				<h2 class="mb-3"> <%=edicion.getNombre() %></h2>
				<p><strong>Tipo de registro:</strong> <%=reg.getTipo() %> </p>
				<p><strong>Fecha:</strong> <%=LocalDate.parse(reg.getFecha()).format(formatter) %></p>
				<p><strong>Precio abonado:</strong> $<%=(float)reg.getCosto() %> </p>
				
				<form action="<%= request.getContextPath() %>/movil?action=confirm" method="POST" style="margin-top:10px;">
				    <input type="hidden" name="edicion" value="<%= edicion.getNombre() %>">
				    <input type="hidden" name="nickname" value="<%= usu.getNickname() %>">
					<% if (LocalDate.parse(edicion.getFechaIni()).isBefore(LocalDate.now())) { %>
					<button type="submit" class="btn btn-primary btn-sm">Confirmar Asistencia</button>
				    <% } else if (reg.isAsistio()) { %>
				        <button class="btn btn-primary btn-sm" disabled>Confirmar Asistencia</button>
				        <h6 class="mt-2">*Ya confirmó su asistencia.</h6>
				    <% } else { %>
				        <button class="btn btn-primary btn-sm" disabled>Confirmar Asistencia</button>
						<h6 class="mt-2">*Aun no es posible confirmar su asistencia.</h6>
				    <% } %>
				</form>
			</div>
		</div>
		<div class="modal fade" id="comoProceder" tabindex="-1" aria-labelledby="comoProcederLabel" aria-hidden="true">
			<div class="modal-dialog modal-dialog-centered modal-lg">
				<div class="modal-content">
					<div class="modal-header">
				    	<h1 class="modal-title fs-5" id="exampleModalLabel">¡Asistencia confirmada con éxito!</h1>
				        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
				    </div>
				    <div class="modal-footer">
				    	<a href="${pageContext.request.contextPath}/movil?action=consultaRegistro&edicion=<%=edicion.getNombre() %>" type="button" class="btn btn-secondary">Ok</a>
				    </div>
				</div>
			</div>
		</div>
	</div>	
	</div>	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</div>
	<%
	Boolean exito = (Boolean) request.getAttribute("confirmado");
    if (exito != null && exito) {
	%>
	    <script>
	        document.addEventListener("DOMContentLoaded", function() {
	            var modal = new bootstrap.Modal(document.getElementById("comoProceder"));
	            modal.show();
	        });
		</script>
	<%
	}
	%>
</body>
</html>