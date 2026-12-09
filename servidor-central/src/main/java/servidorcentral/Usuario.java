package servidorcentral;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import types.DTDetalleUsuario;
import types.DTUsuario;

import java.util.List;
import java.util.ArrayList;


@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_usuario", discriminatorType = DiscriminatorType.STRING)
public class Usuario {
	public Usuario(String nickname, String nombre, String email, String imagen, String contr) {
		super();
		this.nickname = nickname;
		this.nombre = nombre;
		this.email = email;
		this.imagen = imagen;
		this.contr = contr;
		this.seguidos = new ArrayList<Usuario>();
		this.seguidores = new ArrayList<Usuario>();
	}
	
	public Usuario() {}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false)
	protected String nickname;
	@Column(nullable = false)
	private String nombre;
	@Column(unique = true, nullable = false)
	private String email;
	private String imagen;
	private String contr;
	@Transient
	private List<Usuario> seguidos;
	@Transient
	private List<Usuario> seguidores;
	
	public DTUsuario toDTUsuario() {
		return new DTUsuario(nickname, nombre, imagen);
	}
	
	public void agregarSeguidor(Usuario seguidor) {
		// Si ya hay un seguidor con ese nickname, se reemplaza.
		for (int i = 0; i < seguidores.size(); i++) {
			if (seguidores.get(i).getNickname().equals(seguidor.getNickname())) {
				seguidores.set(i, seguidor);
				return;
			}
		}
		seguidores.add(seguidor);
	}
	
	public void agregarSeguido(Usuario seguido) {
		for (int i = 0; i < seguidos.size(); i++) {
			if (seguidos.get(i).getNickname().equals(seguido.getNickname())) {
				seguidos.set(i, seguido);
				return;
			}
		}
		seguidos.add(seguido);
	}
	
	public void eliminarSeguidor(String nickname) {
		for (int i = 0; i < seguidores.size(); i++) {
			if (seguidores.get(i).getNickname().equals(nickname)) {
				seguidores.remove(i);
				return;
			}
		}
	}
	
	public void eliminarSeguido(String nickname) {
		for (int i = 0; i < seguidos.size(); i++) {
			if (seguidos.get(i).getNickname().equals(nickname)) {
				seguidos.remove(i);
				return;
			}
		}
	}
	
	public String getNickname() {
		return nickname;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEmail() {
		return email;
	}
	public String getContr() {
		return contr;
	}
	public String getImagen() {
		return imagen;
	}
	
	public void setImagen(String img) {
		this.imagen = img;
	}
	public DTDetalleUsuario toDTDetalle() {
		ArrayList<DTUsuario> listaSeguidos = new ArrayList<>();
		for (Usuario user : seguidos) {
			listaSeguidos.add(user.toDTUsuario());
		}
		ArrayList<DTUsuario> listaSeguidores = new ArrayList<>();
		for (Usuario user : seguidores) {
			listaSeguidores.add(user.toDTUsuario());
		}
		return new DTDetalleUsuario(nickname, nombre, email, imagen, listaSeguidos, listaSeguidores);
	}
	
	public void setContr(String contr) {
		this.contr = contr;
	}

	public List<DTUsuario> getSeguidos() {
		List<DTUsuario> ret = new ArrayList<DTUsuario>();
		for(Usuario usu: seguidos) {
			ret.add(usu.toDTUsuario());
		}
		return ret;
	}

	public List<DTUsuario> getSeguidores() {
		List<DTUsuario> ret = new ArrayList<DTUsuario>();
		for(Usuario usu: seguidores) {
			ret.add(usu.toDTUsuario());
		}
		return ret;
	}
	
	public Long getId() {
		return id;
	}

}