<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<jsp:include page="/WEB-INF/template/head.jsp"/>
	<meta charset="UTF-8">
	<title>Alta Patrocinio</title>
</head>
<body>
	<jsp:include page="/WEB-INF/template/header.jsp"/>
	<main>
		<div class="container-fluid mt-4 mb-4 me-3">
			<div class="row">
				<jsp:include page="/WEB-INF/template/costado.jsp"/>
				<div class="col-9">
					<div class=" p-4 mr-2 rounded" style="background-color: #eeeeee; border-color: #dddddd; border-width: 2">
						<% 
					    String error = (String) request.getAttribute("errorMsgExiste");
					    if (error != null) { 
					 %>
					     <div class="alert alert-danger" role="alert">
					       <strong>Error:</strong> <%= error %>
					     </div>
					 <% 
					    }
					 %>
						<form action="${pageContext.request.contextPath}/institucion?action=altaPatrocinio" method="post">
							<h2>Nuevo Patrocinio</h2>
							<input type="hidden" name="nombreEdicion" value="<%= request.getAttribute("nombreEdicion") %>">
							<input type="hidden" name="nombreTipoRegistro" value="<%= request.getAttribute("nombreTipoRegistro") %>">
							<div class="mb-3 row mt-4">
								  <label class="col-sm-2 col-form-label text-center">Código</label>
								  <div class="col-sm-3">
								    	<input type="text" class="form-control" id="codigo" name="codigoPatrocinio" value="<%= request.getAttribute("codigoPatrocinio") != null ? request.getAttribute("codigoPatrocinio") : "" %>" required autofocus>
								  </div>
							</div>
							<div class="mb-3 row">
								  <label class="col-sm-2 col-form-label text-center">Institución</label>
								  <div class="col-sm-5">
								  	  <select class="form-select" id="nivel" name="institucionPatrocinio" required>
										    <option value="" disabled selected hidden>Elegir...</option>
										    <% java.util.List<String> instituciones = (java.util.List<String>) request.getAttribute("instituciones");
												if(instituciones != null){
													for(String inst: instituciones){
											%>	
								            <option value="<%=inst%>" <%= inst.equals(request.getAttribute("institucionPatrocinio") != null ? request.getAttribute("institucionPatrocinio").toString() : request.getParameter("institucionPatrocinio")) ? "selected" : "" %>><%=inst%></option>
								            <%
								            		}
								            	}
								            %>
								      </select>
								  </div>
							</div>
							<div class="mb-3 row">
								<label class="col-sm-2 col-form-label text-center">Aporte</label>
								<div class="col-sm-5">
									<div class="input-group">
										  <span class="input-group-text">$</span>
										  <input type="number" class="form-control <%= request.getAttribute("errorAporte") != null ? "is-invalid" : "" %>" id="aporte" name="aportePatrocinio" value="<%= request.getAttribute("aportePatrocinio") != null ? request.getAttribute("aportePatrocinio") : "" %>" required>
									</div>
									<% if (request.getAttribute("errorAporte") != null) { %>
										<div class="invalid-feedback"><%= request.getAttribute("errorMsgAporte") %></div>
									<% } %>
								</div>
							</div>
							<div class="mb-3 row">
								<div class="mb-3 row">
								    <label class="col-sm-2 col-form-label text-center">Nivel</label>
								    <div class="col-sm-3">
								        <select class="form-select" id="nivel" name="nivelPatrocinio" required>
								            <option value="" disabled selected hidden>Elegir...</option>
								            <option value="Platino" <%= "Platino".equals(request.getAttribute("nivelPatrocinio")) ? "selected" : "" %>>Platino</option>
								            <option value="Oro" <%= "Oro".equals(request.getAttribute("nivelPatrocinio")) ? "selected" : "" %>>Oro</option>
								            <option value="Plata" <%= "Plata".equals(request.getAttribute("nivelPatrocinio")) ? "selected" : "" %>>Plata</option>
								            <option value="Bronce" <%= "Bronce".equals(request.getAttribute("nivelPatrocinio")) ? "selected" : "" %>>Bronce</option>
								        </select>
								    </div>
								</div>
							</div>
							<div class="mb-3 row">
								  <label class="col-sm-2 col-form-label text-center">Cupos</label>
								  <div class="col-sm-2">
								  	<input type="number" class="form-control <%= request.getAttribute("errorCupos") != null ? "is-invalid" : "" %>" id="cupos" name="cuposPatrocinio" value="<%= request.getAttribute("cuposPatrocinio") != null ? request.getAttribute("cuposPatrocinio") : "" %>" required>
							    	<% if ((request.getAttribute("errorCupos20") != null) || (request.getAttribute("errorCupos") != null)) { %>
									    <div class="invalid-feedback"><%= request.getAttribute("errorMsgCupos") %></div>
									<% } %>
								  </div>
								  <div class="form-text offset-sm-2">* El costo de los registros gratuitos no puede superar el 20% del aporte</div>
							</div>		
							<div class="mb-3 row mt-2">
								  <div class="col-sm-10"></div>
								  <div class="col-auto">
								  		<button class="btn btn-primary" type="submit">Aceptar</button>
								  </div>
							</div>
						</form>
					</div>
				</div>
				<div class="modal fade" id="comoProceder" tabindex="-1" aria-labelledby="comoProcederLabel" aria-hidden="true">
					<div class="modal-dialog modal-dialog-centered">
						<div class="modal-content">
							<div class="modal-header">
						    	<h1 class="modal-title fs-5" id="exampleModalLabel">¡Patrocinio creado con éxito!</h1>
						        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
						    </div>
						    <div class="modal-body">
							 	El patrocinio se ha creado correctamente. ¿Te gustaría dar de alta otro patrocinio para este tipo de registro?
						    </div>
						    <div class="modal-footer">
						    	<a href="${pageContext.request.contextPath}/home" type="button" class="btn btn-secondary">Volver al inicio</a>
						        <a href="${pageContext.request.contextPath}/institucion?action=altaPatrocinio&nombreEdicion=<%=request.getAttribute("nombreEdicion") %>&nombreTipoRegistro=<%=request.getAttribute("nombreTipoRegistro") %>" type="button" class="btn btn-outline-success">Dar de alta otro patrocinio</a>
						    </div>
						</div>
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
	    const campoNombre = document.getElementById("cupos");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	    const campoNombre = document.getElementById("aporte");
	
	    campoNombre.addEventListener("input", function() {
	        campoNombre.classList.remove("is-invalid");
	    });
	});
	</script>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>		
</body>
</html>