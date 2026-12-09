package types;

import java.time.LocalDate;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTRegistro")
@XmlType(propOrder = { "asistente", "fecha", "tipo", "costo", "edicion", "asistio" })
public class DTRegistro {
	public DTRegistro(DTUsuario asistente, LocalDate fecha, String tipo, float costo, DTEdicion edicion, boolean asistio) {
		super();
		this.asistente = asistente;
		this.fecha = fecha;
		this.tipo = tipo;
		this.costo = costo;
		this.edicion = edicion;
		this.asistio = asistio;
	}
	
	public DTRegistro() {
	}
	
	private DTUsuario asistente;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fecha;
	private String tipo;
	private float costo;
	private DTEdicion edicion;
	private boolean asistio;
	
	public DTUsuario getAsistente() {
		return asistente;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public float getCosto() {
		return costo;
	}
	
	public DTEdicion getEdicion() {
		return edicion;
	}
	
	@Override
	public String toString() {
		return "registro de tipo: " + tipo + ", registrado el dia : " + fecha;
	}

	public boolean getAsistio() {
		return asistio;
	}

	public void setAsistio(boolean asistio) {
		this.asistio = asistio;
	}

}
