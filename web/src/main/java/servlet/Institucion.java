package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import jakarta.xml.ws.BindingProvider;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;


import servidorcentral.DtInstitucion;
import servidorcentral.IOException_Exception;
import servidorcentral.DtDetallePatrocinio;
import servidorcentral.PatrocinioYaExistente_Exception;
import servidorcentral.RegistrosSuperan20_Exception;
import servidorcentral.StringArray;
import servidorcentral.DTInstitucionArray;
import servidorcentral.NivelPatrocinio;
import cliente.ServidorCentral;
import servidorcentral.WebServices;
import servidorcentral.NombreInstitucionYaExistente_Exception;
@WebServlet("/institucion")
@MultipartConfig 
public class Institucion extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Institucion() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Home.initSession(request);
		
		WebServices port = ServidorCentral.getPort();
        
		String action = request.getParameter("action");

		StringArray categorias = port.getCategorias();
        request.setAttribute("categorias", categorias);
		
		if("consultaPatrocinio".equals(action)) {
			String codigoPatrocinio = request.getParameter("codigo");
			String edicion = request.getParameter("name");
			DtDetallePatrocinio dtp = port.consultaPatrocinio(edicion, codigoPatrocinio);
			request.setAttribute("patrocinio",dtp);
			request.getRequestDispatcher("/WEB-INF/institucion/consultaPatrocinio.jsp").forward(request, response);
		} 
		
		else if("altaPatrocinio".equals(action)) {
			String nombreTipoRegistro = request.getParameter("nombreTipoRegistro");
			request.setAttribute("nombreTipoRegistro", nombreTipoRegistro);
			String nombreEdicion = request.getParameter("nombreEdicion");
			request.setAttribute("nombreEdicion", nombreEdicion);
			DTInstitucionArray instituciones = port.listarInstituciones();
			List<String> instis = new ArrayList<String>();
			for (DtInstitucion dti : instituciones.getItem()) {
				instis.add(dti.getNombre());
			}
			request.setAttribute("instituciones", instis);
			request.getRequestDispatcher("/WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
		} 
		
		else if("altaInstitucion".equals(action)) {
			request.getRequestDispatcher("/WEB-INF/institucion/altaInstitucion.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Home.initSession(request);
		
		WebServices port = ServidorCentral.getPort();
        
		String action = request.getParameter("action");

		StringArray categorias = port.getCategorias();
        request.setAttribute("categorias", categorias);
		
		
		if("altaInstitucion".equals(action)) {
			String nombre = request.getParameter("nombreInstitucion");
			String desc = request.getParameter("descripcion");
			String url = request.getParameter("url");
			
			Part imagen = request.getPart("imagen");
			String imagenId;
			
			if (imagen != null && imagen.getSize() > 0) {
				String nombreImg = Paths.get(imagen.getSubmittedFileName()).getFileName().toString();
				imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
			}
			else {
				imagenId = "institucionGral.jpg";
		    }
			
			try {
				port.altaInstitucion(nombre, desc, url, imagenId);
				if (!imagenId.equals("institucionGral.jpg")) {
					try (InputStream inputStream = imagen.getInputStream()) {
					    byte[] bytes = inputStream.readAllBytes();
					    port.setFile(imagenId, bytes);
					} catch (IOException_Exception e) {
					}
				}
				response.sendRedirect(request.getContextPath() + "/home");
				return;
			} catch (NombreInstitucionYaExistente_Exception e) {
				request.setAttribute("categorias", categorias);
				request.setAttribute("error", e.getMessage());
				request.getRequestDispatcher("/WEB-INF/institucion/altaInstitucion.jsp").forward(request, response);
				return;
			}
		}
		else if("altaPatrocinio".equals(action)) {
			DTInstitucionArray instituciones = port.listarInstituciones();
			List<String> instis = new ArrayList<>();
			for (DtInstitucion dti : instituciones.getItem()) {
			    instis.add(dti.getNombre());
			}
			request.setAttribute("instituciones", instis);

			String nombreTipoRegistro = request.getParameter("nombreTipoRegistro");
			String nombreEdicion = request.getParameter("nombreEdicion");
			String codigoPatrocinio = request.getParameter("codigoPatrocinio");
			String institucionPatrocinio = request.getParameter("institucionPatrocinio");
			String nivel = request.getParameter("nivelPatrocinio");
			NivelPatrocinio nivelPatrocinio = NivelPatrocinio.valueOf(nivel.toUpperCase());
			float aportePatrocinio = Float.parseFloat(request.getParameter("aportePatrocinio"));
			int cuposPatrocinio = Integer.parseInt(request.getParameter("cuposPatrocinio"));
			
			// Conserva los datos ingresados para no volver a escribirlos.
			request.setAttribute("nombreEdicion", nombreEdicion);
			request.setAttribute("nombreTipoRegistro", nombreTipoRegistro);
			request.setAttribute("codigoPatrocinio", codigoPatrocinio);
			request.setAttribute("institucionPatrocinio", institucionPatrocinio);
			request.setAttribute("nivelPatrocinio", nivel);
			request.setAttribute("aportePatrocinio", aportePatrocinio);
			request.setAttribute("cuposPatrocinio", cuposPatrocinio);
			
			if (aportePatrocinio <= 0) {
				request.setAttribute("errorMsgAporte", "El aporte debe ser mayor a 0.");
				request.setAttribute("errorAporte", true);
			    request.getRequestDispatcher("WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
			    return;
			}
			else if (cuposPatrocinio <= 0) {
				request.setAttribute("errorMsgCupos", "La cantidad de cupos debe ser mayor a 0.");
				request.setAttribute("errorCupos", true);
			    request.getRequestDispatcher("WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
			    return;
			}
			
			try {
				port.altaPatrocinio(nombreEdicion, institucionPatrocinio, nivelPatrocinio, aportePatrocinio, nombreTipoRegistro, cuposPatrocinio, codigoPatrocinio, LocalDate.now().toString());
				request.setAttribute("exito", true);
				request.getRequestDispatcher("WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
			}
			catch(RegistrosSuperan20_Exception excepcion) {
				request.setAttribute("errorMsgCupos", excepcion.getMessage());
				request.setAttribute("errorCupos20", true);
			    request.getRequestDispatcher("WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
			    return;
			}
			catch (PatrocinioYaExistente_Exception excepcion) {
				request.setAttribute("errorMsgExiste", excepcion.getMessage());
				request.setAttribute("errorExiste", true);
			    request.getRequestDispatcher("WEB-INF/institucion/altaPatrocinio.jsp").forward(request, response);
			    return;
			}
		}
	}

}

