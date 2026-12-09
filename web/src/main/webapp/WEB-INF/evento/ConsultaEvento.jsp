<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<%@page import="servidorcentral.DtDetalleEvento" %>
<%@page import="servidorcentral.DtEdicion" %>
<%@page import="servidorcentral.DtDetalleUsuario" %>
<%@page import="servidorcentral.EstadoSolicitud" %>
<%@page import="java.util.List" %>
<%@page import="servlet.EstadoSesion" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <jsp:include page="/WEB-INF/template/head.jsp"/>
  <link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
    rel="stylesheet"
  >
 
  <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/media/css/consultaEvento.css">
  
  <title>Consulta de Evento</title>
  
  <style>
    .btn-registrarse {
      color: #0e3d69;
    }

    .list-group-item.active {
      background-color: #1f5a99;
      border-color: white;
      border-width: 1.5px;
      color: white;
    }

    .btn-nuevo-patrocinio {
      color: #343a40;
      border: 1px solid #343a40;
      background-color: #f8f9fa;
      transition: background-color 0.3s, transform 0.2s;
    }

    .btn-nuevo-patrocinio:hover {
      background-color: rgb(192, 192, 192);
      transform: scale(1.02);
    }

    body {
      background-color: #0e3d69;
      display: flex;
      flex-direction: column;
    }

    html, body {
      height: 100%;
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
			  <div class="contenedor-evento">
			    <div class="panel-datos">
			    <%
			    	DtDetalleEvento evento = (DtDetalleEvento) request.getAttribute("evento");
			    %>
			      <img src="<%= request.getContextPath() %>/Imagenes?id=<%= evento.getImagen()%>" style="max-width: 400px"/>
			      <div class="datos">
			        <h1><%=evento.getNombre() %></h1>
			        <p><strong>Sigla:</strong> <%=evento.getSigla() %></p>
			        <p><strong>Descripcion:</strong> <%=evento.getDescripcion() %></p>
			        <%
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			        %>
			        <p><strong>Fecha de alta:</strong> <%=LocalDate.parse(evento.getFechaAlta()).format(formatter) %></p>
			      </div>
			    </div>
				
				
				<div class="row">
				      <div class="col-5"><h3 class="m-0" style="color: #000">Ediciones de este evento</h3></div>
				      <%
				      		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
				      		DtDetalleUsuario usuarioLogueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
				      		if (estado.equals(EstadoSesion.organizador)) {
				      %>
						      <div class="col-7 text-end">
							  	  <a class="btn btn-nuevo-patrocinio me-4" href="${pageContext.request.contextPath}/evento?action=altaEdicion&nombreEvento=<%=evento.getNombre() %>">+ Edición</a>
							  </div>
					  <%
				      		}
					  %>
					</div>
				<div class="panel-lista">
				  <div class="d-flex justify-content-between align-items-center mb-3">
				  			  <%
				  			  	
							   		List<DtEdicion> ediciones = evento.getEdicionesAprobadas();
							  		if (ediciones.isEmpty()){
							  %>
							  		<div class="">No hay ediciones para este evento.</div>
							  <%		
							  		}
							  %>
							  <div class="grid-ediciones">
							  <%
							    	for (DtEdicion e : ediciones) {
							  %>
							      <div class="card">
							      	<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img">
							        <div class="card-body">
							          <h5 class="card-title"><%=e.getNombre() %></h5>
							          <a href="<%= request.getContextPath() %>/evento?action=consultaEdicion&name=<%=e.getNombre() %>" class="btn btn-success btn-sm mt-2">Ver detalles</a>
							  <% 
                                    	if (estado != null && estado.equals(EstadoSesion.organizador) && e.getOrganizador().equals(usuarioLogueado.getNombre())) {
                                    		if (LocalDate.parse(e.getFin()).isBefore(LocalDate.now())) {
							  %>
							          <button type="button" class="btn btn-outline-secondary btn-sm mt-2" data-bs-toggle="modal" data-bs-target="#modalArchivar<%=e.getNombre().replaceAll("\\s","")%>">Archivar</button>
							  <%
                                    		} else {
							  %>
							  		  <button type="button" class="btn btn-outline-secondary btn-sm mt-2"  data-bs-toggle="modal" data-bs-target="#modalArchivar<%=e.getNombre().replaceAll("\\s","")%>"  disabled>Archivar</button>
							  <%
                                    		}
							  %>
							  
							  <div class="modal fade" id="modalArchivar<%=e.getNombre().replaceAll("\\s","")%>" tabindex="-1" aria-labelledby="modalArchivarLabel<%=e.getNombre().replaceAll("\\s","")%>" aria-hidden="true">
    							<div class="modal-dialog modal-dialog-centered">
        							<div class="modal-content">
            							<div class="modal-header">
                							<h1 class="modal-title fs-5" id="modalArchivarLabel<%=e.getNombre().replaceAll("\\s","")%>">Confirmar</h1>
                							<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            							</div>
            							<div class="modal-body">
                							¿Estás seguro que quieres archivar el evento "<%=e.getNombre()%>"?
            							</div>
            							<div class="modal-footer">
                							<button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Cancelar</button>                																																																																																									
                							<form action="${pageContext.request.contextPath}/evento" method="post">
											    <input type="hidden" name="action" value="archivarEdicion">
											    <input type="hidden" name="from" value="evento">
											    <input type="hidden" name="nombreEvento" value="<%= evento.getNombre() %>">
											    <input type="hidden" name="nombreEdicion" value="<%= e.getNombre() %>">
											    <button type="submit" class="btn btn-danger btn-sm">Archivar</button>
											</form>
            							</div>
        							</div>
    							</div>								
							  </div>
							  <%
                                    	}
							  %>
							  	  </div>
							      </div>
							   <%
							   	}
							   %>
								  
							  </div>
						</div>
					</div>
			    <div class="panel-categorias">
			      <h3 class="mb-3">Categorias</h3>
			      <ul class="grid-categorias">
			      <%
			      		List<String> categorias = evento.getCategorias();
			      		for (String c : categorias) {
			      %>
				        <li><a href="<%= request.getContextPath() %>/home?categoria=<%=c %>"><%=c %></a></li>
				  <%
			      		}
				  %>
			      </ul>
			    </div>
			  </div>
			</div>
		</div>
		</div>
	</main>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</body>
</html>