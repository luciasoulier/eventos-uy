<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtDetalleEdicion" %>
<%@page import="servidorcentral.DtUsuario" %>
<%@page import="servidorcentral.DtRegistro, servidorcentral.DtDetalleUsuario" %>
<%@page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<jsp:include page="/WEB-INF/template/head.jsp"/>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Registros</title>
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
	  <div class="row ps-1 pe-0 pt-3 pb-3" style="background-color: white">
		<div class="row mt-2">
			<jsp:include page="/WEB-INF/template/costado.jsp"/>
			
			<div class="col-9">
				<h2>Registros</h2>
				<%
					DtDetalleEdicion edicion = (DtDetalleEdicion) request.getAttribute("edicion");
					List<DtRegistro> registros = edicion.getRegistros();
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
					DtDetalleUsuario usuarioLogueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
				%>
				<table class="table table-striped table-hover">
				  <thead>
				    <tr>
				      <th scope="col">Usuario</th>
				      <th scope="col">Tipo de Registro</th>
				      <th scope="col">Fecha de compra</th>
				      <th scope="col">Precio abonado</th>
				      <th scope="col">Asistencia</th>
				      <th></th>
				    </tr>
				  </thead>
				  <tbody>
				  <%
				  	for (DtRegistro r : registros) {
				  %>
				    <tr>
				      <td>
				      <img src="<%= request.getContextPath() %>/Imagenes?id=<%= r.getAsistente().getImagen() %>" class="rounded-circle me-2" width="30" height="30">
				      	<a href="<%= request.getContextPath() %>/usuario?action=consultaUsuario&user=<%=r.getAsistente().getNickname() %>"><%=r.getAsistente().getNickname() %></a>
				      </td>
				      <td><%=r.getTipo() %></td>
				      <td><%=LocalDate.parse(r.getFecha()).format(formatter) %></td>
				      <td>$<%=(int) r.getCosto() %></td>
				      <td><% if(r.isAsistio()) %>Confirmada <%else %>-</td>
				      <td class="text-end">
				      <%
				      List<DtUsuario> seguidos = usuarioLogueado.getSeguido();	
				      	boolean sigue = false;
					 		for (DtUsuario dtu : seguidos) {
					 			sigue = sigue || dtu.getNickname() == r.getAsistente().getNickname();
					 		}
					 		if (sigue) {
						 			%>
						 					<button onclick="unfollow(this, '<%=r.getAsistente().getNickname() %>')" class="btn btn-secondary btn-sm" style="width: 15ch">Dejar de seguir</button>
						 			<%
				      						} else {
						 			%>
						 					<button onclick="follow(this, '<%=r.getAsistente().getNickname() %>')" class="btn btn-primary btn-sm" style="width: 15ch">Seguir</button>
								 	<%			
						 						
						 					}
				      %>
				      </td>
				    </tr>
				  <%
				  	}
				  %>
				  </tbody>
				</table>
			
			</div>
		  </div>
		</div>
	</main>
	<jsp:include page="/WEB-INF/template/footer.jsp"></jsp:include>
</body>
<script>
	function follow(button, nickname) {
		const xhttp = new XMLHttpRequest();
		xhttp.onreadystatechange = function() {
			if (this.readyState === 4 && this.status === 200) {
				button.textContent = "Dejar de seguir";
				button.classList.remove("btn-primary");
				button.classList.add("btn-secondary");
				button.onclick = function() { unfollow(button, nickname); };
			}
		}
		
		xhttp.open("POST", "<%= request.getContextPath() %>/ajax", true);
		xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
		xhttp.send("action=follow&followed=" + nickname);
	}
	
	function unfollow(button, nickname) {
		const xhttp = new XMLHttpRequest();
		xhttp.onreadystatechange = function() {
			if (this.readyState === 4 && this.status === 200) {
				button.textContent = "Seguir";
				button.classList.remove("btn-secondary");
				button.classList.add("btn-primary");
				button.onclick = function() { follow(button, nickname); };
			}
		}
		
		xhttp.open("POST", "<%= request.getContextPath() %>/ajax", true);
		xhttp.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
		xhttp.send("action=unfollow&unfollowed=" + nickname);
	}
</script>
</html>