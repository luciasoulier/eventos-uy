package types;

import java.time.LocalDate;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTDetalleEvento")
@XmlType(propOrder = { "nombre", "sigla", "descripcion", "fechaAlta", "categorias", "edicionesAprobadas", "edicionesTodas", "imagen", "finalizado" })
public class DTDetalleEvento {
	public DTDetalleEvento() {
	}

	public DTDetalleEvento(String nombre, String sigla, String descripcion, LocalDate fechaAlta2, List<String> categorias,
			List<DTEdicion> edicionesAprobadas, List<DTEdicion> edicionesTodas, String imagen, boolean finalizado) {
		super();
		this.nombre = nombre;
		this.sigla = sigla;
		this.descripcion = descripcion;
		this.fechaAlta = fechaAlta2;
		this.categorias = categorias;
		this.edicionesAprobadas = edicionesAprobadas;
		this.edicionesTodas = edicionesTodas;
		this.imagen = imagen;
		this.finalizado = finalizado;
	}

	private String nombre;
	private String sigla;
	private String descripcion;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaAlta;
	private List<String> categorias;
	private List<DTEdicion> edicionesAprobadas;
	private List<DTEdicion> edicionesTodas;
	private String imagen;
	private boolean finalizado;
	
	public String getNombre() {
		return nombre;
	}

	public String getSigla() {
		return sigla;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public List<String> getCategorias() {
		return categorias;
	}

	public List<DTEdicion> getEdicionesAprobadas() {
		return edicionesAprobadas;
	}
	
	public List<DTEdicion> getEdicionesTodas() {
		return edicionesTodas;
	}
	
	public String getImagen() {
		return imagen;
	}

	public boolean getFinalizado() {
		return finalizado;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public void setCategorias(List<String> categorias) {
		this.categorias = categorias;
	}

	public void setEdicionesAprobadas(List<DTEdicion> edicionesAprobadas) {
		this.edicionesAprobadas = edicionesAprobadas;
	}

	public void setEdicionesTodas(List<DTEdicion> edicionesTodas) {
		this.edicionesTodas = edicionesTodas;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public void setFinalizado(boolean finalizado) {
		this.finalizado = finalizado;
	}
}