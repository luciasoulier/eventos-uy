package servlet;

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
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.UUID;


import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;

import servidorcentral.DtUsuario;
import servidorcentral.DtDetalleUsuario;
import servidorcentral.DtEdicion;
import servidorcentral.DtEvento;
import servidorcentral.DtInstitucion;
import cliente.ServidorCentral;
import servidorcentral.WebServices;
import servidorcentral.DTEdicionArray;
import servidorcentral.DTEventoArray;
import servidorcentral.DTInstitucionArray;
import servidorcentral.DTUsuarioArray;
import servidorcentral.DatosVacios_Exception;
import servidorcentral.EmailYNicknameYaExistentes_Exception;
import servidorcentral.EmailYaExistente_Exception;
import servidorcentral.NicknameYaExistente_Exception;
import servidorcentral.Fault_Exception;
import servidorcentral.IOException_Exception;
import servidorcentral.StringArray;

@WebServlet("/home")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,
	    maxFileSize = 1024 * 1024 * 5,
	    maxRequestSize = 1024 * 1024 * 10
)
public class Home extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Home() {
    	super();
    }
    
    /** Inicializa la sesión si no estaba creada. */
	public static void initSession(HttpServletRequest request) {
		HttpSession session = request.getSession();
		if (session.getAttribute("estado") == null) {
			session.setAttribute("estado", EstadoSesion.visitante);
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		initSession(request);
		
		WebServices port = ServidorCentral.getPort();
        
        servidorcentral.StringArray categorias = port.getCategorias();
        request.setAttribute("categorias", categorias);


        DTUsuarioArray usuariosXml = port.listarUsuarios();
        List<DtUsuario> usuarios = usuariosXml.getItem();
        request.setAttribute("usuarios", usuarios);
		
		String action = request.getParameter("action");
		String categoria = request.getParameter("categoria");
		if (action == null) {
			initSession(request);
			// Filtro por categoría.
			
			List<DtEvento> eventos;
			if (categoria != null) { 
				DTEventoArray eventosXml = port.listarEventosCategorias(categoria);
				eventos = eventosXml.getItem();
			} 
			else { 
				DTEventoArray eventosXml = port.listarEventosNoFinalizados();
				eventos = eventosXml.getItem();
			} 
			request.setAttribute("eventos", eventos);
			 
			request.getRequestDispatcher("/WEB-INF/home/Home.jsp").forward(request, response);
			 
		}
		else if ("login".equals(action)){
			request.getRequestDispatcher("WEB-INF/home/IniciarSesion.jsp").forward(request, response);
		}
		else if ("register".equals(action)) {
			DTInstitucionArray institucionesXml = port.listarInstituciones();
	        List<DtInstitucion> instituciones = institucionesXml.getItem();
			List<String> instis = new ArrayList<String>();
			for (DtInstitucion dti : instituciones) {
				instis.add(dti.getNombre());
			}
			request.setAttribute("instituciones", instis);
			request.getRequestDispatcher("WEB-INF/home/AltaUsuario.jsp").forward(request, response);
		}
		else if ("logout".equals(action)) {
			HttpSession session = request.getSession(false);
			if (session != null) {
				session.invalidate();
			}
		    response.sendRedirect(request.getContextPath() + "/home");
		    return;
		}
		else if ("darDeBajaEvento".equals(action)) {
		    String nombreEvento = request.getParameter("nombre");
		    port.darDeBajaEvento(nombreEvento); 
		    response.sendRedirect(request.getContextPath() + "/home");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		initSession(request);

		WebServices port = ServidorCentral.getPort();
        
        StringArray categoriasXml = port.getCategorias();
        request.setAttribute("categorias", categoriasXml);
		
		String action = request.getParameter("action");
		
		if ("login".equals(action)) {
			HttpSession objSesion = request.getSession();
			String usuario = request.getParameter("usuario");
			String contra = request.getParameter("contra");
			EstadoSesion nuevoEstado = EstadoSesion.asistente;
			
			// Devuelve nick, nombre e imagen, o null si el login es incorrecto.
			try {
				DtDetalleUsuario usr = port.validar(usuario, contra);
				if (port.esOrganizador(usr.getNickname())) {
					nuevoEstado = EstadoSesion.organizador;
				}
			
				objSesion.setAttribute("usuario_logueado", usr);  
				objSesion.setAttribute("estado", nuevoEstado);
				response.sendRedirect(request.getContextPath() + "/home");
			}
			catch (Fault_Exception e) {
				nuevoEstado = EstadoSesion.incorrecto;
				objSesion.setAttribute("estado", nuevoEstado);
				request.getRequestDispatcher("WEB-INF/home/IniciarSesion.jsp").forward(request, response);
			}
			
		}
		
		else if ("register".equals(action)) {
			HttpSession objSesion = request.getSession();
			String tipo = request.getParameter("tipoUsuario");
			
			DTInstitucionArray institucionesXml = port.listarInstituciones();
	        List<DtInstitucion> instituciones = institucionesXml.getItem();
			List<String> instis = new ArrayList<String>();
			for (DtInstitucion dti : instituciones) {
				instis.add(dti.getNombre());
			}
			request.setAttribute("instituciones", instis);
						
			if ("asistente".equals(tipo)) {
				String nickname = request.getParameter("nickname");
				String nombre = request.getParameter("nombre");
				String apellido =  request.getParameter("apellido");
				String contraseña = request.getParameter("contraseña");
				
				Part imagen = request.getPart("imagen");
				String imagenId;
				
				if (imagen != null && imagen.getSize() > 0) {
					String nombreImg = Paths.get(imagen.getSubmittedFileName()).getFileName().toString();
					imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
				}
				else {
					imagenId = "usuarioGral.jpg";
			    }
				
				String nacimiento = request.getParameter("nacimiento");
				String institucion = request.getParameter("institucion");
				String email = request.getParameter("email");
				
				try {
					port.altaAsistente(nickname, nombre, email, imagenId, contraseña, apellido, nacimiento, institucion);
					if (!imagenId.equals("usuarioGral.jpg")) {
						try (InputStream inputStream = imagen.getInputStream()) {
						    byte[] bytes = inputStream.readAllBytes();
						    port.setFile(imagenId, bytes);
						} catch (IOException_Exception e) {
						}
					}
					DtDetalleUsuario usr = port.validar(nickname, contraseña);
					EstadoSesion nuevoEstado = EstadoSesion.asistente;
					objSesion.setAttribute("usuario_logueado", usr);
					objSesion.setAttribute("estado", nuevoEstado);
					response.sendRedirect(request.getContextPath() + "/home");
				} catch (NicknameYaExistente_Exception | EmailYaExistente_Exception |EmailYNicknameYaExistentes_Exception ex) {
					request.setAttribute("error", ex.getMessage());
					request.getRequestDispatcher("WEB-INF/home/AltaUsuario.jsp").forward(request, response);
				} catch (DatosVacios_Exception | Fault_Exception e) { 
					// No ocurre: los datos se validan en el cliente. 
				}
			}
			else if("organizador".equals(tipo)) {
				String nickname = request.getParameter("nicknameO");
				String nombre = request.getParameter("nombreO");
				String email = request.getParameter("emailO");
				String contraseña = request.getParameter("contraseñaO");
				
				Part imagen = request.getPart("imagenO");
				String imagenId;
				
				if (imagen != null && imagen.getSize() > 0) {
					String nombreImg = Paths.get(imagen.getSubmittedFileName()).getFileName().toString();
					imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
				}
				else {
					imagenId = "usuarioGral.jpg";
			    }
				
				String descripcion = request.getParameter("descripcion");
				String link = request.getParameter("link");
				
				try {
					port.altaOrganizador(nickname, nombre, email, imagenId, contraseña, descripcion, link);
					if (!imagenId.equals("usuarioGral.jpg")) {
						try (InputStream inputStream = imagen.getInputStream()) {
						    byte[] bytes = inputStream.readAllBytes();
						    port.setFile(imagenId, bytes);
						} catch (IOException_Exception e) {
						}
					}
					DtDetalleUsuario usr = port.validar(nickname, contraseña);
					EstadoSesion nuevoEstado = EstadoSesion.organizador;
					objSesion.setAttribute("usuario_logueado", usr);
					objSesion.setAttribute("estado", nuevoEstado);
					response.sendRedirect(request.getContextPath() + "/home");
					
				}
				catch (NicknameYaExistente_Exception | EmailYaExistente_Exception | EmailYNicknameYaExistentes_Exception ex){
					request.setAttribute("error", ex.getMessage());
					request.getRequestDispatcher("WEB-INF/home/AltaUsuario.jsp").forward(request, response);
				} catch (DatosVacios_Exception | Fault_Exception e) {
					// No ocurre: los datos se validan en el cliente.
				}
			}
		}
		else if ("follow".equals(action)) {
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			String nuevoSeguido = request.getParameter("followed");
			port.seguirUsuario(usuario.getNickname(), nuevoSeguido);
			DtDetalleUsuario usuarioActualizado = (DtDetalleUsuario) port.getUsuario(usuario.getNickname());
			request.getSession().setAttribute("usuario_logueado", usuarioActualizado);
			
			response.sendRedirect(request.getContextPath() + "/home");
		}
		else if ("unfollow".equals(action)) {
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			String nuevoSeguido = request.getParameter("unfollowed");
			port.dejarSeguirUsuario(usuario.getNickname(), nuevoSeguido);
			DtDetalleUsuario usuarioActualizado = (DtDetalleUsuario) port.getUsuario(usuario.getNickname());
			request.getSession().setAttribute("usuario_logueado", usuarioActualizado);
			
			response.sendRedirect(request.getContextPath() + "/home");
		}
		else if ("search".equals(action)) {
			String texto = request.getParameter("text");
			DTEventoArray eventosXml = port.listarEventosTexto(texto);
			List<DtEvento> eventos = eventosXml.getItem();
			DTEdicionArray edicionesXml = port.listarEdicionesTexto(texto);
			List<DtEdicion> ediciones = edicionesXml.getItem();
			request.setAttribute("eventos", eventos);
			request.setAttribute("ediciones", ediciones);
			request.setAttribute("texto", texto);
			request.getRequestDispatcher("WEB-INF/home/Busqueda.jsp").forward(request, response);
		}
	}

}
