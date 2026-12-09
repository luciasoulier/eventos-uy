<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<jsp:include page="/WEB-INF/template/head.jsp"/>
	<meta charset="UTF-8">
	<title>Alta Tipo de Registro</title>
</head>
<body>
	<jsp:include page="/WEB-INF/template/header.jsp"/>
	<main>
		<div class="container-fluid mt-4 mb-4 me-3">
			<div class="row">
				<jsp:include page="/WEB-INF/template/costado.jsp"/>
				<div class="col-9">
					<div class="container-fluid p-4 mr-2 me-0 rounded" style="background-color: #eeeeee; border-color: #dddddd; border-width: 2">
						<form action="${pageContext.request.contextPath}/evento?action=altaTipoRegistro" method="post" enctype="multipart/form-data">
							<h2>Nuevo Tipo de Registro</h2>
							<input type="hidden" name="nombreEdicion" value="<%= request.getAttribute("nombreEdicion") %>">
							<div class="mb-3 row mt-4">
								<label class="col-sm-2 col-form-label">Nombre</label>
									<div class="col-sm-3">
							    	<input type="text" class="form-control <%= request.getAttribute("errorNombre") != null ? "is-invalid" : "" %>" id="nombreTipoRegistro" name="nombreTipoRegistro" value="<%= request.getAttribute("nombreTipoRegistro") != null ? request.getAttribute("nombreTipoRegistro") : "" %>" required autofocus>
							    	<% if (request.getAttribute("errorNombre") != null) { %>
								    	<div class="invalid-feedback"><%= request.getAttribute("error") %></div>
									<% } %>
							  	</div>
							</div>
							<div class="mb-3 row">
								  <label class="col-sm-2 col-form-label">Descripción</label>
								  <div class="col-sm-9">
							   	  	<textarea class="form-control" id="descripcion" name="descripcionTipoReg" rows="3" required><%= request.getAttribute("descripcionTipoReg") != null ? request.getAttribute("descripcionTipoReg") : "" %></textarea>
							      </div>
							</div>
							<div class="mb-3 row">
								  <label class="col-sm-2 col-form-label">Precio</label>
								  <div class="col-sm-5">
									<div class="input-group">
										  <span class="input-group-text">$</span>
										  <input type="number" class="form-control <%= request.getAttribute("errorPrecio") != null ? "is-invalid" : "" %>" id="precio" name="precioTipoReg" value="<%= request.getAttribute("precioTipoReg") != null ? request.getAttribute("precioTipoReg") : "" %>" required>
									</div>
									<% if (request.getAttribute("errorPrecio") != null) { %>
										<div class="invalid-feedback"><%= request.getAttribute("errorMsgPrecio") %></div>
									<% } %>
								</div>
							</div>
							<div class="mb-3 row">
								  <label class="col-sm-2 col-form-label">Cupos</label>
								  <div class="col-sm-2">
								  	<input type="number" class="form-control <%= request.getAttribute("errorCupos") != null ? "is-invalid" : "" %>" id="cupos" name="cuposTipoReg" value="<%= request.getAttribute("cuposTipoReg") != null ? request.getAttribute("cuposTipoReg") : "" %>" required>
							    	<% if (request.getAttribute("errorCupos") != null) { %>
									    <div class="invalid-feedback"><%= request.getAttribute("errorMsgCupos") %></div>
									<% } %>
								  </div>
							</div>
							<div class="mb-3 row mt-2">
								  <div class="col-sm-10"></div>
								  <div class="col-auto">
								  		<button class="btn btn-primary" type="submit">Aceptar</button>
								  </div>
							</div>
							<div class="modal fade" id="comoProceder" tabindex="-1" aria-labelledby="comoProcederLabel" aria-hidden="true">
								<div class="modal-dialog modal-dialog-centered modal-lg">
									<div class="modal-content">
										<div class="modal-header">
									    	<h1 class="modal-title fs-5" id="exampleModalLabel">¡Tipo de registro creado con éxito!</h1>
									        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
									    </div>
									    <div class="modal-body mt-3 mb-3">
									    	El tipo de registro se ha creado correctamente. ¿Te gustaría dar de alta otro tipo de registro para esta edición, o un patrocinio para este tipo de registro?
									    </div>
									    <div class="modal-footer">
									    	<a href="${pageContext.request.contextPath}/home" type="button" class="btn btn-secondary">Volver al inicio</a>
									    	<a href="${pageContext.request.contextPath}/evento?action=altaTipoRegistro&nombreEdicion=${nombreEdicion}" type="button" class="btn btn-outline-success">Dar de alta otro tipo de registro</a>
									        <a href="${pageContext.request.contextPath}/institucion?action=altaPatrocinio&nombreEdicion=${nombreEdicion}&nombreTipoRegistro=<%=request.getAttribute("nombreTipoRegistro") %>" type="button" class="btn btn-success">Dar de alta un patrocinio</a>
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
	    const campoNombre = document.getElementById("precio");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	    const campoNombre = document.getElementById("cupos");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</body>
</html>