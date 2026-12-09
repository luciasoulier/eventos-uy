<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="servidorcentral.DtUsuario, servidorcentral.DtDetalleUsuario, servidorcentral.DtAsistente, servidorcentral.DtOrganizador"%>
<%@page import="servlet.EstadoSesion" %>

<!DOCTYPE html>
<html lang="es">
  <head>
     <jsp:include page="/WEB-INF/template/head.jsp"/>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
    rel="stylesheet"
>
    <title>Editar perfil</title>
    <style>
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
	    
	    .panel-datos img{	
	    	min-width: 250px;	
	    }
    </style>
  </head>
  


<body>
<jsp:include page="/WEB-INF/template/header.jsp"/>

<%
	EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");

%>

<main>
  <div class="row ps-1 pe-0 pt-4 pb-4" style="background-color: white">
    <div class="row mt-2">
      <jsp:include page="/WEB-INF/template/costado.jsp"/>
      <div class="col-9">
				<div class="contenedor-usuario">
					<form action="<%= request.getContextPath() %>/usuario" method="POST" enctype="multipart/form-data" id="formDatos">
					<input type="hidden" name="action" value="modificarPerfil">
					<div class="panel-datos">
						<div class="d-flex flex-column align-items-center">
							<%
			              	if (estado.equals(EstadoSesion.asistente)){
			              		DtAsistente a = (DtAsistente) request.getAttribute("usuario");
			                %>
							<img id="fotoUsuario" class="foto-usuario" src="<%= request.getContextPath() %>/Imagenes?id=<%=a.getImagen() %>" alt="Foto de usuario" />
							<% }else if (estado.equals(EstadoSesion.organizador)){
            					DtOrganizador o = (DtOrganizador) request.getAttribute("usuario");%>
            				<img id="fotoUsuario" class="foto-usuario" src="<%= request.getContextPath() %>/Imagenes?id=<%=o.getImagen() %>" alt="Foto de usuario" />
            				<%
								}
            				%>	
							<button type="button" class="btn" data-bs-toggle="modal" data-bs-target="#elegirImagen">Editar imagen</button>
						</div>
						<div class="modal fade" id="elegirImagen" tabindex="-1" aria-labelledby="elegirImagenLabel" aria-hidden="true">
							<div class="modal-dialog modal-dialog-centered modal-lg">
								<div class="modal-content">
									<div class="modal-header">
								    	<h1 class="modal-title fs-5">Editar imagen</h1>
								        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close">
								        </button>
								    </div>
								    <div class="modal-body mb-3 mt-3">
								    	¿Qué desea hacer con su foto de perfil?
								    </div>
								    <div class="modal-footer">
								    	<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
								    	<button type="button" id="btn-eliminar" class="btn btn-outline-danger">Eliminar foto actual</button>								    		
								        <button type="button" id="btn-subir" class="btn btn-outline-success">Subir otra foto</button>	
								        <input type="file" id="input-subir" name="nuevaFoto" accept="image/*" style="display:none;">
								        <input type="hidden" id="eliminarFoto" name="eliminarFoto" value="false">			    									    	
								    </div>
								</div>
							</div>
						</div>
						
            <div class="datos">
            
              <%
              	if (estado.equals(EstadoSesion.asistente)){
              		DtAsistente a = (DtAsistente) request.getAttribute("usuario");
                %>
               <p><strong>Nickname:</strong> <%= a.getNickname() %></p>                                  
              <p><strong>Email:</strong> <%= a.getEmail() %></p>
              <p><strong>Institución:</strong> <%=  (a.getInstitucion() != null) ? a.getInstitucion().getNombre() : "" %></p>
             <% }else if (estado.equals(EstadoSesion.organizador)){
            	 DtOrganizador o = (DtOrganizador) request.getAttribute("usuario");%>  
             	<p><strong>Nickname:</strong> <%= o.getNickname() %></p> 
               <p><strong>Email:</strong> <%= o.getEmail() %></p> 
              <% } %>        

                <%
                if (estado.equals(EstadoSesion.asistente)){
                	DtAsistente a = (DtAsistente) request.getAttribute("usuario");
                %>
                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Nombre:</strong></div>
                  <div class="col">
                    <input type="text" name="NuevoNombre" class="form-control form-control-sm" value="<%= a.getNombre() %>">
                  </div>
                </div>
                
                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Contraseña:</strong></div>
                  <div class="col">
                    <input type="text" name="NuevaContraseña" class="form-control form-control-sm" id="ContrA" value="">
                  </div>
                </div>


                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Apellido:</strong></div>
                  <div class="col">
                    <input type="text" name="NuevoApellido" class="form-control form-control-sm" value="<%= a.getApellido() %>">
                  </div>
                </div>

                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Fecha de Nacimiento:</strong></div>
                  <div class="col">
                    <input type="date" name="NuevaFecha" class="form-control form-control-sm" value="<%= a.getFechaNac() %>">
                  </div>
                  
                </div>
                
                <%
                  } else if (estado.equals(EstadoSesion.organizador)){
                	   DtOrganizador o = (DtOrganizador) request.getAttribute("usuario");
                %>
                
                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Nombre:</strong></div>
                  <div class="col">
                    <input type="text" name="NuevoNombre" class="form-control form-control-sm" value="<%= o.getNombre() %>">
                  </div>
                </div>

				<div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Contraseña:</strong></div>
                  <div class="col">
                    <input type="text" name="NuevaContraseña" class="form-control form-control-sm" id="ContrO" value="">
                  </div>
                </div>
                
                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Descripción:</strong></div>
                  <div class="col">
                    <textarea name="NuevaDescripcion" class="form-control form-control-sm"><%= o.getDescripcion() %></textarea>
                  </div>
                </div>

                <div class="row mb-3 align-items-center">
                  <div class="col-auto"><strong>Sitio Web:</strong></div>
                  <div class="col">
                    <input type="url" name="NuevoSitioWeb" class="form-control form-control-sm" value="<%= o.getLink() != null ? o.getLink() : "" %>">
                  </div>
                </div>
                <%
                  }
                %>

                <div class="row mb-3 mt-5 justify-content-end">
                  <div class="col-auto">
                    <button type="submit" class="btn btn-success btn-sm">Guardar cambios</button>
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

<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	<script>
	  const foto = document.getElementById("fotoUsuario");
	  const btnEliminar = document.getElementById("btn-eliminar");
	  const btnSubir = document.getElementById("btn-subir");
	  const inputSubir = document.getElementById("input-subir");
	  const inputEliminar = document.getElementById("eliminarFoto");
	  
	  const fotoAlternativa = "<%= request.getContextPath() %>/Imagenes?id=usuarioGral.jpg";
	
	  
	  const modalElement = document.getElementById("elegirImagen");
	  modalElement.addEventListener('hidden.bs.modal', () => {
		  document.body.classList.remove('modal-open');
		  const backdrops = document.querySelectorAll('.modal-backdrop');
		  backdrops.forEach(b => b.remove());
		});
	  
	  btnEliminar.addEventListener("click", () => {
	    foto.src = fotoAlternativa;
	    inputEliminar.value = "true";
	    inputSubir.value = ""; 
	    const modal = bootstrap.Modal.getInstance(document.getElementById("elegirImagen"));
	    modal.hide();
	  });
	  
	  btnSubir.addEventListener("click", () => {
		  inputSubir.click();
		});
	  
	  inputSubir.addEventListener("change", (event) => {
		  const archivo = event.target.files[0];
		  if (archivo) {
		    const lector = new FileReader();
		    lector.onload = (e) => { foto.src = e.target.result; };
		    lector.readAsDataURL(archivo);
		    inputEliminar.value = "false";
		  }
		  const modal = bootstrap.Modal.getInstance(document.getElementById("elegirImagen"));
		  modal.hide();
		});
	</script>
</body>
</html>