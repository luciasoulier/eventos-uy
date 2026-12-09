package servidorcentral;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import types.DTInstitucion;

public class Institucion {
	
	private String nombre;
	private String desc;
	private String web;
	private String img;
	private Map<String, Asistente> asistentes;
	private List<Patrocinio> patrocinadores;
	
	public Institucion(String nombre, String desc, String web, String img) {
		super();
		this.nombre = nombre;
		this.desc = desc;
		this.web = web;
		this.img = img;
		this.asistentes = new HashMap<>();
		this.patrocinadores = new ArrayList<>();
	}

	public DTInstitucion toDTInstitucion() {
		return new DTInstitucion(this.nombre, this.desc, this.web, this.img);
	}
	
	public boolean existePatrocinioEdicion(String nombreEdicion) {
		for (int i = 0; i < patrocinadores.size(); i++) {
			if (patrocinadores.get(i).patrocinaEdicion(nombreEdicion)) {
				return true;
			}
		}
		return false;
	}
	
	public void agregarPatrocinio(Patrocinio patrocinio) {
		patrocinadores.add(patrocinio);
	}
	
	public Patrocinio getPatrocinioEdicion(String nombreEdicion) {
		for (int i = 0; i < patrocinadores.size(); i++) {
			if (patrocinadores.get(i).getTipoRegistro().getEdicion().getNombre() == nombreEdicion) {
				return patrocinadores.get(i);
			}
		}
		return null;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDesc() {
		return desc;
	}

	public String getWeb() {
		return web;
	}

	public Map<String, Asistente> getAsistentes() {
		return asistentes;
	}


	public List<Patrocinio> getPatrocinadores() {
		return patrocinadores;
	}
}
