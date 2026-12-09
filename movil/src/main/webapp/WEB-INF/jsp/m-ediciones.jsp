<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtDetalleUsuario"%>
<%@page import="servidorcentral.DtEdicion"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Ediciones</title>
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
			String evento = (String) request.getAttribute("evento");
		%>
			<h1>Ediciones de <%=evento %></h1>
		<%
			java.util.List<DtEdicion> ediciones = (java.util.List<DtEdicion>) request.getAttribute("ediciones");
			if(ediciones == null || ediciones.isEmpty() ){	
		%>
			<p class="mt-3 text-center">No hay ediciones disponibles.</p>
			<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
			<%
				} else {
			%>
				<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
					<%
						for(DtEdicion e : ediciones) {  	
					%>
					<div class="col">
						<div class="card h-100 d-flex flex-column justify-content-between">
							<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img-top border-bottom border-0 border-secondary" alt="<%= e.getNombre() %>">
							<div class="card-body-eventos mb-0 pb-1">
								<h5 class="card-title"><%= e.getNombre() %></h5>
							</div>
							<div class="col-auto ms-2 mb-2"><a href="${pageContext.request.contextPath}/movil?action=consultaEdicion&name=<%=e.getNombre() %>" class="btn btn-success btn-sm">Ver detalles</a></div>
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