<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<jsp:include page="/WEB-INF/template/head.jsp"/>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Alta De Institucion</title>
<style>
	.card-img-top {
    	height: 200px;
    	width: 100%;
    	object-fit: cover;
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
      overflow-x: hidden;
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
					<div class="container-fluid p-4 mr-2 me-5 rounded" style="background-color: #eeeeee; border-color: #dddddd; border-width: 2">
					<% 
					    String error = (String) request.getAttribute("error");
					    if (error != null) { 
					 %>
					     <div class="alert alert-danger" role="alert">
					       <strong>Error:</strong> <%= error %>
					     </div>
					 <% 
					    }
					 %>
					<form action="${pageContext.request.contextPath}/institucion?action=altaInstitucion" method="post" enctype="multipart/form-data">
						<h2>Nueva Institución</h2>
						<div class="mb-3 row mt-4">
							  <label class="col-sm-2 col-form-label">Nombre</label>
							  <div class="col-sm-3">
							    	<input type="text" class="form-control" id="nombreInstitucion" name="nombreInstitucion" required>
							  </div>
						</div>
						<div class="mb-3 row">
							  <label class="col-sm-2 col-form-label">Descripción</label>
							  <div class="col-sm-9">
							    	<textarea class="form-control" id="descripcion" rows="3" name="descripcion" required></textarea>
							  </div>
						</div>
						<div class="mb-3 row">
							  <label class="col-sm-2 col-form-label">Sitio web</label>
							  <div class="col-sm-3">
								  <div class="input-group">
									    <span class="input-group-text">url</span>
									    <input type="text" class="form-control" name="url" required>
								  </div>
							  </div>
						</div>
						<div class="mb-3 row">
							  <label class="col-sm-2 col-form-label">Imagen (opcional)</label>
							  <div class="col-auto">
							    	<input class="form-control" type="file" name="imagen" id="imagen" accept="image/*">
							  </div>
						</div>
						
						<div class="mb-3 row">
							  <div class="col-sm-10"></div>
							  <div class="col-auto">
							  		<button class="btn btn-primary" type="submit">Aceptar</button>
							  </div>
						</div>
					</form>
				</div>
				</div>
			</div>
		</div>
	</main>
</body>
</html>