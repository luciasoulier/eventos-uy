package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import jakarta.xml.ws.BindingProvider;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.UUID;


import servidorcentral.DtDetalleUsuario;
import servidorcentral.DtAsistente;
import servidorcentral.DtOrganizador;
import servidorcentral.DtUsuario;
import servidorcentral.IOException_Exception;
import cliente.ServidorCentral;
import servidorcentral.WebServices;
import servidorcentral.StringArray;

@WebServlet("/usuario")
@MultipartConfig 
public class Usuario extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Usuario() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		Home.initSession(request);
    	
		String action = request.getParameter("action");
		
		WebServices port = ServidorCentral.getPort();
        
        StringArray categoriasXml = port.getCategorias();
        request.setAttribute("categorias", categoriasXml);

        if ("editarPerfil".equals(action)) {       
        	HttpSession session = request.getSession();
            DtDetalleUsuario u = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
            String nickname = u.getNickname();          
            
            boolean esOrganizador = port.esOrganizador(nickname);

            DtOrganizador o = null;
            DtAsistente a = null;
            if (esOrganizador) {
                o = port.obtenerDTOrganizador(nickname);
                request.setAttribute("usuario", o);
            } else {
                a = port.obtenerDTAsistente(nickname);
                request.setAttribute("usuario", a);
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/usuario/modificarUsuario.jsp");
            dispatcher.forward(request, response);
        }
        else if("consultaUsuario".equals(action)) {
        	String nick = (String) request.getParameter("user");
        	if (port.esOrganizador(nick)) {
				DtOrganizador org = port.obtenerDTOrganizador(nick);
				request.setAttribute("usuario", org);
				request.setAttribute("tipo", EstadoSesion.organizador);
			} else {
				DtAsistente asi = port.obtenerDTAsistente(nick);
				request.setAttribute("usuario", asi);
				request.setAttribute("tipo", EstadoSesion.asistente);
			}
        	
        	request.getRequestDispatcher("WEB-INF/usuario/consultaUsuario.jsp").forward(request, response);
		}
        else if("seguidores".equals(action)) {
        	String nick = (String) request.getParameter("user");
        	if (port.esOrganizador(nick)) {
				DtOrganizador org = port.obtenerDTOrganizador(nick);
				request.setAttribute("usuario", nick);
				request.setAttribute("mapa", org.getSeguidor());
			} else {
				DtAsistente asi = port.obtenerDTAsistente(nick);
				request.setAttribute("usuario", nick);
				request.setAttribute("mapa", asi.getSeguidor());
			}
        	
        	request.setAttribute("lista", false);
        	request.getRequestDispatcher("WEB-INF/usuario/ListaUsuarios.jsp").forward(request, response);
        }
        else if("seguidos".equals(action)) {
        	String nick = (String) request.getParameter("user");
        	if (port.esOrganizador(nick)) {
				DtOrganizador org = port.obtenerDTOrganizador(nick);
				request.setAttribute("usuario", nick);
				request.setAttribute("mapa", org.getSeguido());
			} else {
				DtAsistente asi = port.obtenerDTAsistente(nick);
				request.setAttribute("usuario", nick);
				request.setAttribute("mapa", asi.getSeguido());
			}
        	
        	request.setAttribute("lista", true);
        	request.getRequestDispatcher("WEB-INF/usuario/ListaUsuarios.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		Home.initSession(request);

        HttpSession session = request.getSession();
        EstadoSesion estado = (EstadoSesion) session.getAttribute("estado");
        DtDetalleUsuario usuarioLogueado = (DtDetalleUsuario) session.getAttribute("usuario_logueado");

        if (usuarioLogueado == null || estado == EstadoSesion.visitante) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        WebServices port = ServidorCentral.getPort();
        
        String nickname = usuarioLogueado.getNickname();
        String action = request.getParameter("action");
        
        
        if ("modificarPerfil".equals(action)) {
        	String imagenId = null;
        	String eliminarFoto = request.getParameter("eliminarFoto");
        	Part nuevaFoto = request.getPart("nuevaFoto");			
        	if ("true".equals(eliminarFoto)) {
        		imagenId = "usuarioGral.jpg";    			
        		port.cambiarImagen(nickname, imagenId);
        	} else if(nuevaFoto != null && nuevaFoto.getSize() > 0) {
        		if (nuevaFoto != null && nuevaFoto.getSize() > 0) {
					String nombreImg = Paths.get(nuevaFoto.getSubmittedFileName()).getFileName().toString();
					imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
				}
				else {
					imagenId = "usuarioGral.jpg";
			    }
    			port.cambiarImagen(nickname, imagenId);
    			if (!imagenId.equals("usuarioGral.jpg")) {
					try (InputStream inputStream = nuevaFoto.getInputStream()) {
					    byte[] bytes = inputStream.readAllBytes();
					    port.setFile(imagenId, bytes);
					} catch (IOException_Exception e) {
					}
				}
        	}
        	
        	
	        if (estado == EstadoSesion.asistente) {
	            String nombre = request.getParameter("NuevoNombre");
	            String apellido = request.getParameter("NuevoApellido");
	            String fechaNac = request.getParameter("NuevaFecha");
	            String contr = request.getParameter("NuevaContraseña");
			    
	            port.modificarAsistente(nickname, nombre, apellido, fechaNac, contr);
	
	            DtDetalleUsuario actualizado = port.getUsuario(nickname);
	            session.setAttribute("usuario_logueado", actualizado);
	            request.setAttribute("usuario", actualizado);
	        }
	
	        else if (estado == EstadoSesion.organizador) {
	            String nombre = request.getParameter("NuevoNombre");
	            String descripcion = request.getParameter("NuevaDescripcion");
	            String sitioWeb = request.getParameter("NuevoSitioWeb");
	            String contr = request.getParameter("NuevaContraseña");
	            contr = (contr.isEmpty()) ? "": contr;
	
	            port.modificarOrganizador(nickname, nombre, descripcion, sitioWeb, contr);
	
	            DtDetalleUsuario actualizado = port.getUsuario(nickname);
	            session.setAttribute("usuario_logueado", actualizado);
	            request.setAttribute("usuario", actualizado);
	        }
	
	        response.sendRedirect(request.getContextPath() + "/usuario?action=consultaUsuario&user=" + nickname);
	        return;
	    }
    }
}
