package servidorcentral;
import java.time.LocalDate;

import types.DTEdicion;
import types.DTRegistro;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "Registros")
public class Registro {
	public Registro(LocalDate fecha, float costo, TipoRegistro tipo, Asistente asis, Edicion edicion) {
		super();
		this.fecha = fecha;
		this.costo = costo;
		this.tipo = tipo;
		this.asistente = asis;
		this.edicion = edicion;
		this.asistio = false;
		this.id = new RegistroId(edicion.getId(), asis.getId());
	}
	
	public Registro() {};
	
	@EmbeddedId
	private RegistroId id;
	
	@Column(name= "fecha_registro", nullable = false)
	private LocalDate fecha;
	
	@Column(nullable = false)
	private float costo;
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@MapsId("idAsistente")
	@JoinColumn(name = "id_asistente", nullable = false)
	private Asistente asistente;
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@MapsId("idEdicion")
	@JoinColumn(name="id_edicion", nullable=false)
	private Edicion edicion;
	
	@Transient
	private TipoRegistro tipo;
	@Transient
	private boolean asistio;
	
	public String getNombreEdicion() {
		return tipo.getNombreEdicion();
	}
	
	public DTRegistro getDT() {
		DTEdicion dtedicion = edicion.getDT();
		return new DTRegistro(asistente.toDTUsuario(), fecha, tipo.getNombre(), costo, dtedicion, asistio);
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public float getCosto() {
		return costo;
	}
	public void setCosto(float costo) {
		this.costo = costo;
	}

	public TipoRegistro getTipo() {
		return tipo;
	}

	public void setTipo(TipoRegistro tipo) {
		this.tipo = tipo;
	}

	public Asistente getAsistente() {
		return asistente;
	}

	public void setAsistente(Asistente asistente) {
		this.asistente = asistente;
	}
	
	public Edicion getEdicion() {
		return edicion;
	}
	
	public void setAsistio(boolean asis) {
		this.asistio = asis;
	}
	
	public RegistroId getId() {
	    return id;
	}

	public void setId(RegistroId id) {
	    this.id = id;
	}
}
