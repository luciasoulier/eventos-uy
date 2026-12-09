package servidorcentral;

import java.time.LocalDate;
import java.util.List;

import types.DTDetallePatrocinio;
import types.DTEdicion;
import types.DTEvento;
import types.DTInstitucion;
import types.DTPatrocinio;
import types.DTTipoRegistro;
import excepciones.NombreInstitucionYaExistente;
import excepciones.PatrocinioYaExistente;
import excepciones.RegistrosSuperan20;


public interface IControladorInstitucion {
	
	public void altaInstitucion(String nombre, String desc, String web, String img) throws NombreInstitucionYaExistente;
	
	List<DTTipoRegistro> listarTiposRegistroEdicion(String nombre);
	
	List<DTEvento> listarEventos();
	
	List<DTEdicion> listarEdicionesEvento(String nombreEvento);
	
	List<DTPatrocinio> listarPatrociniosEdicion(String nombreEdicion);
	
	DTDetallePatrocinio consultaPatrocinio(String nombreEdicion, String codigoPatrocinio);
	
	Institucion getInstitucion(String nombre);
	
	List<DTInstitucion> listarInstituciones();
	
	void altaPatrocinio(String nombreEdicion, String nombreInstitucion, NivelPatrocinio nivel, float monto, String nombreTipoRegistro, int cant, String codigo, LocalDate fecha) throws PatrocinioYaExistente, RegistrosSuperan20;
	
}
