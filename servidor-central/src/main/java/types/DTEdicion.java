package types;

import java.time.LocalDate;

import servidorcentral.EstadoSolicitud;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEdicion {
	public DTEdicion(String nombre, String ciudad, LocalDate fechaAlta2, String img, EstadoSolicitud estado, String organizador, LocalDate fin) {
		super();
		this.nombre = nombre;
		this.ciudad = ciudad;
		this.imagen = img;
		this.fechaAlta = fechaAlta2;
		this.estado = estado;
		this.organizador = organizador;
		this.fin = fin;
	}
	
	private String nombre;
	private String ciudad;
	private String imagen; 
	private LocalDate fechaAlta;
	private EstadoSolicitud estado;
	private String organizador;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fin;
	
	public String toString() {
		return nombre + " (" + ciudad + ", alta: " + fechaAlta + ")" + ", Estado: " + estado;  
	}
	

	public String getNombre() {
		return nombre;
	}

	public String getCiudad() {
		return ciudad;
	}
	
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	
	public EstadoSolicitud getEstado() {
		return estado;
	}
	
	public String getImagen() {
		return imagen;
	}


	public String getOrganizador() {
		return organizador;
	}


	public void setOrganizador(String organizador) {
		this.organizador = organizador;
	}


	public LocalDate getFin() {
		return fin;
	}


	public void setFin(LocalDate fin) {
		this.fin = fin;
	}
}
