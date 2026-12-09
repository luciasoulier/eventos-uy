package servidorcentral;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import types.DTDetalleEvento;
import types.DTEdicion;
import types.DTEvento;

public class Evento {
	private String nombre;
	private String sigla;
	private String descripcion;
	private String imagen;
	private LocalDate fechaAlta;
	private List<Categoria> categorias;
	private Map<String, Edicion> ediciones;
	private int visitas;
	private boolean finalizado;
	

	public Evento(String nombre, String sigla, String descripcion, String imagen, LocalDate fechaAlta, List<Categoria> categorias2, boolean finalizado, int visitas) {
		super();
		this.nombre = nombre;
		this.sigla = sigla;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.fechaAlta = fechaAlta;
		this.ediciones = new TreeMap<String, Edicion>();
		this.categorias = categorias2;
		this.finalizado = false;
		this.visitas = visitas;
	}
	
	public DTDetalleEvento detalle() {
		List<String> cats = new ArrayList<String>();
		List<DTEdicion> edsAprobadas = new ArrayList<DTEdicion>();
		List<DTEdicion> edsTodas = new ArrayList<DTEdicion>();
		for (int i = 0; i < categorias.size(); i++) {
			cats.add(categorias.get(i).getNombre());
		}
		for (Edicion edicion : ediciones.values()) {
			if (edicion.getEstadoSolicitud()== EstadoSolicitud.Confirmada) edsAprobadas.add(edicion.getDT());
		}
		for (Edicion edicion : ediciones.values()) {
			edsTodas.add(edicion.getDT());
		}
		return new DTDetalleEvento(nombre, sigla, descripcion, fechaAlta, cats, edsAprobadas, edsTodas, imagen, finalizado);
	}
	
	public TipoRegistro getTipoReg(String nombreRegistro, String nombreEdicion) {
		Edicion edi = ediciones.get(nombreEdicion);
		return edi.getTipoReg(nombreRegistro);
	}
	
	public void agregarRegistro(Registro registro, String nombreEdicion) {
		Edicion edi = ediciones.get(nombreEdicion);
		edi.agregarRegistro(registro);
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getSigla() {
		return sigla;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	
	public boolean getFinalizado() {
		return finalizado;
	}
	
	
	public List<Edicion> getEdiciones(){
		if (ediciones.isEmpty()) {
			return null;
		} else {
			List<Edicion> listaEdiciones = new ArrayList<Edicion>();
			for (Edicion Edi: ediciones.values()) {
				if (Edi.getEstadoSolicitud()==EstadoSolicitud.Confirmada)listaEdiciones.add(Edi);
			}
			return listaEdiciones;
		}
	}
	
	public List<Edicion> getEdicionesTodas(){
		if (ediciones.isEmpty()) {
			return null;
		} else {
			List<Edicion> listaEdiciones = new ArrayList<Edicion>();
			for(Edicion edi: ediciones.values()) {
				listaEdiciones.add(edi);
			}
			return listaEdiciones;
		}
	}
	
	public List<Edicion> getIngresada(){
		List<Edicion> retorno = new ArrayList<Edicion>();
		for (Edicion Edi: ediciones.values()) {
			if (Edi.getEstadoSolicitud() == EstadoSolicitud.Ingresada) {
				retorno.add(Edi);
				
			}
		}
		return retorno;
	}
	
	public void agregarEdicion(Edicion edi) {
		ediciones.put(edi.getNombre(), edi);
	}
	

	public List<Categoria> getCategorias() {
		return categorias;
	}

	public DTEvento toDTEvento() {
		return new DTEvento(this.nombre, this.descripcion, this.imagen, this.fechaAlta, this.visitas);
	}
	
	public void rechazarSol(String nomSol) {
		ediciones.get(nomSol).rechazarSol();
	}
	
	public void confirmarSol(String nomSol) {
		Edicion edi = ediciones.get(nomSol);
		edi.confirmarSol();
		edi.getOrganizador().confirmarEdicion(edi);
	}
	
	public boolean esDeCategoria(String categoria) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Categoria categ = manejadorEvento.getCategoria(categoria);
		return categorias.contains(categ);
	}

	public String getImagen() {
		return imagen;
	}
	
	public int getVisitas() {
		return visitas;
	}
	
	public void setFinalizado(boolean finalizado) {
		this.finalizado = finalizado;
	}
	
	public void setVisitas(int visitas) {
		this.visitas = visitas;
	}
	
	public void incrementarVisitas() {
		this.visitas += 1;
	}
}