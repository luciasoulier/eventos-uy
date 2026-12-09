<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtDetallePatrocinio" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="<%= request.getContextPath() %>/media/css/consultaEdicion.css" />
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Consulta Patrocinio</title>
<style>
	body {
      background-color: #0e3d69;
      display: flex;
      flex-direction: column;
    }
    html, body {
      height: 100%;
      overflow-x: hidden;
    }

    main {
      flex: 1;
      background-color: white;
    }
</style>
</head>
<body>
	<jsp:include page="/WEB-INF/template/header.jsp"/>
	<main>
		<div class="container-fluid ms-1 me-0 mt-4">
			<div class="row mt-2">
				<jsp:include page="/WEB-INF/template/costado.jsp"/>
				<div class="col-9">
					<div>
						<div>
							<div class="contenedor-edicion">
							<div class="panel-datos">
								<% DtDetallePatrocinio dtp = (DtDetallePatrocinio) request.getAttribute("patrocinio"); %>
								<img src="<%= request.getContextPath() %>/Imagenes?id=<%= dtp.getInstitucion().getImg() %>" alt="Foto de Institucion" style="max-width: 400px"/>
								<div class="datos">	
									<h2><%= dtp.getInstitucion().getNombre() %></h2>
									<a href="<%=dtp.getInstitucion().getWeb()%>">(<%=dtp.getInstitucion().getWeb() %>)</a>
								    <p><strong>Monto:</strong> $<%=(int) dtp.getMonto() %></p>
								    <p><strong>Cantidad:</strong> <%= dtp.getCantidad() %></p>
								    <p><strong>Tipo de Registro:</strong> <%= dtp.getNombreTipoRegistro() %></p>
								    <%
		  								String fechaString = dtp.getFecha();
								    	java.time.LocalDate fecha = java.time.LocalDate.parse(fechaString);
		  								DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		  								String fechaFormateada = fecha.format(formatter);
									%>
								   	<p><strong>Fecha de alta:</strong> <%= fechaFormateada %></p>
								</div>
							  </div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</main>
</body>
</html>