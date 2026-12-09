package servidorcentral;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import types.DTEdicion;
import types.DTOrganizador;
import types.DTUsuario;

@Entity
@PrimaryKeyJoinColumn(name = "id_usuario")
@Table(name = "Organizadores")
public class Organizador extends Usuario {
	public Organizador(String nickname, String nombre, String email, String imagen, String contr, String descripcion, String link) {
		super(nickname, nombre, email, imagen, contr);
		this.descripcion = descripcion;
		this.link = link;
		this.edicionesAprobadas = new HashMap<String, Edicion>();
		this.edicionesTodas = new HashMap<String, Edicion>();
	}
	
	public Organizador() {
		super();
	}
	
	@Column(name="descripcion", nullable=false)
	private String descripcion;
	@Column(name="sitio_web")
	private String link;
	@Transient
	private Map<String, Edicion> edicionesAprobadas;
	@Transient
	private Map<String, Edicion> edicionesTodas;


	public DTOrganizador toDTDetalle() {
		List<DTEdicion> aprobadas = new ArrayList<DTEdicion>();
		for (Edicion e : edicionesAprobadas.values()) {
			aprobadas.add(e.getDT());
		}
		List<DTEdicion> todas = new ArrayList<DTEdicion>();
		for (Edicion e : edicionesTodas.values()) {
			todas.add(e.getDT());
		}
		Map<String, DTUsuario> listaSeguidos = new TreeMap<String, DTUsuario>();
		for (DTUsuario user : this.getSeguidos()) {
			listaSeguidos.put(user.getNickname(), user);
		}
		Map<String, DTUsuario> listaSeguidores = new TreeMap<String, DTUsuario>();
		for (DTUsuario user : this.getSeguidores()) {
			listaSeguidores.put(user.getNickname(), user);
		}
		List<DTEdicion> listaAprobadas = new ArrayList<DTEdicion>();
		for(Edicion edi: edicionesAprobadas.values().stream().toList()) {
			listaAprobadas.add(edi.getDT());
		};
		List<DTEdicion> listaTodas = new ArrayList<DTEdicion>();
		for(Edicion edi: edicionesTodas.values().stream().toList()) {
			listaTodas.add(edi.getDT());
		};
		
		return new DTOrganizador(this.getNickname(), this.getNombre(), this.getEmail(), this.getDescripcion(), this.getLink(), listaAprobadas, listaTodas,this.getImagen(), this.getSeguidos().size(), this.getSeguidores().size(),this.getSeguidos(),this.getSeguidores());
	}
	
	public void agregarEdicion(Edicion edi) {
		edicionesTodas.put(edi.getNombre(), edi);
	}
	
	public void confirmarEdicion(Edicion edi) {
		edicionesAprobadas.put(edi.getNombre(), edi);
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getLink() {
		return link;
	}
	public void setLink(String link) {
		this.link = link;
	}
	
}
