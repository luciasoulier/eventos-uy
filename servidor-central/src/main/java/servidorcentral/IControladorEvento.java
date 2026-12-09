package servidorcentral;

import java.time.LocalDate;
import java.util.List;

import types.DTDetalleEdicion;
import types.DTDetalleEvento;
import types.DTDetallePatrocinio;
import types.DTDetalleTipoRegistro;
import types.DTEdicion;
import types.DTEvento;
import types.DTPatrocinio;
import types.DTTipoRegistro;
import types.DTUsuario;
import excepciones.EdicionYaExistente;
import excepciones.EventoYaExistente;
import excepciones.NombreTipoRegYaExistente;
import excepciones.UsuarioNoExisteExcepcion;

public interface IControladorEvento {

	void altaEvento(String nombre, String desc, String imagen, LocalDate fecha, String sigla, String[] cats) throws EventoYaExistente;
	
	void altaEdicionEvento(String nombreEvento, String nickname, String nombreEdicion, String sigla, String pais, String ciudad, LocalDate fechaIni, LocalDate fechaFin, LocalDate fechaAlta, String imagen, String video) throws EdicionYaExistente;
	
	void altaTipoRegistro(String nombreEdicion, String nombreTipoRegistro, String desc, float costo, int cupos) throws NombreTipoRegYaExistente;
	
	DTDetalleEvento detalleEvento(String nombreEvento);
	
	DTDetalleEdicion detalleEdicionEvento(String nombreEdicion);
	
	TipoRegistro getTipoRegistro(String nombreEvento, String nombreEdicion, String nombreTipoRegistro);
	
	void agregarRegistro(Registro registro, String nombreEvento, String nombreEdicion);
	
	List<DTEvento> listarEventos();
	
	List<DTEvento> listarEventosNoFinalizados();
	
	boolean altaCategoria(String categoria);
	
	public List<DTEdicion> listarEdicionesEvento(String nombreEvento);
	
	public List<DTUsuario> listarOrganizadores()throws UsuarioNoExisteExcepcion;
	
	boolean nombreEventoValido( String nombre);
	
	String[] getCategorias();
	
	List<DTTipoRegistro> listarTiposRegistroEdicion(String nombreEdicion);
	
	DTDetalleTipoRegistro toDTDetalleTipoRegistro(String nombre, String edicion);
	
	public List<DTEdicion> listarSolIngresadaEvento(String nombreEvento);
	
	public void rechazarSolicitud(String evento, String solicitud);
	
	public void confirmarSolicitud(String evento, String solicitud);
	
	public List<DTEvento> listarEventosCategorias(String categoria);
	
	void darDeBajaEvento(String nombreEvento);
	
	List<DTEdicion> listarEdicionesTexto(String texto);
	
	List<DTEvento> listarEventosTexto(String texto);

	List<DTPatrocinio> listarPatrociniosEdicion(String nombreEdicion);

	DTDetallePatrocinio consultaPatrocinio(String nombreEdicion, String codigoPatrocinio);

	Edicion getEdicion(String nombreEdicion);
	
	void archivarEdicion(String nombreEdicion);
	
	public List<DTEdicion> obtenerEdicionesArchivadasOrg(String nicknameOrg);
	
	void setVisitasEvento(String nombreEvento, int visitas);
	
	List<DTEvento> obtenerMasVisitados();
	
	void incrementarVisitasEvento(String nombreEvento);
	
}