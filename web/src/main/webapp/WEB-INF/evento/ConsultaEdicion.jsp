<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtDetalleEdicion" %>
<%@page import="servidorcentral.DtTipoRegistro" %>
<%@page import="servidorcentral.DtPatrocinio" %>
<%@page import="servidorcentral.DtRegistro" %>
<%@page import="servlet.EstadoSesion" %>
<%@page import="servidorcentral.DtUsuario, servidorcentral.DtDetalleUsuario" %>
<%@page import="servidorcentral.EstadoSolicitud" %>
<%@page import="java.util.List" %>
<%@page import="java.time.LocalDate" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<jsp:include page="/WEB-INF/template/head.jsp"/>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%= request.getContextPath() %>/media/css/consultaEdicion.css" />
<title>Consulta de Edición</title>
<style>
	.grid-patrocinios img {
		all: unset;
		display: inline-block;
		max-width: 100%;
		height: 70px;
	}
	.btn-row {
	  display: flex;
	  flex-wrap: wrap;
	  gap: 30px;
	  justify-content: flex-start;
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
	.btn-registrarse {
		color: #0e3d69;
	}
	
	.btn-img {
	  text-decoration: none !important;
	  color: #000 !important;
	  font-size: 0.9em;
	  display: inline-block;
	  text-align: center;
	}
	
	.btn-img img {
	  display: block;
	  margin: 0 auto 5px auto;
	}
	
	.btn-img:hover {
	  text-decoration: underline;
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
				<div class="contenedor-edicion">
					<div class="panel-datos">
						<%
							DtDetalleEdicion edicion = (DtDetalleEdicion) request.getAttribute("edicion");
							List<DtTipoRegistro> tiposReg = edicion.getTiposRegistro();
							EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
							String error = (String) request.getAttribute("error");
							
							DtDetalleUsuario usuario_logueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
							DtUsuario organizadorEdicion = edicion.getOrganizador();
							Boolean organizaUsuarioLogueado;
							if ((estado.equals(EstadoSesion.organizador)) && (usuario_logueado.getNickname().equals(organizadorEdicion.getNickname())))
								organizaUsuarioLogueado = true;
							else
								organizaUsuarioLogueado = false;
							
							Boolean edicionFinalizada = LocalDate.now().isAfter(LocalDate.parse(edicion.getFechaFin()));
						%>
						<% if (!edicion.getVideo().equals("")) {
								if (!edicion.getImagen().equals("registroGral.png")) {
						%>
							<div id="carouselVideoImagen" class="carousel carousel-slide" style="width: 450px; height: 260px;">
							    <div class="carousel-inner">
							      <div class="carousel-item active justify-content-center align-items-center" style="overflow: hidden; display: flex; background-color: black;">
                					<img src="<%= request.getContextPath() %>/Imagenes?id=<%= edicion.getImagen() %>" alt="Imagen de la edición">
            					  </div>
							      <div class="carousel-item">
							          <iframe width="450" height="260" src="https://www.youtube.com/embed/<%=edicion.getVideo() %>?autoplay=1&mute=1" title="Video de YouTube" 
							          allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen></iframe>
							      </div>
							    </div>
							
							    <button class="carousel-control-prev" type="button" data-bs-target="#carouselVideoImagen" data-bs-slide="prev">
							      <span class="carousel-control-prev-icon" aria-hidden="true"></span>
							    </button>
							    <button class="carousel-control-next" type="button" data-bs-target="#carouselVideoImagen" data-bs-slide="next">
							      <span class="carousel-control-next-icon" aria-hidden="true"></span>
							    </button>
							</div>
							<% } else { %>
								<iframe width="450" height="260" src="https://www.youtube.com/embed/<%=edicion.getVideo() %>?autoplay=1&mute=1" title="Video de YouTube" 
							          allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen></iframe>
							<% } %>
						<% } else {%>
								<img src="<%= request.getContextPath() %>/Imagenes?id=<%= edicion.getImagen() %>" alt="Imagen de la edición" />
						<% } %>
				    	<div class="datos ms-3">
				        	<h2><%=edicion.getNombre() %></h2>
				        	<p><strong>Sigla:</strong> <%=edicion.getSigla() %></p>
				        <%
							DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				        %>
				        	<p><strong>Fecha inicio:</strong> <%=LocalDate.parse(edicion.getFechaIni()).format(formatter) %></p>
				        	<p><strong>Fecha fin:</strong> <%=LocalDate.parse(edicion.getFechaFin()).format(formatter) %></p>
				        	<p><strong>Fecha de alta:</strong> <%=LocalDate.parse(edicion.getFechaAlta()).format(formatter) %></p>
				        	<p><strong>Ciudad:</strong> <%=edicion.getCiudad() %></p>
				        	<p><strong>País:</strong> <%=edicion.getPais() %></p>
				        	<p><strong>Organizador:</strong> <a href="<%= request.getContextPath() %>/usuario?action=consultaUsuario&user=<%=edicion.getOrganizador().getNickname()%>"><%=edicion.getOrganizador().getNombre() %></a></p>
				      	</div>
				    </div>
				
				    <div class="panel-lista">
				    	<%
				    	DtRegistro registro = (DtRegistro) request.getAttribute("registro");
				    	if (registro != null) {
				    	%>
				    	<div class="row">
							<div class="col-9"><h3>Tipos de Registro</h3>
						     	<div class="accordion accordion-flush" id="accordionFlush">
						    		<%
								   	for (DtTipoRegistro tr : tiposReg) {
    									String idAceptaEspacio = tr.getNombre().replaceAll("\\s+", "_");
									%>
						    			<div class="accordion-item">						
												<button class="accordion-button collapsed flex-grow-1" type="button" data-bs-toggle="collapse" data-bs-target="#<%=idAceptaEspacio %>" aria-expanded="false" aria-controls="<%=idAceptaEspacio %>">
													<%=tr.getNombre() %> - $<%=(int) tr.getCosto() %>
											    </button>
											    <div class="accordion-collapse collapse" id="<%=idAceptaEspacio %>" data-bs-parent="#accordionFlush">
													<div class="accordion-body">
												    	<p><%=tr.getDesc() %></p>
												      	<p>Cupos: <%=tr.getCupos() %></p>
												    </div>
											    </div>
										</div>
									<%
								    }
									%>
								</div>
							</div>	
				    		<div class="col-3">
				    		  <div class="card pt-2 pb-2">
						  		<h3 class="pt-2 ps-3 mb-3">Mi registro</h3>
						  		<div class="card-body mt-0 pt-0 pb-2" style="border: none;">
								    <p><strong>Tipo:</strong> <%=registro.getTipo() %></p>
									<p><strong>Fecha de compra:</strong> <%=LocalDate.parse(registro.getFecha()).format(formatter) %></p>
									<p class="mb-0"><strong>Precio abonado:</strong> $<%=(int) registro.getCosto() %></p>
									<%
										if (registro.isAsistio()) {
									%>
									<p class="text-end mt-0 pt-0"><a href="<%= request.getContextPath() %>/evento?action=pdf&edicion=<%= edicion.getNombre()%>">Descargar</a></p>
									<%
										}
									%>
								</div>
							  </div>
							</div>
						</div>
				    	<%
				    	}
				    	else {
				    	%>
				    		<div class="row">
				    			<div class="col-5"><h3>Tipos de Registro</h3></div>
						    	<%
						    	if (!edicionFinalizada && organizaUsuarioLogueado) {
						    	%>
				    				<div class="col-7 text-end">
				    					<a class="btn btn-nuevo-patrocinio btn-sm" href="<%= request.getContextPath() %>/evento?action=altaTipoRegistro&nombreEdicion=<%=edicion.getNombre() %>">+ Tipo de registro</a>
									</div>
							</div>
						<%
				    			}
				    			else {
				    	%>
				    			  </div>
				    	<%
				    			}
				    			if (tiposReg.isEmpty()) {
				    	%>
				    				<div>No hay tipos de registro disponibles para esta edición.</div>			
				    	<%			
				    			}
				    			else {
				    	%>
				    	  <div class="accordion accordion-flush" id="accordionFlush">
				    	  <%
				    	  		for (DtTipoRegistro tr : tiposReg) {
				    	  			String idAceptaEspacio = tr.getNombre().replaceAll("\\s+", "_");
				    	  %>
							<div class="accordion-item">
								<form action="<%= request.getContextPath() %>/evento?action=comprar&edicion=<%=edicion.getNombre() %>&tipo=<%=tr.getNombre() %>" method="POST">
						    	  <div class="accordion-header d-flex justify-content-between align-items-center">
						    		<button class="accordion-button collapsed flex-grow-1" type="button" data-bs-toggle="collapse" data-bs-target="#<%=idAceptaEspacio%>" aria-expanded="false" aria-controls="<%=idAceptaEspacio%>">
						        		<%=tr.getNombre() %> - $<%=(int) tr.getCosto() %>
						      		</button>
						      		<%
						      			if (estado.equals(EstadoSesion.asistente)) {
						      				String tipoRegistroError = (String) request.getAttribute("tipoRegistroError");
						      			    boolean esTipoConError = request.getAttribute("errorCuposPatrocinio") != null && tipoRegistroError.equals(tr.getNombre());
						      		%>
						      		<div class="col-2 me-1"><input type="text" class="form-control <%= esTipoConError ? "is-invalid" : "" %>" value="<%= esTipoConError ? request.getAttribute("codigo") : "" %>" name="codigo" aria-label="codigo" placeholder="Código" <%= edicionFinalizada ? "disabled" : "" %>></div>
						      		<button class="btn btn-primary btn-sm" type="submit" <%= edicionFinalizada ? "disabled" : "" %>>Comprar</button>
						      		<%
						      			}
						      			else if (estado.equals(EstadoSesion.visitante)) {
						      		%>
						      		<a class="btn btn-primary btn-sm" href="<%= request.getContextPath() %>/home?action=login" <%= edicionFinalizada ? "disabled" : "" %>>Comprar</a>
						      		<%
						      			}
						      			else if (!edicionFinalizada && organizaUsuarioLogueado) {
						      		%>
						      		<a href="${pageContext.request.contextPath}/institucion?action=altaPatrocinio&nombreEdicion=<%=edicion.getNombre() %>&nombreTipoRegistro=<%=tr.getNombre() %>" class="btn btn-nuevo-patrocinio btn-sm col-2 w-auto">+ Patrocinio</a>
						      		<%
						      			}
						      		%>
						      		<script>
  										function confirmarCompra() {
    									alert("¡Gracias por su compra!");
    									return true; // deja que el formulario se envíe después del alert
  									  }
									</script>
						    	  </div>
						    	</form>
						    	<div id="<%=idAceptaEspacio %>" class="accordion-collapse collapse" data-bs-parent="#accordionFlush">
						      		<div class="accordion-body">
						      			<p><%=tr.getDesc() %></p>
						      			<p>Cupos: <%=tr.getCupos() %></p>
						      		</div>
						    	</div>
						  	</div>
						  <%
				    	  		}
				    		  }
				    		}
						  %>	
						  </div>
					  	
					  	<%
					  		if (estado.equals(EstadoSesion.organizador) && edicion.getEstado().equals(EstadoSolicitud.CONFIRMADA) && organizaUsuarioLogueado) {
				    	%>
				    			<div class="mt-2 row">
							  		<a href="<%= request.getContextPath() %>/evento?action=registros&edicion=<%=edicion.getNombre() %>" class="text-end">Ver registros</a>
							  	</div>	
						<%
				    			}
					    	if (error != null) {
						%>
							      	<div class="col-11 text-end" style="color: #ff0000">*<%=error %></div>
						<%
							}
					    	
					    	if (estado.equals(EstadoSesion.asistente) && edicionFinalizada && registro == null) {
					    %>
					    	<div class="form-text offset-sm-9" style="font-size: 0.85rem;">* Edición finalizada.</div>
					    <%
					    	}
					    %>
					    
						</div>
						
				
					
					<div class="panel-lista">
				      <h3>Patrocinios</h3>
				      <div class="btn-row">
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
					      		<a href="<%= request.getContextPath() %>/institucion?action=consultaPatrocinio&codigo=<%= p.getCodigo() %>&name=<%= edicion.getNombre() %>" class="btn-img">
							    	<img src="<%= request.getContextPath() %>/Imagenes?id=<%= p.getInstitucion().getImg() %>" width="100">
							    	<%=p.getInstitucion().getNombre() %>
								</a>
				      		</div>
				      	<%
				      		}
						%>
					  </div>
				    </div>
				</div>
			</div>
		</div>
	</main>	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>	
</body>
</html>
