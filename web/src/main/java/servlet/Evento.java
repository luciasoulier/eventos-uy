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

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.time.LocalDate;
import java.util.UUID;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import servidorcentral.DtAsistente;
import servidorcentral.DtDetalleEdicion;
import servidorcentral.DtDetalleEvento;
import servidorcentral.DtDetalleUsuario;
import servidorcentral.DtRegistro;
import servidorcentral.AsistenteYaRegistrado_Exception;
import servidorcentral.CodigoInvalido_Exception;
import servidorcentral.EdicionYaExistente_Exception;
import servidorcentral.EventoYaExistente_Exception;
import servidorcentral.Fault_Exception;
import servidorcentral.IOException_Exception;
import servidorcentral.NombreTipoRegYaExistente_Exception;
import cliente.ServidorCentral;
import servidorcentral.WebServices;
import servidorcentral.NoMasCuposPatrocinio_Exception;
import servidorcentral.NoMasCupos_Exception;
import servidorcentral.StringArray;


@WebServlet("/evento")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,
	    maxFileSize = 1024 * 1024 * 5,
	    maxRequestSize = 1024 * 1024 * 10
)
public class Evento extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Evento() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Home.initSession(request);
		String action = request.getParameter("action");
		
		WebServices port = ServidorCentral.getPort();
        
        servidorcentral.StringArray categorias = port.getCategorias();
        request.setAttribute("categorias", categorias);

		
		if ("altaEvento".equals(action)) {
			request.getRequestDispatcher("WEB-INF/evento/altaEvento.jsp").forward(request, response);
		}
		else if ("altaEdicion".equals(action)) {
			String nombreEvento = request.getParameter("nombreEvento");
			request.setAttribute("nombreEvento", nombreEvento);
			request.getRequestDispatcher("WEB-INF/evento/altaEdicion.jsp").forward(request, response);
		}
		else if ("altaTipoRegistro".equals(action)) {
			String nombreEdicion = request.getParameter("nombreEdicion");
			request.setAttribute("nombreEdicion", nombreEdicion);
			request.getRequestDispatcher("WEB-INF/evento/AltaTipoRegistro.jsp").forward(request, response);
		}
		else if ("consultaEvento".equals(action)) {
			String nombre = request.getParameter("name");
			port.incrementarVisitaEvento(nombre);
			DtDetalleEvento evento = port.detalleEvento(nombre);
			request.setAttribute("evento", evento);
			request.getRequestDispatcher("WEB-INF/evento/ConsultaEvento.jsp").forward(request, response);
		}
		else if ("consultaEdicion".equals(action)) {
			String nombre = request.getParameter("name");
			DtDetalleEdicion edicion = port.detalleEdicionEvento(nombre);
			DtRegistro registro = null;
			if (request.getSession().getAttribute("estado").equals(EstadoSesion.asistente)) {
				DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
				try {
					registro = port.registroAsistente(usuario.getNickname(), nombre);
				}
				catch (Fault_Exception e) {
					// Sin registro: queda en null.
				}
			}
			
			request.setAttribute("registro", registro);
			request.setAttribute("edicion", edicion);
			request.getRequestDispatcher("WEB-INF/evento/ConsultaEdicion.jsp").forward(request, response);
		}
		else if ("registros".equals(action)) {
			String nombre = request.getParameter("edicion");
			DtDetalleEdicion edicion = port.detalleEdicionEvento(nombre);
			request.setAttribute("edicion", edicion);
			request.getRequestDispatcher("WEB-INF/evento/ListaRegistros.jsp").forward(request, response);
		}
		else if ("pdf".equals(action)) {
			
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			DtAsistente asistente = port.obtenerDTAsistente(usuario.getNickname());
			String nombreEdicion = request.getParameter("edicion");
			DtDetalleEdicion edicion = port.detalleEdicionEvento(nombreEdicion);
			
			 // Constancia en PDF.
	        response.setContentType("application/pdf");
	        response.setHeader("Content-Disposition", "attachment; filename=reporte.pdf");

	        PdfWriter writer = new PdfWriter(response.getOutputStream());
	        PdfDocument pdf = new PdfDocument(writer);
	        Document document = new Document(pdf);

	        document.add(new Paragraph("Constancia de Asistencia"));
	        document.add(new Paragraph("Usuario: " + asistente.getNombre() + " " + asistente.getApellido()));
	        document.add(new Paragraph("Evento: " + edicion.getEvento().getNombre()));
	        document.add(new Paragraph("Edición: " + nombreEdicion));
	        document.add(new Paragraph("Ciudad: " + edicion.getCiudad()));
	        document.add(new Paragraph("Fecha de inicio: " + edicion.getFechaIni()));
	        document.add(new Paragraph("Fecha de inicio: " + edicion.getFechaFin()));

	        document.close();
	    }
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Home.initSession(request);
		
		String action = request.getParameter("action");
		
		WebServices port = ServidorCentral.getPort();
        
        StringArray categoriasXml = port.getCategorias();
        request.setAttribute("categorias", categoriasXml);
		
		// Dar de alta un evento.
		if ("altaEvento".equals(action)) {
			
			// Categorías seleccionadas.
			String[] categsSeleccionadas = request.getParameterValues("categoriasSeleccionadas");
			StringArray categoriasSeleccionadas = new StringArray();
			if (categsSeleccionadas != null) {
			    for (String c : categsSeleccionadas) {
			        categoriasSeleccionadas.getItem().add(c);
			    }
			}
			request.setAttribute("categoriasSeleccionadas", categoriasSeleccionadas);
			
			// Debe haber al menos una categoría.
			if (categoriasSeleccionadas.getItem().isEmpty()) {
				request.setAttribute("error", "Debe seleccionar al menos una categoría.");
				
				// Conserva los datos ingresados para no volver a escribirlos.
			    request.setAttribute("nombreEvento", request.getParameter("nombreEvento"));
			    request.setAttribute("siglaEvento", request.getParameter("siglaEvento"));
			    request.setAttribute("descripcionEvento", request.getParameter("descripcionEvento"));
			    
			    request.getRequestDispatcher("WEB-INF/evento/altaEvento.jsp").forward(request, response);
			}
			else {
				String nombre = request.getParameter("nombreEvento");
				String desc = request.getParameter("descripcionEvento");
				String sigla = request.getParameter("siglaEvento");
				String fecha = LocalDate.now().toString();
				
				Part imagen = request.getPart("imagen");
				String imagenId;
				
				if (imagen != null && imagen.getSize() > 0) {
					String nombreImg = Paths.get(imagen.getSubmittedFileName()).getFileName().toString();
					imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
				}
				else {
					imagenId = "registroGral.png";
			    }
				
				try {
					port.altaEvento(nombre, desc, imagenId, fecha, sigla, categoriasSeleccionadas);
					if (!imagenId.equals("registroGral.png")) {
						try (InputStream inputStream = imagen.getInputStream()) {
						    byte[] bytes = inputStream.readAllBytes();
						    port.setFile(imagenId, bytes);
						} catch (IOException_Exception e) {
						}
					}
					request.setAttribute("nombreEvento", nombre);
					request.setAttribute("exito", true);
					request.getRequestDispatcher("WEB-INF/evento/altaEvento.jsp").forward(request, response);
				}
				catch (EventoYaExistente_Exception excepcion) {
					request.setAttribute("error", excepcion.getMessage());
					request.setAttribute("errorNombre", true);
					// Conserva los datos ingresados para no volver a escribirlos.
					request.setAttribute("nombreEvento", nombre);
				    request.setAttribute("siglaEvento", sigla);
				    request.setAttribute("descripcionEvento", desc);
				    request.setAttribute("categoriasSeleccionadas", categoriasSeleccionadas);
				    
				    request.getRequestDispatcher("WEB-INF/evento/altaEvento.jsp").forward(request, response);
				}
			}
		}
		
		// Dar de alta una edición.
		else if ("altaEdicion".equals(action)) {
			String nombreEvento = request.getParameter("nombreEvento");
			HttpSession session = request.getSession();
			DtDetalleUsuario organizador = (DtDetalleUsuario) session.getAttribute("usuario_logueado");
			String nickOrganizador = organizador.getNickname();
			String nombreEdicion = request.getParameter("nombreEdicion");
			String ciudad = request.getParameter("ciudadEdicion");
			String sigla = request.getParameter("siglaEdicion");
			String pais = request.getParameter("paisEdicion");
			LocalDate fechaInicio = LocalDate.parse(request.getParameter("fechaInicioEdicion"));
			LocalDate fechaFin = LocalDate.parse(request.getParameter("fechaFinEdicion"));
			LocalDate fechaAlta = LocalDate.now();
			String video = request.getParameter("videoEdicion");
			String codigoVideo;
			if (video.isEmpty()) {
				codigoVideo = "";
			} else {
				codigoVideo = video.split("v=")[1].split("&")[0];
			}
			
			if (fechaInicio.isBefore(fechaAlta)) {
				request.setAttribute("errorI", "La fecha de inicio debe ser posterior a la actual.");
				request.setAttribute("errorFechaInicio", true);
				// Conserva los datos ingresados para no volver a escribirlos.
				request.setAttribute("nombreEvento", nombreEvento);
				request.setAttribute("nombreEdicion", nombreEdicion);
				request.setAttribute("ciudadEdicion", ciudad);
				request.setAttribute("siglaEdicion", sigla);
				request.setAttribute("paisEdicion", pais);
				request.setAttribute("fechaInicioEdicion", fechaInicio);
				request.setAttribute("fechaFinEdicion", fechaFin);
				request.setAttribute("videoEdicion", video);
				request.getRequestDispatcher("WEB-INF/evento/altaEdicion.jsp").forward(request, response);
				return;
			}
			else if (fechaInicio.isAfter(fechaFin)) {
				request.setAttribute("errorF", "La fecha de fin debe ser posterior a la fecha de inicio.");
				request.setAttribute("errorFechaFin", true);
				// Conserva los datos ingresados para no volver a escribirlos.
				request.setAttribute("nombreEvento", nombreEvento);
				request.setAttribute("nombreEdicion", nombreEdicion);
				request.setAttribute("ciudadEdicion", ciudad);
				request.setAttribute("siglaEdicion", sigla);
				request.setAttribute("paisEdicion", pais);
				request.setAttribute("fechaInicioEdicion", fechaInicio);
				request.setAttribute("fechaFinEdicion", fechaFin);
				request.setAttribute("videoEdicion", video);
				request.getRequestDispatcher("WEB-INF/evento/altaEdicion.jsp").forward(request, response);
				return;
			}
			
			Part imagen = request.getPart("imagen");
			String imagenId;
			
			if (imagen != null && imagen.getSize() > 0) {
				String nombreImg = Paths.get(imagen.getSubmittedFileName()).getFileName().toString();
				imagenId = UUID.randomUUID().toString() + "_" + nombreImg;
			}
			else {
				imagenId = "registroGral.png";
		    }
			
			try {
				port.altaEdicionEvento(nombreEvento, nickOrganizador, nombreEdicion, sigla, pais, ciudad, fechaInicio.toString(), fechaFin.toString(), fechaAlta.toString(), imagenId, codigoVideo);
				if (!imagenId.equals("registroGral.png")) {
					try (InputStream inputStream = imagen.getInputStream()) {
					    byte[] bytes = inputStream.readAllBytes();
					    port.setFile(imagenId, bytes);
					} catch (IOException_Exception e) {
					}
				}
				request.setAttribute("nombreEvento", nombreEvento);
				request.setAttribute("nombreEdicion", nombreEdicion);
				request.setAttribute("exito", true);
				request.getRequestDispatcher("WEB-INF/evento/altaEdicion.jsp").forward(request, response);
				return;

			}
			catch (EdicionYaExistente_Exception excepcion) {
				request.setAttribute("error", excepcion.getMessage());
				request.setAttribute("errorNombre", true);
				// Conserva los datos ingresados para no volver a escribirlos.
				request.setAttribute("nombreEvento", nombreEvento);
				request.setAttribute("nombreEdicion", nombreEdicion);
				request.setAttribute("ciudadEdicion", ciudad);
				request.setAttribute("siglaEdicion", sigla);
				request.setAttribute("paisEdicion", pais);
				request.setAttribute("fechaInicioEdicion", fechaInicio);
				request.setAttribute("fechaFinEdicion", fechaFin);
				request.setAttribute("videoEdicion", video);
			    request.getRequestDispatcher("WEB-INF/evento/altaEdicion.jsp").forward(request, response);
			    return;
			}
		}
		// Registro a una edición.
		else if("comprar".equals(action)) {
			String edicion = request.getParameter("edicion");
			String tipoReg = request.getParameter("tipo");
			String codigo = request.getParameter("codigo");
			DtDetalleUsuario usuario = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
						
			try {
				port.altaRegistro("", edicion, tipoReg, usuario.getNickname(), LocalDate.now().toString(), codigo);
				response.sendRedirect(request.getContextPath() + "/evento?action=consultaEdicion&name=" + URLEncoder.encode(edicion, "UTF-8"));
			}
			catch (CodigoInvalido_Exception | NoMasCupos_Exception ex) {
				request.setAttribute("error", ex.getMessage());
				DtDetalleEdicion ed = port.detalleEdicionEvento(edicion);
				request.setAttribute("edicion", ed);
				request.getRequestDispatcher("WEB-INF/evento/ConsultaEdicion.jsp").forward(request, response);
			}
			catch (NoMasCuposPatrocinio_Exception ex) {
				request.setAttribute("errorCuposPatrocinio", true);
				request.setAttribute("tipoRegistroError", tipoReg);
				request.setAttribute("codigo", codigo);
				request.setAttribute("error", ex.getMessage());
				DtDetalleEdicion ed = port.detalleEdicionEvento(edicion);
				request.setAttribute("edicion", ed);
			    request.getRequestDispatcher("WEB-INF/evento/ConsultaEdicion.jsp").forward(request, response);
			}
			catch (AsistenteYaRegistrado_Exception ex) {
				// No ocurre: si ya está registrado no ve la opción.
			}
		}
		// Dar de alta un tipo de registro.
		else if ("altaTipoRegistro".equals(action)) {
			String nombreEdicion = request.getParameter("nombreEdicion");
			String nombreTipoRegistro = request.getParameter("nombreTipoRegistro");
			String desc = request.getParameter("descripcionTipoReg");
			float precio = Float.parseFloat(request.getParameter("precioTipoReg"));
			int cupos = Integer.parseInt(request.getParameter("cuposTipoReg"));
			
			// Conserva los datos ingresados para no volver a escribirlos.
			request.setAttribute("nombreEdicion", nombreEdicion);
			request.setAttribute("nombreTipoRegistro", nombreTipoRegistro);
			request.setAttribute("descripcionTipoReg", desc);
			request.setAttribute("precioTipoReg", precio);
			request.setAttribute("cuposTipoReg", cupos);
			
			if (precio <= 0) {
				request.setAttribute("errorMsgPrecio", "El precio debe ser mayor a 0.");
				request.setAttribute("errorPrecio", true);
			    request.getRequestDispatcher("WEB-INF/evento/AltaTipoRegistro.jsp").forward(request, response);
			    return;
			}
			else if (cupos <= 0) {
				request.setAttribute("errorMsgCupos", "La cantidad de cupos debe ser mayor a 0.");
				request.setAttribute("errorCupos", true);
			    request.getRequestDispatcher("WEB-INF/evento/AltaTipoRegistro.jsp").forward(request, response);
			    return;
			}
			
			try {
				port.altaTipoRegistro(nombreEdicion, nombreTipoRegistro, desc, precio, cupos);
				request.setAttribute("exito", true);
				request.getRequestDispatcher("WEB-INF/evento/AltaTipoRegistro.jsp").forward(request, response);
			}
			catch(NombreTipoRegYaExistente_Exception excepcion) {
				request.setAttribute("error", excepcion.getMessage());
				request.setAttribute("errorNombre", true);
			    request.getRequestDispatcher("WEB-INF/evento/AltaTipoRegistro.jsp").forward(request, response);
			}
		}
		else if ("archivarEdicion".equals(action)) {
		    String nombreEdicion = request.getParameter("nombreEdicion");
		    String nombreEvento = request.getParameter("nombreEvento");
		    String from = request.getParameter("from");

		    if (from.equals("evento")) {
		    	
		    	try {
		        	port.archivarEdicion(nombreEdicion);
			        DtDetalleEvento evento = port.detalleEvento(nombreEvento);
			        request.setAttribute("evento", evento);
			        request.getRequestDispatcher("WEB-INF/evento/ConsultaEvento.jsp").forward(request, response);
			    } catch (Exception e) {
			        request.setAttribute("error", "Error al archivar la edición: " + e.getMessage());
			        DtDetalleEvento evento = port.detalleEvento(nombreEvento);
			        request.setAttribute("evento", evento);
			        request.getRequestDispatcher("WEB-INF/evento/ConsultaEvento.jsp").forward(request, response);
			    }
			}
		    else if (from.equals("usuario")) {
		    	
		    	try {
			    	DtDetalleUsuario logueado = (DtDetalleUsuario) request.getSession().getAttribute("usuario_logueado");
			    	DtDetalleUsuario actualizado = (DtDetalleUsuario) port.getUsuario(logueado.getNickname());
			    	request.setAttribute("usuario", actualizado);
			    	request.setAttribute("tipo", EstadoSesion.organizador);
			    	request.getRequestDispatcher("WEB-INF/usuario/consultaUsuario.jsp").forward(request, response);
		    	} catch (Exception e) {
			        request.setAttribute("error", "Error al archivar la edición: " + e.getMessage());
			        DtDetalleEvento evento = port.detalleEvento(nombreEvento);
			        request.setAttribute("usuario", request.getSession().getAttribute("usuario_logueado"));
			        request.getRequestDispatcher("WEB-INF/evento/consultaUsuario.jsp").forward(request, response);
			    }
		    }
		}
		
	}
}
