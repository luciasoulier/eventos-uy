package types;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTUsuario")
@XmlType(propOrder = {"nickname", "nombre", "imagen"})
public class DTUsuario {
	public DTUsuario() {}
	public DTUsuario(String nickname, String nombre, String imagen) {
		super();
		this.nombre = nombre;
		this.nickname = nickname;
		this.imagen = imagen;
	}
	private String nombre;
	private String nickname;
	private String imagen;
	
	public String toString() {
		return nombre + " (" + nickname + ")";
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getNickname() {
		return nickname;
	}
	public String getImagen() {
		return imagen;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
}