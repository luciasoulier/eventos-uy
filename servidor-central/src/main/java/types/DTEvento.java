package types;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTEvento")
@XmlType(propOrder = {"nombre", "descripcion", "imagen", "fechaAlta","visitas"})
public class DTEvento {
	private String nombre;
	private String descripcion;
	private String imagen;
	private LocalDate fechaAlta;
	private int visitas;
	
	public DTEvento() {
	}
	
	public DTEvento(String nombre, String descripcion, String imagen, LocalDate fechaAlta, int visitas) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.fechaAlta = fechaAlta;
		this.visitas = visitas;
	}
	
	public String toString() {
		return nombre + " (" + descripcion + ")";
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}
	
	public String getImagen() {
		return imagen;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	
	public int getVisitas() {
		return visitas;
	}
	
	public void setVisitas(int visitas) {
		this.visitas = visitas;
	}
}