package types;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTInstitucion")
@XmlType(propOrder = { "nombre", "descripcion", "web", "img" })
public class DTInstitucion {
	public DTInstitucion() {
	}

	public DTInstitucion(String nombre, String descripcion, String web, String img) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.web = web;
		this.img = img;
	}
	
	private String nombre;
	private String descripcion;
	private String web;
	private String img;
	
	public String toString() {
		return getNombre() + " (" + getDescripcion() + ")";
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	
	public String getWeb() {
		return web;
	}
	
	public String getImg() {
		return img;
	}
}