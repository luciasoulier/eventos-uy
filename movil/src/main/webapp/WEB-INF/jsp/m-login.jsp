<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Inicio de Sesión</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

  <style>
    body {
      background-color: #0e3d69;
    }
    .btn-registrarse {
	  background-color: rgba(14, 61, 105, 1);
	  border: none;
	  color: white;
	}
	
	.btn-registrarse:hover {
	  background-color: rgba(14, 61, 105, 0.8);
	  color: #ffffff;
	}
	  html, body {
    height: 100%;
    margin: 0;
	}
	
	.page-wrapper {
	    min-height: 100%;
	    display: flex;
	    flex-direction: column;
	}
	
	.content {
	    flex: 1;
	}
  </style>

</head>
<div class="page-wrapper">
<div class="content">
<body>
<div class="d-flex flex-column min-vh-100">
  <main class="flex-grow-1 d-flex flex-column justify-content-center align-items-center p-3">
    <div class="app-title text-white mb-3" style="font-size: 1.8rem; font-weight: bold;">eventos.uy</div>
    <div class="container">
      <div class="row justify-content-center">
        <div class="col-11 col-sm-9 col-md-10 col-lg-9">
          <div class="login-card bg-white rounded-4 shadow p-4 p-md-5">
            <h4 class="text-center mb-4">Iniciar Sesión</h4>
            <form action="<%=request.getContextPath()%>/movil?action=login" method="POST">
              <div class="form-floating mb-3">
                <input type="text" class="form-control" name="usuario" id="floatingInput" placeholder="Usuario o Email" value="<%= request.getAttribute("usuario") != null ? request.getAttribute("usuario") : "" %>" required autofocus>
                <label for="floatingInput">Usuario o Email</label>
              </div>
              <div class="form-floating mb-3">
                <input type="password" class="form-control" name="contra" id="floatingPassword" placeholder="Contraseña" value="<%= request.getAttribute("contraseña") != null ? request.getAttribute("contraseña") : "" %>" required>
                <label for="floatingPassword">Contraseña</label>
              </div>
              <button class="w-100 btn btn-registrarse mb-2" type="submit">Entrar</button>
            </form>
            <% if (request.getAttribute("error") != null) { %>
              <div class="alert alert-danger mt-3 text-center p-2" style="font-size: 1rem;">
                <%= request.getAttribute("error") %>
              </div>
            <% } %>
          </div>
        </div>
      </div>
    </div>
  </main>  
  <jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</div>
</body>
</div>
</div>
</html>
