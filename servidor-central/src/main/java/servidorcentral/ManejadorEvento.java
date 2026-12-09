package servidorcentral;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import types.DTDetalleTipoRegistro;
import types.DTEvento;

public class ManejadorEvento {
	private static ManejadorEvento instance = null;
	private Map<String, Evento> eventos;
	private Map<String, Edicion> ediciones;
	private List<Categoria> categorias;
	
	private ManejadorEvento() {
		super();
		eventos = new TreeMap<String, Evento>();
		ediciones = new TreeMap<String, Edicion>();
		categorias = new ArrayList<Categoria>();
	}

	
	public static ManejadorEvento getInstance() {
		if (instance == null){
			instance = new ManejadorEvento();
		}
		return instance;
	}
	
	public Evento getEvento(String nombre) {
		return eventos.get(nombre);
	}
	
	public boolean existeEvento(String nombre) {
		return eventos.containsKey(nombre);
	}
	
	public boolean existeEdicion(String nombre) {
		return ediciones.containsKey(nombre);
	}
	
	public Edicion getEdicion(String nombre) {
		return ediciones.get(nombre);
	}
	
	public void agregarEdicion(Edicion edi) {
		ediciones.put(edi.getNombre(), edi);
	}
	
	public boolean existeCategoria(String nombre) {
		int indice = 0;
		for (indice = 0; indice < categorias.size() && !categorias.get(indice).getNombre().equals(nombre); indice++);
		return indice < categorias.size();
	}
	
	public void agregarCategoria(Categoria cat){	
		categorias.add(cat);
	}
	
	public Categoria getCategoria(String cat) {
		for (Categoria c: categorias) {
			if (c.getNombre().equals(cat)) {
				return c;
			}
		}
		return null;
	}
	       
	public void agregarEvento(Evento evento) {
		eventos.put(evento.getNombre(), evento);
	}
	
	public void eliminarEvento(String evento) {
		eventos.remove(evento);
	}
	
	public Evento[] getEventos(){
		return eventos.values().toArray(new Evento[0]);
	}
	
	public Edicion[] getEdiciones(){
		return ediciones.values().toArray(new Edicion[0]);
	}
	
	public List<Categoria> getCategorias() {
		return categorias;
	}
	
	public DTDetalleTipoRegistro toDTDetalleTipoRegistro(String nombre, String edicion) {
		return ediciones.get(edicion).detalleTipoReg(nombre);
	}
	
	public List<DTEvento> listarEventosCategorias(String categoria) {
		List<DTEvento> res = new ArrayList<DTEvento>();
		for (Evento ev: eventos.values()) {
			if (ev.esDeCategoria(categoria)&&(!ev.getFinalizado())) {
				res.add(ev.toDTEvento());
			}
		}
		return res;
	}


	public void eliminarEdicion(String nombreEdicion) {
		ediciones.remove(nombreEdicion);
	}	
	
}

