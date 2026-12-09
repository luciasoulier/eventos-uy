<%@ page import="servlet.EstadoSesion" %>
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
	
	<main class="d-flex justify-content-center align-items-start min-vh-100 pt-5">
	    <form action="home?action=login" method="POST">
	      <div class="container text-center" style="background-color: #eeeeee; max-width: 500px; padding: 50px; border-radius: 15px;">    	
	        <h1 class="h3 mb-3 fw-normal">Iniciar Sesión</h1>
	
	        <div class="form-floating mb-2">
	          <input type="text" class="form-control" name="usuario" id="floatingInput" placeholder="usuario o email"
	                 style="height: 35px; font-size: 0.95rem;" required autofocus>
	          <label for="floatingInput">Usuario o Email</label>
	        </div>
	
	        <div class="form-floating mb-2">
	          <input type="password" class="form-control" name="contra" id="floatingPassword" placeholder="Contraseña"
	                 style="height: 35px; font-size: 0.95rem;" required>
	          <label for="floatingPassword">Contraseña</label>
	        </div>
	
	        <button class="w-100 btn btn-lg mb-4" type="submit" 
	           style="height: 38px; font-size: 0.95rem; background-color: #0e3d69; color: white;">Entrar</button>  
	
	        <p class="mb-1">¿No tienes usuario aún?</p>   
	
	        <a class="w-100 btn btn-outline-dark mb-1" href="?action=register"
	                style="height: 38px; font-size: 0.95rem;">Registrarse</a>
	      </div>
	      
	      <% 
	      		EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
	      		if (estado.equals(EstadoSesion.incorrecto)) {
	      %>
	      			<div class="text-center mt-2" style="color: #ff0000; font-size: 0.95rem;">
			 		 	 * Usuario y/o contraseña incorrectos	    
			 		</div>
		  <%
		  			session.removeAttribute("estado");
	      		}
	      %>
	      
	    </form>
	  </main>
	
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>

</body>
</html>