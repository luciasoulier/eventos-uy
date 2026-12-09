package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;
import servidorcentral.DTEventoArray;
import servidorcentral.DtDetalleEdicion;
import servidorcentral.DtDetalleEvento;
import servidorcentral.DtDetalleUsuario;
import servidorcentral.DtAsistente;
import servidorcentral.DtEvento;
import servidorcentral.DtRegistro;
import servidorcentral.Fault_Exception;
import servidorcentral.DtEdicion;
import servidorcentral.DTEdicionArray;
import servidorcentral.UsuarioIncorrectoMovilExcepcion_Exception;
import servidorcentral.UsuarioOrganizadorMovilExcepcion_Exception;
import cliente.ServidorCentral;
import servidorcentral.WebServices;

import java.io.IOException;
import java.util.List;


@WebServlet("/movil")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,
	    maxFileSize = 1024 * 1024 * 5,
	    maxRequestSize = 1024 * 1024 * 10
)
public class Movil extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Movil() {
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

		WebServices port = ServidorCentral.getPort();
        
        String action = request.getParameter("action");
        
        if (action == null) {
			initSession(request);
			request.getRequestDispatcher("/WEB-INF/jsp/m-login.jsp").forward(request, response);
        } 
        else if ("home".equals(action)) {
        	DTEventoArray eventosXml = port.listarEventosNoFinalizados();
			List<DtEvento> eventos = eventosXml.getItem();
			request.setAttribute("eventos", eventos);
			request.getRequestDispatcher("WEB-INF/jsp/m-home.jsp").forward(request, response);
        }
        else if ("logout".equals(action)) {
        	HttpSession session = request.getSession(false);
			if (session != null) {
				session.invalidate();
			}
		    response.sendRedirect(request.getContextPath() + "/movil");
		    return;
        }
        else if ("ediciones".equals(action)) {
        	String nombreEvento = request.getParameter("evento");
        	DtDetalleEvento evento = port.detalleEvento(nombreEvento);
			List<DtEdicion> ediciones = evento.getEdicionesAprobadas();
			request.setAttribute("ediciones", ediciones);
			request.setAttribute("evento", nombreEvento);
			request.getRequestDispatcher("WEB-INF/jsp/m-ediciones.jsp").forward(request, response);
        }
        else if ("consultaEdicion".equals(action)) {
        	String nombre = request.getParameter("name");
        	DtDetalleEdicion edicion = port.detalleEdicionEvento(nombre);
        	DtRegistro registro = null;
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			try {
				registro = port.registroAsistente(usuario.getNickname(), nombre);
			}
			catch (Fault_Exception e) {
				// Sin registro: queda en null.
			}		
			request.setAttribute("registro", registro);

        	request.setAttribute("edicion", edicion);
			request.getRequestDispatcher("WEB-INF/jsp/m-consultaEdicion.jsp").forward(request, response);
        }
        else if ("registros".equals(action)) {
        	request.getRequestDispatcher("WEB-INF/jsp/m-registros.jsp").forward(request, response);
        }
        else if ("consultaRegistro".equals(action)) {
        	String nombre = request.getParameter("edicion");
        	DtDetalleEdicion edicion = (DtDetalleEdicion) port.detalleEdicionEvento(nombre);
    		DtAsistente usuario = (DtAsistente) request.getSession().getAttribute("usuario_logueado");
    		DtRegistro reg = null;
    		try {
				reg = port.registroAsistente(usuario.getNickname(), nombre);
			} catch (Fault_Exception e) {
				// No ocurre: el asistente ya está registrado.
			}
        	request.setAttribute("registro", reg);
        	request.setAttribute("edicion", edicion);
			request.getRequestDispatcher("WEB-INF/jsp/m-consultaRegistro.jsp").forward(request, response);
        }
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		WebServices port = ServidorCentral.getPort();
        
		String action = request.getParameter("action");
		
		if ("login".equals(action)) {
			HttpSession objSesion = request.getSession();
			String usuario = request.getParameter("usuario");
			String contra = request.getParameter("contra");
			
			try {
				DtAsistente usr = port.validarMovil(usuario, contra);
				objSesion.setAttribute("usuario_logueado", usr);
				response.sendRedirect(request.getContextPath() + "/movil?action=home");
			}
			catch (UsuarioOrganizadorMovilExcepcion_Exception | UsuarioIncorrectoMovilExcepcion_Exception e) {
				request.setAttribute("error", e.getMessage());
				request.setAttribute("usuario", usuario);
				request.setAttribute("contraseña", contra);
				request.getRequestDispatcher("WEB-INF/jsp/m-login.jsp").forward(request, response);
			}
		}
		else if ("confirm".equals(action)) {
			String nick = request.getParameter("nickname");
			String edicion = request.getParameter("edicion");
			port.confirmarAsistencia(nick, edicion);
			DtAsistente usuario = (DtAsistente) request.getSession().getAttribute("usuario_logueado");
			DtDetalleEdicion detalle = (DtDetalleEdicion) port.detalleEdicionEvento(edicion);		
			DtRegistro reg = null;
    		try {
				reg = port.registroAsistente(usuario.getNickname(), edicion);
			} catch (Fault_Exception e) {
				// No ocurre: el asistente ya está registrado.
			}
        	request.setAttribute("registro", reg);
			request.setAttribute("edicion", detalle);
			request.setAttribute("confirmado", true);
			request.getRequestDispatcher("WEB-INF/jsp/m-consultaRegistro.jsp").forward(request, response);

		}
	}

}
