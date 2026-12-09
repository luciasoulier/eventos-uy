package servidorcentral;

import java.util.Map;
import java.util.TreeMap;

public class ManejadorUsuario {
	private ManejadorUsuario() {
		super();
		asistentes = new TreeMap<String, Asistente>();
		organizadores = new TreeMap<String, Organizador>();
	}

	private static ManejadorUsuario instance = null;
	private Map<String, Asistente> asistentes;
	private Map<String, Organizador> organizadores;
	
	public static ManejadorUsuario getInstance() {
		if (instance == null){
			instance = new ManejadorUsuario();
		}
		return instance;
	}
	
	public Asistente getAsistente(String nickname) {
		return asistentes.get(nickname);
	}
	
	public Asistente getAsistenteMail(String email) {
		for (Asistente asis: asistentes.values()) {
			if (asis.getEmail().equals(email))
				return asis;
		}
		return null;
	}
	
	public Organizador getOrganizadorMail(String email) {
		for (Organizador org: organizadores.values()) {
			if (org.getEmail().equals(email))
				return org;
		}
		return null;
	}
	
	public Organizador getOrganizador(String nickname) {
		return organizadores.get(nickname);
	}
	
	public void agregarAsistente(Asistente asi) {
		asistentes.put(asi.getNickname(), asi);
	}
	
	public void agregarOrganizador(Organizador org) {
		organizadores.put(org.getNickname(), org);
	}
	
	public void eliminarAsistente(String asi) {
		asistentes.remove(asi);
	}
	
	public void eliminarOrganizador(String org) {
		organizadores.remove(org);
	}
	
	public boolean nicknameValido(String nickname) {
		return !asistentes.containsKey(nickname) && !organizadores.containsKey(nickname);
	}
	
	public boolean emailValido(String email) {
		boolean ret = true;
		for (Organizador org: organizadores.values()) {
			if (org.getEmail().equals(email)) {
				ret = false;
				break;
			}
		}
		for (Asistente asi: asistentes.values()) {
			if (asi.getEmail().equals(email)) {
				ret = false;
				break;
			}
		}
		return ret;
	}
	
	public Asistente[] getAsistentes() {
		if (asistentes.isEmpty())
			return null;
		else {
			Asistente[] asis = asistentes.values().toArray(new Asistente[0]);
			return asis;
		}
	}
	
	public Organizador[] getOrganizadores() {
		if (organizadores.isEmpty())
			return null;
		else {
			Organizador[] org = organizadores.values().toArray(new Organizador[0]); 
			return org;
		}
	}
	
	public boolean esOrganizador(String nickname) {
		if ( organizadores != null)return organizadores.containsKey(nickname);
		else return false;
	}
}
