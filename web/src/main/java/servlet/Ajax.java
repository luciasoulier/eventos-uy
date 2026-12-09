package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.ws.BindingProvider;
import servidorcentral.DtDetalleUsuario;
import cliente.ServidorCentral;
import servidorcentral.WebServices;

import java.io.IOException;
import java.nio.charset.StandardCharsets;


@WebServlet("/ajax")
public class Ajax extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Ajax() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String action = request.getParameter("action");
		
		WebServices port = ServidorCentral.getPort();
		
        if ("nick".equals(action)) {
        	String nick = (String) request.getParameter("nick");
        	boolean valido = port.nickValido(nick);
        	response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write(String.valueOf(valido));
        }
        else if ("mail".equals(action)) {
        	String mail = (String) request.getParameter("mail");
        	boolean valido = port.mailValido(mail);
        	response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write(String.valueOf(valido));
        }
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String action = request.getParameter("action");
		
		WebServices port = ServidorCentral.getPort();
		
		if ("follow".equals(action)) {
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			String nuevoSeguido = request.getParameter("followed");
			port.seguirUsuario(usuario.getNickname(), nuevoSeguido);
			DtDetalleUsuario usuarioActualizado = (DtDetalleUsuario) port.getUsuario(usuario.getNickname());
			request.getSession().setAttribute("usuario_logueado", usuarioActualizado);
			response.setStatus(HttpServletResponse.SC_OK);
		}
		else if ("unfollow".equals(action)) {
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			String nuevoSeguido = request.getParameter("unfollowed");
			port.dejarSeguirUsuario(usuario.getNickname(), nuevoSeguido);
			DtDetalleUsuario usuarioActualizado = (DtDetalleUsuario) port.getUsuario(usuario.getNickname());
			request.getSession().setAttribute("usuario_logueado", usuarioActualizado);
			response.setStatus(HttpServletResponse.SC_OK);
		}
	}

}
