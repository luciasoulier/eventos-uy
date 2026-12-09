<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <jsp:include page="/WEB-INF/template/head.jsp"/>
  <title>Inicio de Sesión</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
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
	</style>
</head>
<body>
	<div class="container-fluid text-white pt-2 pb-2" style="background-color: #0e3d69;">
	    <div class="row align-items-center">	
	      <h1><a href="${pageContext.request.contextPath}/home" class="text-reset text-decoration-none">eventos.uy</a></h1>
	    </div>
	  </div>
	
	<main class="d-flex justify-content-center align-items-start min-vh-100 pt-5 pb-5">
	  <form action="home?action=register" method="POST" id="formPerfil" enctype="multipart/form-data">
	    <div class="container p-4" style="background-color: #eeeeee; min-width: 450px; max-width: 450px; border-radius: 15px;">
	      <h1 class="h3 mb-3 fw-normal text-center">Registrarse</h1>
	
	      <h6 class="text-center">Tipo de usuario:</h6>
	      <ul class="list-group mb-3">
	        <li class="list-group-item">
	          <input class="form-check-input me-1" type="radio" name="tipoUsuario" value="asistente" id="asistente" required>
	          <label class="form-check-label" for="asistente">Asistente</label>
	        </li>
	        <li class="list-group-item">
	          <input class="form-check-input me-1" type="radio" name="tipoUsuario" value="organizador" id="organizador" required>
	          <label class="form-check-label" for="organizador">Organizador</label>
	        </li>
	      </ul>
	
	      <div id="formAsistente" style="display:none;">
	        <div class="form-floating mb-2">
	          <input type="text" onkeyup="validarNick(this, this.value)" class="form-control" name="nickname" id="usuarioAsistente" placeholder="Usuario">
	          <label for="usuarioAsistente">Usuario</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="text" class="form-control" name="nombre" id="nombreAsistente" placeholder="Nombre">
	          <label for="nombreAsistente">Nombre</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="text" class="form-control" name="apellido" id="apellidoAsistente" placeholder="Apellido">
	          <label for="apellidoAsistente">Apellido</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="email" onkeyup="validarMail(this, this.value)" class="form-control" name="email" id="correoAsistente" placeholder="Correo">
	          <label for="correoAsistente">Correo</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="password" class="form-control" name="contraseña" id="passAsistente" placeholder="Contraseña">
	          <label for="passAsistente">Contraseña</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="password" class="form-control" id="confirmPassAsistente" placeholder="Confirmar Contraseña">
	          <label for="confirmPassAsistente">Confirmar Contraseña</label>
	        </div>
	        <div class="mb-3">
	          <label for="imagenAsistente" class="form-label">Imagen (opcional)</label>
	          <input class="form-control" name="imagen" type="file" id="imagenAsistente" accept="image/*">
	        </div>
	        <div class="form-floating mb-2">
	          <input type="date" class="form-control" name="nacimiento" id="fechaNacimiento" placeholder="Fecha de Nacimiento">
	          <label for="fechaNacimiento">Fecha de Nacimiento</label>
	        </div>
	        <label class="form-label">Institucion</label>
			<select class="form-select" name="institucion" aria-label="Default select example">
			  <option selected value="">Ninguna</option>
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
	
	      <div id="formOrganizador" style="display:none;">
	      <div class="form-floating mb-2">
	          <input type="text" onkeyup="validarNick(this, this.value)" class="form-control" name="nicknameO" id="usuarioOrganizador" placeholder="Usuario">
	          <label for="usuarioOrganizador">Usuario</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="text" class="form-control" name="nombreO" id="nombreOrganizador" placeholder="Nombre">
	          <label for="nombreOrganizador">Nombre</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="text" onkeyup="validarMail(this, this.value)" class="form-control" name="emailO" id="correoOrganizador" placeholder="Correo">
	          <label for="correoOrganizador">Correo</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="password" class="form-control" name="contraseñaO" id="passOrganizador" placeholder="Contraseña">
	          <label for="passOrganizador">Contraseña</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="password" class="form-control" id="confirmPassOrganizador" placeholder="Confirmar Contraseña">
	          <label for="confirmPassOrganizador">Confirmar Contraseña</label>
	        </div>
	        <div class="mb-3">
	          <label for="imagenOrganizador" class="form-label">Imagen (opcional)</label>
	          <input class="form-control" name="imagenO" type="file" id="imagenOrganizador" accept="image/*">
	        </div>
	        <div class="form-floating mb-2">
	          <input type="text" class="form-control" name="descripcion" id="descripcion" placeholder="Descripción">
	          <label for="descripcion">Descripción</label>
	        </div>
	        <div class="form-floating mb-2">
	          <input type="url" class="form-control" name="link" id="web" placeholder="Sitio Web">
	          <label for="web">Sitio Web (opcional)</label>
	        </div>
	      </div>
	      
	      <input type="hidden" id="tipoUsuario" value="">
	
	      <button class="w-100 btn btn-lg mt-3 mb-4" type="submit" style="background-color: #0e3d69; color: white;">Registrarte</button>
	      
	      <p class="mb-1 mt-3 text-center">¿Ya tienes usuario?</p>   
	
	       <a class="w-100 btn btn-outline-dark mb-4" href="?action=login"
	                style="height: 38px; font-size: 0.95rem;">Iniciar Sesión</a>
	     </div>
	      
	      <% 
	      		String error = (String) request.getAttribute("error");
	      		if (error != null) {
	      %>
	      			<div class="text-center mt-2" style="color: #ff0000; font-size: 0.95rem;">
			 		 	 * <%= error %>	    
			 		</div>
		  <%
	      		}
	      %>
	    </form>
	  </main>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
	<script>
  const asistenteRadio = document.getElementById("asistente");
  const organizadorRadio = document.getElementById("organizador");
  const formAsistente = document.getElementById("formAsistente");
  const formOrganizador = document.getElementById("formOrganizador");
  const tipoUsuarioInput = document.getElementById("tipoUsuario");

  // Mostrar / ocultar formularios según el tipo seleccionado
  asistenteRadio.addEventListener("change", () => {
    formAsistente.style.display = "block";
    formOrganizador.style.display = "none";
    tipoUsuarioInput.value = "asistente";

    formAsistente.querySelectorAll("input, select").forEach(el => el.disabled = false);
    formOrganizador.querySelectorAll("input, select").forEach(el => {
      el.disabled = true;
      el.removeAttribute("required");
    });
  });

  organizadorRadio.addEventListener("change", () => {
    formOrganizador.style.display = "block";
    formAsistente.style.display = "none";
    tipoUsuarioInput.value = "organizador";

    formOrganizador.querySelectorAll("input, select").forEach(el => el.disabled = false);
    formAsistente.querySelectorAll("input, select").forEach(el => {
      el.disabled = true;
      el.removeAttribute("required");
    });
  });

  document.getElementById('formPerfil').addEventListener('submit', function(e) {
    const tipo = tipoUsuarioInput.value;

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (tipo === "asistente") {
    	const nombre = document.getElementById('nombreAsistente').value.trim();
    	const apellido = document.getElementById('apellidoAsistente').value.trim();
    	const email = document.getElementById('correoAsistente').value.trim();
   		const password = document.getElementById('passAsistente').value;
    	const repetir = document.getElementById('confirmPassAsistente').value;
    	const fecha = document.getElementById('fechaNacimiento').value;

    	if (!nombre || !apellido || !email || !password || !repetir || !fecha) {
    	  e.preventDefault();
    	  alert("Por favor, complete todos los campos obligatorios.");
    	  return;
    	}

    	if (!emailRegex.test(email)) {
    	  e.preventDefault();
    	  alert("Por favor, ingrese un correo válido (ejemplo@dominio.com).");
    	  return;
    	}

    	if (password !== repetir) {
    	  e.preventDefault();
    	  alert("Las contraseñas no coinciden.");
    	  return;
    	}

    	const fechaNacimiento = new Date(fecha);
    	const hoy = new Date();
    	hoy.setHours(0, 0, 0, 0);

    	if (fechaNacimiento >= hoy) {
    	  e.preventDefault();
    	  alert("La fecha de nacimiento debe ser anterior a la fecha actual.");
    	  return;
    	}
    }

    else if (tipo === "organizador") {
      const nombre = document.getElementById('nombreOrganizador').value.trim();
      const email = document.getElementById('correoOrganizador').value.trim();
      const password = document.getElementById('passOrganizador').value;
      const repetir = document.getElementById('confirmPassOrganizador').value;
      const descripcion = document.getElementById('descripcion').value.trim();

      if (!nombre || !email || !password || !repetir || !descripcion) {
        e.preventDefault();
        alert("Por favor, complete todos los campos obligatorios.");
        return;
      }

      if (!emailRegex.test(email)) {
        e.preventDefault();
        alert("Por favor, ingrese un correo válido (ejemplo@dominio.com).");
        return;
      }

      if (password !== repetir) {
        e.preventDefault();
        alert("Las contraseñas no coinciden.");
        return;
      }
    }

    else {
      e.preventDefault();
      alert("Debe seleccionar si es asistente u organizador antes de continuar.");
      return;
    }
  });
  
  
  function validarNick(input, nickname) {
		const xhttp = new XMLHttpRequest();
		xhttp.onreadystatechange = function() {
			if (this.readyState === 4 && this.status === 200) {
				var respuesta = xhttp.responseText.trim();
				
				if (respuesta === "true") {
					input.classList.remove("is-invalid");
				} else {
					input.classList.add("is-invalid");
				}
			}
		}
		
		xhttp.open("GET", "<%= request.getContextPath() %>/ajax?action=nick&nick=" + nickname, true);
		xhttp.send();
	}
	  function validarMail(input, mail) {
			const xhttp = new XMLHttpRequest();
			xhttp.onreadystatechange = function() {
				if (this.readyState === 4 && this.status === 200) {
					var respuesta = xhttp.responseText.trim();
					
					if (respuesta === "true") {
						input.classList.remove("is-invalid");
					} else {
						input.classList.add("is-invalid");
					}
				}
			}
			
			xhttp.open("GET", "<%= request.getContextPath() %>/ajax?action=mail&mail=" + mail, true);
			xhttp.send();
		}
</script>


</body>
</html>