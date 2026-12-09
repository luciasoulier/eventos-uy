<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="servidorcentral.DtUsuario" %>
<%@page import="servidorcentral.DtDetalleUsuario" %>
<%@page import="java.util.List" %>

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
				<%
					boolean seguidos = (boolean) request.getAttribute("lista");
					DtDetalleUsuario usuarioLogueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
					String usuario = (String) request.getAttribute("usuario");
					if (seguidos) {
				%>
				<h2>Seguidos de <%=usuario%></h2>
				<%
					} else {
				%>
				<h2>Seguidores de <%=usuario %></h2>
				<%
					}
					List<DtUsuario> lista = (List<DtUsuario>) request.getAttribute("mapa");
					if (lista.isEmpty()) {
				%>
						<p><%=usuario %> no tiene <%=seguidos ? "seguidos" : "seguidores" %> aún.</p>
				<%
					}
				%>
				<table class="table table-striped table-hover">
				  <tbody>
				  <%
				  	for (DtUsuario u : lista) {
				  %>
				    <tr>
				      <td class="col-3">
				      <img src="<%= request.getContextPath() %>/Imagenes?id=<%=u.getImagen() %>" class="rounded-circle me-2" width="30" height="30">
				      	<a href="<%= request.getContextPath() %>/usuario?action=consultaUsuario&user=<%=u.getNickname() %>"><%=u.getNickname() %></a>
				      </td>
				      <td><%=u.getNombre() %></td>
				      <td class="text-end">
				      <%
									    if (usuarioLogueado != null) {
				      						boolean sigue = false;
						 					for (DtUsuario dtu : usuarioLogueado.getSeguido()) {
						 						sigue = sigue || dtu.getNickname().equals(u.getNickname());
						 					}
						 					if (sigue) {						
						 			%>
						 					<button onclick="unfollow(this, '<%=u.getNickname() %>')" class="btn btn-secondary btn-sm" style="width: 15ch">Dejar de seguir</button>
						 			<%
						 					}
						 					else if (!u.getNickname().equals(usuarioLogueado.getNickname())) {
						 			%>
						 					<button onclick="follow(this, '<%=u.getNickname() %>')" class="btn btn-primary btn-sm" style="width: 15ch">Seguir</button>
								 	<%			
						 						
						 					}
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