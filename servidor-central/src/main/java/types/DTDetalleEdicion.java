package types;

import java.time.LocalDate;
import java.util.List;

import servidorcentral.EstadoSolicitud;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTDetalleEdicion")
@XmlType(propOrder = { "nombre", "sigla", "pais", "ciudad", "fechaAlta", "fechaIni", "fechaFin", "imagen", "video", "estado", "organizador", "tiposRegistro", "registros", "patrocinios", "evento" })
public class DTDetalleEdicion {
	public DTDetalleEdicion() {
	}

	public DTDetalleEdicion(String nombre, String sigla, String pais, String ciudad, LocalDate fechaAlta2, LocalDate fechaIni2,
			LocalDate fechaFin2, DTUsuario organizador, String img, EstadoSolicitud estado, List<DTTipoRegistro> tiposReg,
			List<DTRegistro> regs, List<DTPatrocinio> pats, String video, DTEvento evento) {
		super();
		this.nombre = nombre;
		this.sigla = sigla;
		this.pais = pais;
		this.ciudad = ciudad;
		this.fechaAlta = fechaAlta2;
		this.fechaIni = fechaIni2;
		this.fechaFin = fechaFin2;
		this.imagen = img;
		this.estado = estado;
		this.organizador = organizador;
		this.tiposRegistro = tiposReg;
		this.registros = regs;
		this.patrocinios = pats;
		this.video = video;
		this.evento = evento;
	}
	
	private String nombre;
	private String sigla;
	private String pais;
	private String ciudad;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaAlta;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaIni;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaFin;
	private String imagen;
	private String video;
	private EstadoSolicitud estado;
	private DTUsuario organizador;
	private List<DTTipoRegistro> tiposRegistro;
	private List<DTRegistro> registros;
	private List<DTPatrocinio> patrocinios;
	private DTEvento evento;
	
	public String getNombre() {
		return nombre;
	}
	
	public String getSigla() {
		return sigla;
	}
	
	public String getPais() {
		return pais;
	}
	
	public String getCiudad() {
		return ciudad;
	}
	
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	
	public LocalDate getFechaIni() {
		return fechaIni;
	}
	
	public LocalDate getFechaFin() {
		return fechaFin;
	}
	
	public EstadoSolicitud getEstado() {
		return estado;
	}
	
	public DTUsuario getOrganizador() {
		return organizador;
	}
	
	public List<DTTipoRegistro> getTiposRegistro() {
		return tiposRegistro;
	}
	
	public List<DTRegistro> getRegistros() {
		return registros;
	}
	
	public List<DTPatrocinio> getPatrocinios() {
		return patrocinios;
	}
	
	public String getImagen() {
		return imagen;
	}
	
	public String getVideo() {
		return video;
	}

	public DTEvento getEvento() {
		return evento;
	}

	public void setEvento(DTEvento evento) {
		this.evento = evento;
	}

	// Setters requeridos por JAXB.
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public void setFechaIni(LocalDate fechaIni) {
		this.fechaIni = fechaIni;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public void setVideo(String video) {
		this.video = video;
	}

	public void setEstado(EstadoSolicitud estado) {
		this.estado = estado;
	}

	public void setOrganizador(DTUsuario organizador) {
		this.organizador = organizador;
	}

	public void setTiposRegistro(List<DTTipoRegistro> tiposRegistro) {
		this.tiposRegistro = tiposRegistro;
	}

	public void setRegistros(List<DTRegistro> registros) {
		this.registros = registros;
	}

	public void setPatrocinios(List<DTPatrocinio> patrocinios) {
		this.patrocinios = patrocinios;
	}
}