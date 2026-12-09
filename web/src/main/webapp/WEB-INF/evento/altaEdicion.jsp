<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<jsp:include page="/WEB-INF/template/head.jsp"/>
	<meta charset="UTF-8">
	<title>Alta Edición</title>
</head>
<body>
	<jsp:include page="/WEB-INF/template/header.jsp"/>
	<main>
		<div class="container-fluid mt-4 mb-4 me-3">
			<div class="row">
				<jsp:include page="/WEB-INF/template/costado.jsp"/>
				<div class="col-9">
					<div class="container-fluid p-4 mr-2 mt-4 me-5 mb-2 rounded" style="background-color: #eeeeee; border-color: #dddddd; border-width: 2">
					<form action="${pageContext.request.contextPath}/evento?action=altaEdicion" method="post" enctype="multipart/form-data">
						<h2>Nueva Edición</h2>
						<input type="hidden" name="nombreEvento" value="<%= request.getParameter("nombreEvento") != null ? request.getParameter("nombreEvento") : request.getAttribute("nombreEvento") %>">					
						<div class="mb-4 row mt-4">
							  <label class="col-sm-2 col-form-label text-center">Nombre</label>
							  <div class="col-sm-3">
							    	<input type="text" class="form-control <%= request.getAttribute("errorNombre") != null ? "is-invalid" : "" %>" id="nombreEdicion" name="nombreEdicion" value="<%= request.getAttribute("nombreEdicion") != null ? request.getAttribute("nombreEdicion") : "" %>" required autofocus>
							    	<% if (request.getAttribute("errorNombre") != null) { %>
									    <div class="invalid-feedback"><%= request.getAttribute("error") %></div>
									<% } %>
							  </div>
							  <label class="offset-sm-1 col-sm-2 col-form-label text-center">Ciudad</label>
							  <div class="col-sm-3">
							    	<input type="text" class="form-control" id="sigla" name="ciudadEdicion" value="<%= request.getAttribute("ciudadEdicion") != null ? request.getAttribute("ciudadEdicion") : "" %>" required>
							  </div>
						</div>
						<div class="mb-4 row">
							  <label class="col-sm-2 col-form-label text-center">Sigla</label>
							  <div class="col-sm-3">
							    	<input type="text" class="form-control" id="sigla" name="siglaEdicion" value="<%= request.getAttribute("siglaEdicion") != null ? request.getAttribute("siglaEdicion") : "" %>" required>
							  </div>
							  <label class="offset-sm-1 col-sm-2 col-form-label text-center">País</label>
							  <div class="col-sm-3">
							    	<input type="text" class="form-control" id="pais" name="paisEdicion" value="<%= request.getAttribute("paisEdicion") != null ? request.getAttribute("paisEdicion") : "" %>" required>
							  </div>
						</div>
						
						<div class="mb-4 row">
							<label class="col-sm-2 col-form-label text-center">Fecha de Inicio</label>
							<div class="col-sm-3">
								<input type="date" class="form-control <%= request.getAttribute("errorFechaInicio") != null ? "is-invalid" : "" %>" id="fechaIni" name="fechaInicioEdicion" value="<%= request.getAttribute("fechaInicioEdicion") != null ? request.getAttribute("fechaInicioEdicion") : "" %>"  required>
							    <% if (request.getAttribute("errorFechaInicio") != null) { %>
								    <div class="invalid-feedback"><%= request.getAttribute("errorI") %></div>
								<% } %>
							</div>
							<label class="offset-sm-1 col-sm-2 col-form-label text-center">Fecha de Fin</label>
							<div class="col-sm-3">
								<input type="date" class="form-control <%= request.getAttribute("errorFechaFin") != null ? "is-invalid" : "" %>" id="fechaFin" name="fechaFinEdicion" value="<%= request.getAttribute("fechaFinEdicion") != null ? request.getAttribute("fechaFinEdicion") : "" %>" required>
							    <% if (request.getAttribute("errorFechaFin") != null) { %>
								    <div class="invalid-feedback"><%= request.getAttribute("errorF") %></div>
								<% } %>
							</div>
				        </div>
					        
						<div class="mb-4 row">
							  <label class="col-auto col-form-label text-end">Imagen (opcional)</label>
							  <div class="col-sm-6">
							    	<input class="form-control" type="file" id="imagen" name="imagen">
							  </div>
						</div>
						
						<div class="mb-4 row">
							  <label class="col-sm-2 col-form-label text-end">Video (opcional)</label>
							  <div class="col-sm-6">
							    	<input type="url" class="form-control" id="video" name="videoEdicion" value="<%= request.getAttribute("videoEdicion") != null ? request.getAttribute("videoEdicion") : "" %>">
							  </div>
						</div>
					        
				        <div class="mb-3 row">
							  <div class="col-sm-10"></div>
							  <div class="col-auto">
							  		<button class="btn btn-primary" type="submit">Aceptar</button>
							  </div>
						</div>
						<div class="modal fade" id="comoProceder" tabindex="-1" aria-labelledby="comoProcederLabel" aria-hidden="true">
							<div class="modal-dialog modal-dialog-centered modal-lg">
								<div class="modal-content">
									<div class="modal-header">
								    	<h1 class="modal-title fs-5" id="exampleModalLabel">¡Edición creada con éxito!</h1>
								        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
								    </div>
								    <div class="modal-body mb-3 mt-3">
								    	La edición se ha creado correctamente. ¿Te gustaría dar de alta otra edición de este evento, o un tipo de registro para esta edición?
								    </div>
								    <div class="modal-footer">
								    	<a href="${pageContext.request.contextPath}/home" type="button" class="btn btn-secondary">Volver al inicio</a>
								    	<a href="${pageContext.request.contextPath}/evento?action=altaEdicion&nombreEvento=${nombreEvento}" type="button" class="btn btn-outline-success">Dar de alta otra edición</a>
								        <a href="${pageContext.request.contextPath}/evento?action=altaTipoRegistro&nombreEdicion=<%= request.getParameter("nombreEdicion") != null ? request.getParameter("nombreEdicion") : request.getAttribute("nombreEdicion") %>" type="button" class="btn btn-success">Dar de alta un tipo de registro</a>
								    </div>
								</div>
							</div>
						</div>
					</form>
				</div>
			  </div>
			</div>
		</div>
	</main>
	
	<%
    Boolean exito = (Boolean) request.getAttribute("exito");
    if (exito != null && exito) {
	%>
	    <script>
	        document.addEventListener("DOMContentLoaded", function() {
	            var modal = new bootstrap.Modal(document.getElementById("comoProceder"));
	            modal.show();
	        });
		</script>
	<%
	}
	%>
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	    const campoNombre = document.getElementById("nombre");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	    const campoNombre = document.getElementById("fechaIni");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	    const campoNombre = document.getElementById("fechaFin");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</body>
</html>