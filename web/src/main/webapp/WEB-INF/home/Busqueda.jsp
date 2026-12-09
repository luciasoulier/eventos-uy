<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtEvento" %>
<%@page import="servidorcentral.DtEdicion" %>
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
					   		<button class="nav-link" id="usuarios-tab" data-bs-toggle="tab" data-bs-target="#nav-ediciones" type="button" role="tab">Ediciones</button>
						</li>
					</ul>
			</div>
			<div class="tab-content" id="nav-tabContent">
				<div class="tab-pane fade  show active" id="nav-eventos" role="tabpanel">
					<%
					java.util.List<DtEvento> eventos = (java.util.List<DtEvento>) request.getAttribute("eventos");
					%>
					<div class="row d-flex align-items-center" style="background-color: #f8f8f8; height: 40px;">
					    <div class="col-6 d-flex justify-content-center align-items-center">
					        <p class="mb-0"><%=eventos.size() %> resultado(s)</p>
					    </div>
					    <div class="col-6 d-flex justify-content-center align-items-center">
					        <div class="d-flex align-items-center">
					            <p class="mb-0 me-2">Ordenar por:</p>
					            <select class="form-select" onchange="ordenarEventos(this.value)" 
					                    style="background-color: #f8f8f8; border-color: #f8f8f8; width: auto;">
					                <option value="fecha" selected>Fecha de alta</option>
					                <option value="az">Orden A-Z</option>
					                <option value="za">Orden Z-A</option>
					            </select>
					        </div>
					    </div>
					</div>
				  	<div class="container">
				  	  <%
				  		if(eventos == null || eventos.isEmpty() ){	
				  	  %>
				  	  	<p class="mt-3">No hay eventos que coincidan con la búsqueda.</p>
				  	  
				  	  <div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
				  	  <%
				  		}	
				  	  	else {
				  	  %>
				  	  	<div class="row row-cols-1 row-cols-md-4 g-4 mt-0" id="panelEventos">
				  	  <%
				  	  		for(DtEvento e : eventos){  	
				  	  %>
						  <div class="col" data-fecha="<%= e.getFechaAlta() %>">
						    <div class="card h-100 d-flex flex-column justify-content-between">
						      <img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img-top border-bottom border-0 border-secondary" alt="<%= e.getNombre() %>">
							  <div class="card-body-eventos">
							    <h5 class="card-title"><%= e.getNombre() %></h5>
							    <p class="card-text text-truncate-multiline"><%= e.getDescripcion() %></p>
							  </div>
							  <div class="mt-auto mb-3 ms-2">
								<a href="${pageContext.request.contextPath}/evento?action=consultaEvento&name=<%=e.getNombre() %>" class="btn btn-success btn-sm">Ver detalles</a>
							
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
				  <div class="tab-pane fade" id="nav-ediciones" role="tabpanel">
				  		<%
						java.util.List<DtEdicion> ediciones = (java.util.List<DtEdicion>) request.getAttribute("ediciones");
						%>
						<div class="row d-flex align-items-center" style="background-color: #f8f8f8; height: 40px;">
						    <div class="col-6 d-flex justify-content-center align-items-center">
						        <p class="mb-0"><%=ediciones.size() %> resultado(s)</p>
						    </div>
						    <div class="col-6 d-flex justify-content-center align-items-center">
						        <div class="d-flex align-items-center">
						            <p class="mb-0 me-2">Ordenar por:</p>
						            <select class="form-select" onchange="ordenarEdiciones(this.value)" 
						                    style="background-color: #f8f8f8; border-color: #f8f8f8; width: auto;">
						                <option value="fecha" selected>Fecha de alta</option>
						                <option value="az">Orden A-Z</option>
						                <option value="za">Orden Z-A</option>
						            </select>
						        </div>
						    </div>
						</div>
					  	<div class="container">
					  	  <%
					  		if(ediciones == null || ediciones.isEmpty() ){	
					  	  %>
					  	  	<p class="mt-3">No hay ediciones que coincidan con la búsqueda.</p>
					  	  
					  	  <div class="row row-cols-1 row-cols-md-4 g-4 mt-0">
					  	  <%
					  		}	
					  	  	else {
					  	  %>
					  	  	<div class="row row-cols-1 row-cols-md-4 g-4 mt-0" id="panelEdiciones">
					  	  <%
					  	  		for(DtEdicion e : ediciones){  	
					  	  %>
							  <div class="col" data-fecha="<%= e.getFechaAlta() %>">
							    <div class="card d-flex flex-column justify-content-between">
							      	<img src="<%= request.getContextPath() %>/Imagenes?id=<%= e.getImagen() %>" class="card-img">
							        <div class="card-body">
							          <h5 class="card-title"><%=e.getNombre() %></h5>
							          <a href="<%= request.getContextPath() %>/evento?action=consultaEdicion&name=<%=e.getNombre() %>" class="btn btn-success btn-sm mt-2">Ver detalles</a>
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
	  </div>
	</main>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	
</body>
<script>
function ordenarEventos(tipo) {
    const panel = document.getElementById("panelEventos");
    const cards = Array.from(panel.getElementsByClassName("col"));

    const datos = cards.map(card => {
        const titulo = card.querySelector(".card-title").textContent.trim().toLowerCase();
        const fecha = card.dataset.fecha;
        return { card, titulo, fecha };
    });

    if (tipo === "az") {
        datos.sort((a, b) => a.titulo.localeCompare(b.titulo));
    } else if (tipo === "za") {
        datos.sort((a, b) => b.titulo.localeCompare(a.titulo));
    } else {
        datos.sort((a, b) => new Date(b.fecha) - new Date(a.fecha));
    }

    panel.innerHTML = "";
    datos.forEach(d => panel.appendChild(d.card));
}

function ordenarEdiciones(tipo) {
    const panel = document.getElementById("panelEdiciones");
    const cards = Array.from(panel.getElementsByClassName("col"));

    const datos = cards.map(card => {
        const titulo = card.querySelector(".card-title").textContent.trim().toLowerCase();
        const fecha = card.dataset.fecha;
        return { card, titulo, fecha };
    });

    if (tipo === "az") {
        datos.sort((a, b) => a.titulo.localeCompare(b.titulo));
    } else if (tipo === "za") {
        datos.sort((a, b) => b.titulo.localeCompare(a.titulo));
    } else {
        datos.sort((a, b) => new Date(b.fecha) - new Date(a.fecha));
    }

    panel.innerHTML = "";
    datos.forEach(d => panel.appendChild(d.card));
}
</script>
</html>