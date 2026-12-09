package servidorcentral;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.Comparator;

import types.DTDetalleEdicion;
import types.DTDetalleEvento;
import types.DTDetalleTipoRegistro;
import types.DTEdicion;
import types.DTEvento;
import types.DTTipoRegistro;
import types.DTUsuario;
import types.DTPatrocinio;
import types.DTDetallePatrocinio;

import excepciones.EdicionYaExistente;
import excepciones.EventoYaExistente;
import excepciones.NombreTipoRegYaExistente;
import excepciones.UsuarioNoExisteExcepcion;


public class ControladorEvento implements IControladorEvento{

	private final EntityManagerFactory emf;
	
	public ControladorEvento(EntityManagerFactory emf) {
		super();
		this.emf = emf;
	}
	
	public void altaEvento(String nombre, String desc, String imagen, LocalDate fecha, String sigla, String[] cats) throws EventoYaExistente {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		if (!manejadorEvento.existeEvento(nombre)) {
			List<Categoria> categorias = new ArrayList<Categoria>();
			for (int i = 0; i < cats.length; i++) {
				categorias.add(manejadorEvento.getCategoria(cats[i]));
			}
			String img = (imagen.isEmpty()) ? "registroGral.png" : imagen;
			boolean finalizado = false;
			Evento evento = new Evento(nombre, sigla, desc, img, fecha, categorias, finalizado, 0);
			manejadorEvento.agregarEvento(evento);
		} else
			throw new EventoYaExistente("Ya existe un evento con este nombre");
	}
	
	public void altaEdicionEvento(String nombreEvento, String nicknameOrg, String nombreEdicion, String sigla, String pais, String ciudad, LocalDate fechaIni, LocalDate fechaFin, LocalDate fechaAlta, String imagen, String video) throws EdicionYaExistente {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento even1 = manejadorEvento.getEvento(nombreEvento);
		
		if (!manejadorEvento.existeEdicion(nombreEdicion)&&(!even1.getFinalizado())) {
			ControladorUsuario contrUsu = new ControladorUsuario();
			Organizador org = contrUsu.getOrganizador(nicknameOrg);
			imagen = (imagen.isEmpty() || imagen.equals("")) ? "registroGral.png" : imagen;
			Evento even = manejadorEvento.getEvento(nombreEvento);
			Edicion edi = new Edicion(nombreEdicion, sigla, fechaIni, fechaFin, pais, ciudad, fechaAlta, org, imagen, video, even);
			even.agregarEdicion(edi);
			org.agregarEdicion(edi);
			manejadorEvento.agregarEdicion(edi);
		} else
			throw new EdicionYaExistente("Ya existe una edicion con ese nombre");
	}
	
	public void altaTipoRegistro(String nombreEdicion, String nombreTipoRegistro, String desc, float costo, int cupos) throws NombreTipoRegYaExistente{
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		boolean okAlta = edicion.altaTipoRegistro(nombreTipoRegistro, desc, costo, cupos);
		if (!okAlta) {
			throw new NombreTipoRegYaExistente("Ya existe un registro este nombre");
		}
	}
	
	public boolean altaCategoria(String categoria) {
			ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
			if (!manejadorEvento.existeCategoria(categoria)) {
				Categoria cat = new Categoria(categoria);
				manejadorEvento.agregarCategoria(cat);
				return true;
			} else
				return false;
	}
	
	public TipoRegistro getTipoRegistro(String nombreEvento, String nombreEdicion, String nombreTipoRegistro) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		return edicion.getTipoReg(nombreTipoRegistro);
	}
	
	public void agregarRegistro(Registro registro, String nombreEvento, String nombreEdicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		edicion.agregarRegistro(registro);
	}
	
	public List<DTEvento> listarEventos(){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento[] listaEventos = manejadorEvento.getEventos();
		if (listaEventos == null) {
			return new ArrayList<DTEvento>();
		} else {
			List<DTEvento> listadte = new ArrayList<>();
			for (Evento ev: listaEventos) {
				listadte.add(new DTEvento(ev.getNombre(), ev.getDescripcion(), ev.getImagen(), ev.getFechaAlta(), ev.getVisitas()));
			}
			return listadte;
		}
	}
	
	public List<DTEvento> listarEventosNoFinalizados(){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento[] listaEventos = manejadorEvento.getEventos();
		if (listaEventos == null) {
			return new ArrayList<DTEvento>();
		} else {
			List<DTEvento> listadte = new ArrayList<>();
			for (Evento ev: listaEventos) {
				if(!ev.getFinalizado()) {
					listadte.add(new DTEvento(ev.getNombre(), ev.getDescripcion(), ev.getImagen(), ev.getFechaAlta(), ev.getVisitas()));
				}
			}
			return listadte;
		}
	}
	
	public List<DTEdicion> listarEdicionesEvento(String nombreEvento) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento evento = manejadorEvento.getEvento(nombreEvento);
		List<Edicion> listaEdiciones = evento.getEdicionesTodas();
		if (listaEdiciones == null) {
			return new ArrayList<DTEdicion>();
		} else {
			List<DTEdicion> ret = new ArrayList<>();
			for (Edicion edi: listaEdiciones) {
				ret.add(new DTEdicion(edi.getNombre(), edi.getCiudad(), edi.getFechaAlta(), edi.getImagen(), edi.getEstadoSolicitud(), edi.getOrganizador().getNombre(), edi.getFechaFin()));
			}
			return ret;
		}
	}
	
	public List<DTTipoRegistro> listarTiposRegistroEdicion(String nombreEdicion){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edi = manejadorEvento.getEdicion(nombreEdicion);
		return edi.listarTiposRegistro();
	}

	public List<DTPatrocinio> listarPatrociniosEdicion(String nombreEdicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		if (edicion == null) {
			return null;
		} else {
			return edicion.getPatrocinios();
		}		
	}

	public List<DTUsuario> listarOrganizadores() throws UsuarioNoExisteExcepcion {
		ControladorUsuario contrUsu = new ControladorUsuario();
		return contrUsu.listarOrganizadores();
	}
	
	public List<DTEvento> listarEventosCategorias(String categoria) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.listarEventosCategorias(categoria);
	}
	
	public DTDetalleEvento detalleEvento(String nombreEvento) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento evento = manejadorEvento.getEvento(nombreEvento);
		return evento.detalle();
	}
	
	public DTDetalleEdicion detalleEdicionEvento(String nombreEdicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		return edicion.detalle();
	}

	public DTDetallePatrocinio consultaPatrocinio(String nombreEdicion, String codigoPatrocinio) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edicion = manejadorEvento.getEdicion(nombreEdicion);
		return edicion.getDetallesPatrocinio(codigoPatrocinio);
	}
	
	public boolean nombreEventoValido( String nombre){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.existeEvento(nombre);
	}
	
	public String[] getCategorias(){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		List<Categoria> cats = manejadorEvento.getCategorias();
		String[] res = new String[cats.size()];
		for (int i = 0; i < cats.size(); i++) {
			res[i] = cats.get(i).getNombre();
		}
		return res;
	}


	public DTDetalleTipoRegistro toDTDetalleTipoRegistro(String nombreTipo, String edicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.toDTDetalleTipoRegistro(nombreTipo, edicion);
	}
	
	public List<DTEdicion> listarSolIngresadaEvento(String nombreEvento) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento evento = manejadorEvento.getEvento(nombreEvento);
		List<Edicion> listaPendientes = evento.getIngresada();
		if (listaPendientes == null) {
			return new ArrayList<DTEdicion>();
			
		} else {
			List<DTEdicion> ret = new ArrayList<>();
			for (Edicion edi: listaPendientes) {
				ret.add(new DTEdicion(edi.getNombre(), edi.getCiudad(), edi.getFechaAlta(), edi.getImagen(), edi.getEstadoSolicitud(), edi.getOrganizador().getNombre(), edi.getFechaFin()));
			}
			return ret;
		}
	}
	
	public void rechazarSolicitud(String evento , String solicitud) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento even = manejadorEvento.getEvento(evento);
		even.rechazarSol(solicitud);
	}
	
	public void confirmarSolicitud(String evento , String solicitud){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento even = manejadorEvento.getEvento(evento);
		even.confirmarSol(solicitud);
	}
	
	public Edicion getEdicion(String nombreEdicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.getEdicion(nombreEdicion);
	}
	
	public Evento getEvento(String nombreEvento) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.getEvento(nombreEvento);
	}
	
	public void darDeBajaEvento(String nombreEvento) {
		Evento Ev = getEvento(nombreEvento);
		Ev.setFinalizado(true);
	}
	
	public List<DTEvento> listarEventosTexto(String texto) {
		List<DTEvento> resu = new ArrayList<DTEvento>();
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento[] eventos = manejadorEvento.getEventos();
		for (Evento even : eventos) {
			if (!even.getFinalizado() && (even.getNombre().toLowerCase().contains(texto.toLowerCase()) || 
					even.getDescripcion().toLowerCase().contains(texto.toLowerCase()))) {
				resu.add(even.toDTEvento());
			}
		}
		Collections.sort(resu, Comparator.comparing(DTEvento::getFechaAlta).reversed());
		
		return resu;
	}
	
	public List<DTEdicion> listarEdicionesTexto(String texto) {
		List<DTEdicion> resu = new ArrayList<DTEdicion>();
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion[] ediciones = manejadorEvento.getEdiciones();
		for (Edicion edic : ediciones) {
			if (edic.getEstadoSolicitud().equals(EstadoSolicitud.Confirmada) && edic.getNombre().toLowerCase().contains(texto.toLowerCase())) {
				resu.add(edic.getDT());
			}
		}
		Collections.sort(resu, Comparator.comparing(DTEdicion::getFechaAlta).reversed());

		return resu;
	}
	
	public void archivarEdicion(String nombreEdicion) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edi = manejadorEvento.getEdicion(nombreEdicion);
		
		if (edi == null) {
			throw new RuntimeException("No existe la edicion: " + nombreEdicion);
		}
		
		edi.archivar();
		edi.setFechaArchivo(LocalDate.now());
		System.out.println("FECHA DE LA EDICION: " + edi.getFechaArchivo());
		
		EntityManager em = emf.createEntityManager();
		
		try {
			em.getTransaction().begin();
			
			em.merge(edi);
			em.getTransaction().commit();
			System.out.println("Edicion archivada.");			
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
		        em.getTransaction().rollback();
		    }
			e.printStackTrace();
			throw new RuntimeException("Error al archivar la edicion " + e.getMessage());
		} finally {
			em.close();
		}
		manejadorEvento.eliminarEdicion(nombreEdicion);
		edi.getRegistros().clear();
	}
	
	public List<DTEdicion> obtenerEdicionesArchivadasOrg(String nicknameOrg){
		EntityManager em = emf.createEntityManager();
		try {
			List<Edicion> resultado = em.createQuery(
					"SELECT e FROM Edicion e WHERE e.organizador.nickname = :nick",
					Edicion.class).setParameter("nick", nicknameOrg).getResultList();
			List<DTEdicion> dtEdiciones = new ArrayList<>();
			for(Edicion edi: resultado) {
				dtEdiciones.add(edi.getDT());
			}
			return dtEdiciones;
		} finally {
			em.close();
		}
		
	}
	
	public void incrementarVisitasEvento(String nombreEvento) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento evento = manejadorEvento.getEvento(nombreEvento);
		evento.incrementarVisitas();
	}
	
	public List<DTEvento> obtenerMasVisitados(){
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento[] eventos = manejadorEvento.getEventos();
		List<DTEvento> listaEventos = new ArrayList<>();
		for (Evento ev: eventos) {
			listaEventos.add(new DTEvento(ev.getNombre(), ev.getDescripcion(), ev.getImagen(), ev.getFechaAlta(), ev.getVisitas()));
		}
		listaEventos.sort( (e1, e2) -> Integer.compare(e2.getVisitas(), e1.getVisitas()) );
		return listaEventos.subList(0, Math.min(5, listaEventos.size()));
	}
	
	public void setVisitasEvento(String nombreEvento, int visitas) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Evento evento = manejadorEvento.getEvento(nombreEvento);
		evento.setVisitas(visitas);
	}
}

