<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtEvento" %>
<%@page import="servidorcentral.DtUsuario" %>
<%@page import="servidorcentral.DtDetalleUsuario" %>
<%@page import="servlet.EstadoSesion"%>
<%@page import="java.util.List" %>
<%@page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
	<jsp:include page="/WEB-INF/template/head.jsp"/>
	<meta charset="UTF-8">
	<title>Home</title>
	<style>
		.text-truncate-multiline {
			display: -webkit-box;
			-webkit-line-clamp: 3; 
			-webkit-box-orient: vertical;
			overflow: hidden;
			text-overflow: ellipsis;
		}
		.card-body-usuario {
			height: 100px;
			padding: 0.75rem;
		}
		.card-body-eventos {
			height: 160px;
			padding: 0.75rem;
		}
	</style>
</head>
<body>
	<jsp:include page="/WEB-INF/template/header.jsp"/>
	
	<main>
	  <div class="container-fluid mt-4 mb-3">
		<div class="row mt-2">
			<jsp:include page="/WEB-INF/template/costado.jsp"/>
			<div class="col-9">
				<div class="row">
					<ul class="nav nav-tabs" id="tab-list" role="tab-list">
					   	<li class="nav-item">
					   		<button class="nav-link active" id="eventos-tab" data-bs-toggle="tab" data-bs-target="#nav-eventos" type="button" role="tab">Eventos</button>
					   	</li>
					   	<li class="nav-item" role="presentation">
					   		<button class="nav-link" id="usuarios-tab" data-bs-toggle="tab" data-bs-target="#nav-usuarios" type="button" role="tab">Usuarios</button>
						</li>
					</ul>
			</div>
			<div class="tab-content" id="nav-tabContent">
				<div class="tab-pane fade  show active" id="nav-eventos" role="tabpanel">
				  	<div class="container">
				  	  <%
				  		java.util.List<DtEvento> ListadoEventos = (java.util.List<DtEvento>) request.getAttribute("eventos");
				  		if(ListadoEventos == null || ListadoEventos.isEmpty() ){	
				  	  %>
				  	  	<p class="mt-3">No hay eventos disponibles.</p>
				  	  
				  	  <div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
				  	  <%
				  		}	
				  	  	else {
				  	  %>
				  	  	<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
				  	  <%
				  	  		for(DtEvento e : ListadoEventos){  	
				  	  %>
						  <div class="col">
						    <div class="card h-100 d-flex flex-column justify-content-between">
						      <img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img-top border-bottom border-0 border-secondary" alt="<%= e.getNombre() %>">
							  <div class="card-body-eventos">
							    <h5 class="card-title"><%= e.getNombre() %></h5>
							    <p class="card-text text-truncate-multiline"><%= e.getDescripcion() %></p>
							  </div>
							  <div class="mt-auto mb-3 ms-2">
								<a href="${pageContext.request.contextPath}/evento?action=consultaEvento&name=<%=e.getNombre() %>" class="btn btn-success btn-sm">Ver detalles</a>
								<% 
									EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
									if (estado.equals(EstadoSesion.organizador)){
								%>
    							<button type="button" class="btn btn-secondary btn-sm" data-bs-toggle="modal" data-bs-target="#modalBaja<%=e.getNombre().replaceAll("\\s","")%>">Dar de baja</button>
							  </div>

							<div class="modal fade" id="modalBaja<%=e.getNombre().replaceAll("\\s","")%>" tabindex="-1" aria-labelledby="modalBajaLabel<%=e.getNombre().replaceAll("\\s","")%>" aria-hidden="true">
    							<div class="modal-dialog modal-dialog-centered">
        							<div class="modal-content">
            							<div class="modal-header">
                							<h1 class="modal-title fs-5" id="modalBajaLabel<%=e.getNombre().replaceAll("\\s","")%>">Confirmar</h1>
                							<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            							</div>
            							<div class="modal-body">
                							¿Estás seguro que quieres dar de baja el evento "<%=e.getNombre()%>"?
            							</div>
            							<div class="modal-footer">
                							
                							<a href="${pageContext.request.contextPath}/home" type="button" class="btn btn-secondary btn-sm">Cancelar</a>               						
                							<a href="${pageContext.request.contextPath}/home?action=darDeBajaEvento&nombre=<%=e.getNombre()%>" type="button" class="btn btn-danger btn-sm">Finalizar</a>
            							</div>
        							</div>
    							</div>
								
								<% } %>								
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
				  </div>
				  <div class="tab-pane fade" id="nav-usuarios" role="tabpanel">
				  	<div class="container">
				  		<div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
				  		<%
				  			java.util.ArrayList<DtUsuario> ListadoUsuarios = (java.util.ArrayList<DtUsuario>) request.getAttribute("usuarios");
				  			if (ListadoUsuarios != null && !ListadoUsuarios.isEmpty()){
				  				for (DtUsuario u : ListadoUsuarios) {
				  		%>
							<div class="col">
						   		<div class="card h-100">
						   			<img src="<%= request.getContextPath() %>/Imagenes?id=<%= u.getImagen() %>"  class="card-img-top border-bottom border-0 border-secondary" alt="<%= u.getNombre() %>">
						 			<%
						 				EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
						 				if (estado.equals(EstadoSesion.asistente) || estado.equals(EstadoSesion.organizador)) {
						 					DtDetalleUsuario usr = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
						 					List<DtUsuario> seguidos = usr.getSeguido();
						 					boolean sigue = false;
						 					for (DtUsuario dtu : seguidos) {
						 						sigue = sigue || dtu.getNickname().equals(u.getNickname());
						 					}
						 					if (sigue) {
						 			%>
						 					<button onclick="unfollow(this, '<%=u.getNickname() %>')" class="btn btn-secondary btn-sm position-absolute top-0 end-0 m-2">Dejar de seguir</button>
						 			<%
						 					}
						 					else if (!u.getNickname().equals(usr.getNickname())) {
						 			%>
						 					<button onclick="follow(this, '<%=u.getNickname() %>')" class="btn btn-primary btn-sm position-absolute top-0 end-0 m-2">Seguir</button>
								 	<%			
						 						
						 					}
				  						}
						 			%>
						 			<div class="card-body-usuario">
						    			<h5 class="card-title"><%= u.getNombre() %></h5>
						    			<p class="card-text text-body-secondary"><%= u.getNickname() %></p>
						  			</div>
						  			<div class="mt-auto mb-3 ms-2">
								    	<a href="${pageContext.request.contextPath}/usuario?action=consultaUsuario&user=<%=u.getNickname() %>" class="btn btn-success btn-sm">Ver detalles</a>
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
				</div>
		  	</div>
		</div>
	  </div>
	</main>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	
</body>
<script>
	function follow(button, nickname) {
		const xhttp = new XMLHttpRequest();
		xhttp.onreadystatechange = function() {
			if (this.readyState === 4 && this.status === 200) {
				button.textContent = "Dejar de seguir";
				button.classList.remove("btn-primary");
				button.classList.add("btn-secondary");
				button.onclick = function() { unfollow(button, nickname); };
			}
		}
		
		xhttp.open("POST", "<%= request.getContextPath() %>/ajax", true);
		xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
		xhttp.send("action=follow&followed=" + nickname);
	}
	
	function unfollow(button, nickname) {
		const xhttp = new XMLHttpRequest();
		xhttp.onreadystatechange = function() {
			if (this.readyState === 4 && this.status === 200) {
				button.textContent = "Seguir";
				button.classList.remove("btn-secondary");
				button.classList.add("btn-primary");
				button.onclick = function() { follow(button, nickname); };
			}
		}
		
		xhttp.open("POST", "<%= request.getContextPath() %>/ajax", true);
		xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
		xhttp.send("action=unfollow&unfollowed=" + nickname);
	}
</script>
</html>