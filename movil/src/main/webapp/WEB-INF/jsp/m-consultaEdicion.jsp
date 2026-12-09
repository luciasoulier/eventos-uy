<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtDetalleUsuario"%>
<%@page import="servidorcentral.DtDetalleEdicion"%>
<%@page import="servidorcentral.DtTipoRegistro"%>
<%@page import="servidorcentral.DtRegistro"%>
<%@page import="servidorcentral.DtPatrocinio"%>
<%@page import="java.time.LocalDate" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@page import="java.util.List" %>
<!DOCTYPE html>
<html>
<style>
	html, body { height: 100%; }
	.page-wrapper { min-height: 100vh; display: flex; flex-direction: column; }
	.content { flex: 1 0 auto; }
	.site-footer { margin-top: auto; flex-shrink: 0; width: 100%; }
	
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
	.btn-row {
	  display: flex;
	  flex-wrap: wrap;
	  gap: 30px;
	  justify-content: flex-start;
	}
</style>
<head>
<meta charset="UTF-8">
<title>Consulta Edición</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<div class="page-wrapper">
		<jsp:include page="/WEB-INF/template/header.jsp"></jsp:include>
		<div class="content">
		<%
			DtDetalleEdicion edicion = (DtDetalleEdicion) request.getAttribute("edicion");
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		%>
			<div class="container-fluid p-0 mb-3">
				<div class="img-banner" style="background-image: url('<%= request.getContextPath() %>/Imagenes?id=<%= edicion.getImagen() %>');"></div>
				<div class="m-3">
			  		<h2 class="pb-3"><%=edicion.getNombre() %></h2>
			  		<p><strong>Fecha inicio:</strong> <%=LocalDate.parse(edicion.getFechaIni()).format(formatter) %></p>
					<p><strong>Fecha fin:</strong> <%=LocalDate.parse(edicion.getFechaFin()).format(formatter) %></p>
					<p><strong>Fecha de alta:</strong> <%=LocalDate.parse(edicion.getFechaAlta()).format(formatter) %></p>
					<p><strong>Ciudad:</strong> <%=edicion.getCiudad() %></p>
					<p><strong>País:</strong> <%=edicion.getPais() %></p>
					<p><strong>Organizador:</strong> <%=edicion.getOrganizador().getNombre() %></p>
					
					<%
						if (!edicion.getVideo().equals("")) {
					%>
					<div class="ratio ratio-16x9">
						<iframe class="w-100" src="https://www.youtube.com/embed/<%=edicion.getVideo() %>?autoplay=1&mute=1" title="Video de YouTube" 
							allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen></iframe>
					</div>
					<%
						}
					%>	
					<div class="panel-datos mt-3">
						<h2 class="mb-3">Tipos de Registro</h2>
						<%
							List<DtTipoRegistro> tiposReg = edicion.getTiposRegistro();
							if (tiposReg.isEmpty()) {
								%>
									<p>No hay tipos de registro disponibles.</p>
								<%
							} else {
								for (DtTipoRegistro dtr : tiposReg) {
									%>
									<p><strong><%=dtr.getNombre() %>:</strong> $<%=(int) dtr.getCosto() %> (<%=dtr.getCupos() %> cupos)</p>
									<%
								}
							}
							DtRegistro registro = (DtRegistro) request.getAttribute("registro");
							if (registro != null) {
						%>
							<div class="mt-2 row">
								<a href="<%= request.getContextPath() %>/movil?action=consultaRegistro&edicion=<%=edicion.getNombre() %>" class="text-end">Ver mi registro</a>
							</div>
						<%
							}
						%>
					</div>
				      <h3>Patrocinios</h3>
				      <div class="btn-row text-center">
				      	<%
				      		List<DtPatrocinio> patrocinios = edicion.getPatrocinios();
				      		if (patrocinios.isEmpty()) {
				      	%>
			    				<div>No hay patrocinios para esta edición.</div>			
				    	<%			
				    		}
				      		for (DtPatrocinio p : patrocinios) {
				      	%>
				      		<div class="col-2">
				      			<img src="<%= request.getContextPath() %>/Imagenes?id=<%= p.getInstitucion().getImg() %>" width="100">
							    <%=p.getInstitucion().getNombre() %>
				      		</div>
				      	<%
				      		}
						%>
					  </div>	      	      	
				</div>
			</div>
		</div>
		<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	</div>
	
</body>
</html>