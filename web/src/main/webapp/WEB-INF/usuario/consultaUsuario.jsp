<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="servidorcentral.EstadoSolicitud, servidorcentral.DtDetalleUsuario, servidorcentral.DtUsuario, servidorcentral.DtAsistente, servidorcentral.DtOrganizador, servidorcentral.DtEdicion, servidorcentral.DtRegistro" %>
<%@page import="servlet.EstadoSesion"%>
<%@page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.util.Map" %>
<%@page import="java.time.LocalDate" %>

<!DOCTYPE html>
<html lang="es">
<head>
	<jsp:include page="/WEB-INF/template/head.jsp"/>
    <meta charset="UTF-8" />
    <title>Consulta de Usuario</title>

    <style>
 		.btn-registrarse {
			color: #0e3d69;
		}
		
		.btn-editar {
		  width: 98px;
		  height: 30px;
		  text-align: center;
		  font-size: 0.875rem;
  		  line-height: 1.5;
  		  display: flex;
  		  align-items: center;
		}
		
		.btn-unfollow {
		  width: 120px;
		  height: 30px;
		  text-align: center;
		  font-size: 0.875rem;
  		  line-height: 1.5;
  		  display: flex;
  		  align-items: center;
		}
		
		.list-group-item.active {
			background-color: #1f5a99;
			border-color: white;
			border-width: 1.5px;
			color: white;
		}
		
        body {
    		background-color: #0e3d69;
    		display: flex;
    		flex-direction: column;
    	}
	    
    	html, body {
    		height: 100%;
    		margin: 0;
    	}
	
    	main {
      		flex: 1;
    		background-color: white;
    	}
    </style>
</head>

<body>
<jsp:include page="/WEB-INF/template/header.jsp"/>

<%
    DtDetalleUsuario usuarioLogueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
    EstadoSesion estado = (EstadoSesion) request.getAttribute("tipo");
    boolean esOrganizador = true;
    DtAsistente asistente = null;
    DtOrganizador organizador = null;
    boolean mismoUsuario = false;
    List<DtUsuario> seguidosPerfil = null;
    List<DtUsuario> seguidores = null;
    // Seguidos del usuario logueado, para mostrar "Seguir" o "Dejar de seguir".
    List<DtUsuario> seguidosLogueado = usuarioLogueado != null ? usuarioLogueado.getSeguido() : new java.util.ArrayList<DtUsuario>();
    if (estado.equals(EstadoSesion.organizador)) {
        organizador = (DtOrganizador) request.getAttribute("usuario");
        esOrganizador = true;
        mismoUsuario = usuarioLogueado != null && usuarioLogueado.getNickname().equals(organizador.getNickname());
        // Seguidos del perfil que se está viendo.
        seguidosPerfil = organizador.getSeguido();
        seguidores = organizador.getSeguidor();
    } else {
        asistente = (DtAsistente) request.getAttribute("usuario");
        esOrganizador = false;
        mismoUsuario = usuarioLogueado != null && usuarioLogueado.getNickname().equals(asistente.getNickname());
        seguidosPerfil = asistente.getSeguido();
        seguidores = asistente.getSeguidor();
    }
%>

<main>
    <div class="container-fluid ms-1 me-0 mt-4">
        <div class="row mt-2">
        	<jsp:include page="/WEB-INF/template/costado.jsp"/>
            <div class="col-9">
                <div class="contenedor-usuario">
                    <div class="panel-datos">
                      <% if (esOrganizador) { %>
                        <img src="<%= request.getContextPath() %>/Imagenes?id=<%= organizador.getImagen() %>" alt="Foto de usuario" style="max-width: 400px" />
                        <div class="datos">
                        	<div class="row align-items-center mt-2">
                        		<div class="col-4 text-center">
                        		  <a href="<%=request.getContextPath() %>/usuario?action=seguidos&user=<%=organizador.getNickname() %>" class="text-center text-decoration-none text-dark">
						<h3 class="mb-0" id="cantSeguidos"><%=seguidosPerfil.size() %></h3>
						<h6 class="mt-0">siguiendo</h6>
                        		  </a>
                        		</div>
                        		<div class="col-4 text-center">
                        		  <a href="<%=request.getContextPath() %>/usuario?action=seguidores&user=<%=organizador.getNickname() %>" class="text-center text-decoration-none text-dark">
						<h3 class="mb-0" id="cantSeguidores"><%=seguidores.size() %></h3>
						<h6 class="mt-0">seguidores</h6>
                        		  </a>
                        		</div>
                        		<div class="col-4 text-end ps-5">
                        		<%
							boolean sigue = false;
							for (DtUsuario dtu : seguidosLogueado) {
								if(dtu.getNickname().equals(organizador.getNickname()))sigue = true;
							}
							if (sigue) {
                        		%>
                        						<button onclick="unfollow(this, '<%=organizador.getNickname() %>')" class="btn btn-secondary btn-unfollow" style="width: 15ch; text-align: center;">Dejar de seguir</button>
						<%
                        			}
                        			else if (usuarioLogueado != null && !mismoUsuario) {
                        		%>
                        					<button onclick="follow(this, '<%=organizador.getNickname() %>')" class="btn btn-primary btn-unfollow" style="width: 15ch; text-align: center;">Seguir</button>
                        		<%
                        					

                        				}
                        				if (mismoUsuario) { 
            		             %>
    		                                <div class="col text-end">
    		                                    <a href="<%= request.getContextPath() %>/usuario?action=editarPerfil" class="btn btn-primary btn-editar" style="width: 13ch;">Editar perfil</a>
    		                                </div>
    		                    <% 
    		                           	}
    						 	%>
						 		</div>
                        	</div>
                            <div class="row">
                                <div class="col mt-4">
                                    <h2><%=organizador.getNombre()%></h2>
                                </div>
	                        </div>

	                            <p><strong>Nickname:</strong> <%=organizador.getNickname()%></p>
	                            <p><strong>Email:</strong> <%=organizador.getEmail()%></p>
	                            <p><strong>Descripción:</strong> <%= organizador.getDescripcion() %></p>
	                            <p><strong>Sitio web:</strong> <%= organizador.getLink() %></p>
	                    </div>
                            <% } else { %>
                            	<img src="<%= request.getContextPath() %>/Imagenes?id=<%= asistente.getImagen() %>" alt="Foto de usuario" style="max-width: 400px"/>
	                        <div class="datos">
	                        	<div class="row align-items-center mt-2">
                        		<div class="col-4 text-center">
                        		  <a href="<%=request.getContextPath() %>/usuario?action=seguidos&user=<%=asistente.getNickname() %>" class="text-center text-decoration-none text-dark">
						<h3 class="mb-0" id="cantSeguidos"><%=seguidosPerfil.size() %></h3>
						<h6 class="mt-0">siguiendo</h6>
                        		  </a>
                        		</div>
                        		<div class="col-4 text-center">
                        		  <a href="<%=request.getContextPath() %>/usuario?action=seguidores&user=<%=asistente.getNickname() %>" class="text-center text-decoration-none text-dark">
						<h3 class="mb-0" id="cantSeguidores"><%=seguidores.size() %></h3>
						<h6 class="mt-0">seguidores</h6>
                        		  </a>
                        		</div>
                        		<div class="col-4 text-end ps-5">
                        		<%
							boolean sigue = false;
							for (DtUsuario dtu : seguidosLogueado) {
								if(dtu.getNickname().equals(asistente.getNickname()))sigue = true;
							}
							if (sigue) {
                        		%>
                        					<button onclick="unfollow(this, '<%=asistente.getNickname() %>')" class="btn btn-secondary btn-unfollow text-center btn-sm" style="width: 15ch; text-align: center;">Dejar de seguir</button>
						<%
                        			}
                        			else if (usuarioLogueado != null && !mismoUsuario && !sigue) {
                        		%>
                        					<button onclick="follow(this, '<%=asistente.getNickname() %>')" class="btn btn-primary btn-follow text-center btn-sm" style="width: 15ch; text-align: center;">Seguir</button>
                        		<%
                        					
                        				}
		                        		if (mismoUsuario) { 
		                        %>
		                                <div class="col text-end">
		                                    <a href="<%= request.getContextPath() %>/usuario?action=editarPerfil" class="btn btn-primary btn-editar" style="width: 13ch;">Editar perfil</a>
		                                </div>
		                        <% 
		                           		}
						 		%>
						 		</div>
                        	</div>
	                        <div class="row mt-4">
	                            	<div class="col">
	                                <h2><%=asistente.getNombre()%> <%=asistente.getApellido() %></h2>
	                            </div>
	                            </div>

	                            <p><strong>Nickname:</strong> <%=asistente.getNickname()%></p>
	                            <p><strong>Email:</strong> <%=asistente.getEmail()%></p>
	                            <%
									DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						        %>
                                <p><strong>Fecha de Nacimiento:</strong> <%= LocalDate.parse(asistente.getFechaNac()).format(formatter) %></p>

                                <% if(asistente.getInstitucion() != null) { %>
                                <p><strong>Institución:</strong> <%= asistente.getInstitucion().getNombre() %> </p>
                        	</div>
                            <%
                            	} else {
                            %>
                            </div>
                            <%
                            }
                            }
                            %>
                    </div>

                    <% if (esOrganizador && !mismoUsuario) { %>
                        <div class="panel-lista">
                            <h3>Ediciones</h3>
                                	<%
                                		List<DtEdicion> ediciones = organizador.getEdicionesAprobadas();
                                		if (ediciones == null || ediciones.isEmpty()) {
                                	%>
								<div class="">Este organizador no tiene ediciones.</div>
							<% 		
							  	} else {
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
							        </div>
							      </div>
							   <%
								    }
								  }
							   %>  
                            </div>
                        </div>
                    <%
                    	} 
                    	else if (esOrganizador && mismoUsuario) {
                    %>
                    	<div class="panel-lista">
                            <h3>Mis ediciones</h3>
                    <%
                    		List<DtEdicion> ediciones = organizador.getEdicionesTodas();
                    		if (ediciones == null || ediciones.isEmpty()) {
                            %>
							<div class="">Aún no tienes ediciones.</div>
						<% 		
							} else {
						%>
						<div class="grid-ediciones">
						<%
							for (DtEdicion e : ediciones) {
						%>
							<div class="card position-relative">
								  	<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img">
								    <%
								    	if (e.getEstado().equals(EstadoSolicitud.CONFIRMADA)) {
								    %>
								       	<span class="badge text-bg-success position-absolute top-0 end-0 m-2">Confirmada</span>
								    <%
								     	}
								     	else if (e.getEstado().equals(EstadoSolicitud.RECHAZADA)){
								    %>
								       	<span class="badge text-bg-danger position-absolute top-0 end-0 m-2">Rechazada</span>
								    <%
								     	}
								     	else if (e.getEstado().equals(EstadoSolicitud.INGRESADA)) {
								    %>
								       	<span class="badge text-bg-warning position-absolute top-0 end-0 m-2">Ingresada</span>
								    <%
								     	} else {
								     %>
								     	<span class="badge text-bg-secondary position-absolute top-0 end-0 m-2">Archivada</span>
								     <%
								     	}
								    %>
							        <div class="card-body">
							          <h5 class="card-title"><%=e.getNombre() %></h5>
							          <a href="<%= request.getContextPath() %>/evento?action=consultaEdicion&name=<%=e.getNombre() %>" class="btn btn-success btn-sm mt-2">Ver detalles</a>
							          <%
							          		if (e.getEstado().equals(EstadoSolicitud.INGRESADA) || e.getEstado().equals(EstadoSolicitud.CONFIRMADA) || e.getEstado().equals(EstadoSolicitud.RECHAZADA)) {
									          if (LocalDate.parse(e.getFin()).isBefore(LocalDate.now())) {
									  %>
									          <button type="button" class="btn btn-outline-secondary btn-sm mt-2" data-bs-toggle="modal" data-bs-target="#modalArchivar<%=e.getNombre().replaceAll("\\s","")%>">Archivar</button>
									  <%
		                                    		} else {
									  %>
									  		  <button type="button" class="btn btn-outline-secondary btn-sm mt-2" data-bs-toggle="modal" data-bs-target="#modalArchivar<%=e.getNombre().replaceAll("\\s","")%>"  disabled>Archivar</button>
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
																    <input type="hidden" name="from" value="usuario">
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
							}
						%> 
						  </div>
						</div>
						<%
                    	}
                    	else if (!esOrganizador && mismoUsuario) {
                    	%>
                    	  <div class="panel-lista">
                    		<h3>Registros</h3>
                    	<%
                    		List<DtRegistro> registros = asistente.getRegistros();
                    		if (registros == null || registros.isEmpty()) {
                                %>
							<div class="">Aún no tienes registros.</div>
						<% 		
							} else {
						%>
						<div class="grid-ediciones">
						<%
							for (DtRegistro r : registros) {
								DtEdicion e = r.getEdicion();
						%>
						  	<div class="card">
						  		<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img">
						        <div class="card-body">
						          <h5 class="card-title"><%=e.getNombre() %></h5>
						          <p>$<%=(int) r.getCosto() %></p>
						          <a href="<%= request.getContextPath() %>/evento?action=consultaEdicion&name=<%=e.getNombre() %>" class="btn btn-success btn-sm mt-2">Ver detalles</a>
						        </div>
						     </div>
						<%
						  }
						%>
						</div>
						<%
							}
                    	%>
                    		</div>
                    	<%
                    	}
				%>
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
				const cantSeguidores = document.getElementById("cantSeguidores");
				const cant = parseInt(cantSeguidores.textContent);
				cantSeguidores.textContent = cant + 1;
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
				const cantSeguidores = document.getElementById("cantSeguidores");
				const cant = parseInt(cantSeguidores.textContent);
				cantSeguidores.textContent = cant - 1;
			}
		}
		
		xhttp.open("POST", "<%= request.getContextPath() %>/ajax", true);
		xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
		xhttp.send("action=unfollow&unfollowed=" + nickname);
	}
</script>
</html>