<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servlet.EstadoSesion"%>
<%@page import="servidorcentral.DtDetalleUsuario"%>
<%@page import="servidorcentral.DtEvento"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Home</title>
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
	<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>
	<div class="container mt-4 mb-3">
		<h1>Eventos</h1>
		<%
			java.util.List<DtEvento> ListadoEventos = (java.util.List<DtEvento>) request.getAttribute("eventos");
			if(ListadoEventos == null || ListadoEventos.isEmpty() ){	
		%>
			<p class="mt-3 text-center">No hay eventos disponibles.</p>
			<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
			<%
				} else {
			%>
				<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
					<%
						for(DtEvento e : ListadoEventos) {  	
					%>
					<div class="col">
						<div class="card h-100 d-flex flex-column justify-content-between">
							<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img-top border-bottom border-0 border-secondary" alt="<%= e.getNombre() %>">
							<div class="card-body-eventos">
								<h5 class="card-title"><%= e.getNombre() %></h5>
							</div>
							<div class="mt-auto mb-3 ms-2">
								<a href="${pageContext.request.contextPath}/movil?action=ediciones&evento=<%=e.getNombre() %>" class="btn btn-success btn-sm">Ediciones</a>
							</div>
						</div>
					</div>
			<%
	        		}
			  	}
			%>
			</div>
		</div>
	</div>
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</div>
</body>
</html>