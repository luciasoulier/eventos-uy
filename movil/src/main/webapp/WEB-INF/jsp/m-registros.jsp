<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtRegistro"%>
<%@page import="servidorcentral.DtEdicion"%>
<%@page import="servidorcentral.DtAsistente"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Mis registros</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
	<style>
		.card-body-eventos {
			height: auto;
			padding: 0.75rem;
		}
		.card-img-top {
	    	height: 200px;
	    	width: 100%;
	    	object-fit: cover;
	    }
	</style>
</head>
<body>
<div class="page-wrapper">
<div class="content">
	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>
	<div class="container-fluid mt-4 mb-3">
		<div class="container">
		<%
			DtAsistente usuario = (DtAsistente) session.getAttribute("usuario_logueado");	
			List<DtRegistro> registros = usuario.getRegistros();
		%>
			<h1>Registros</h1>
		<%
			if (registros == null || registros.isEmpty()) {	
		%>
			<p class="mt-3 text-center">Aún no tienes registros.</p>
			<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
			<%
				} else {
			%>
				<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
					<%
						for (DtRegistro r : registros) {
							DtEdicion e = r.getEdicion();	
					%>
					<div class="col">
						<div class="card h-100 d-flex flex-column justify-content-between">
							<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img-top border-bottom border-0 border-secondary" alt="<%= e.getNombre() %>">
							<div class="card-body-eventos mb-0 pb-1">
								<h5 class="card-title"><%= e.getNombre() %></h5>
							</div>
							<div class="col-auto ms-2 mb-2"><a href="${pageContext.request.contextPath}/movil?action=consultaRegistro&edicion=<%=e.getNombre() %>" class="btn btn-success btn-sm">Ver registro</a></div>
						</div>
					</div>
			<%
	        		}
			  	}
			%>
				</div>
			</div>
		</div>
	</div>
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</div>
</div>
</body>
</html>