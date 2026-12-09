package servidorcentral;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Transient;

import types.DTDetalleEdicion;
import types.DTDetallePatrocinio;
import types.DTDetalleTipoRegistro;
import types.DTEdicion;
import types.DTEvento;
import types.DTPatrocinio;
import types.DTRegistro;
import types.DTTipoRegistro;

@Entity
@Table(name = "Ediciones_archivadas")
public class Edicion {
	public Edicion(String nombre, String sigla, LocalDate fechaIni2, LocalDate fechaFin2, String pais, String ciudad, LocalDate fechaAlta2, Organizador org, String img, String video, Evento evento) {
		super();
		this.nombre = nombre;
		this.sigla = sigla;
		this.fechaIni = fechaIni2;
		this.fechaFin = fechaFin2;
		this.fechaArchivo = LocalDate.now();
		this.nombreEvento = evento.getNombre();
		this.pais = pais;
		this.ciudad = ciudad;
		this.fechaAlta = fechaAlta2;
		this.imagen = img;
		this.organizador = org;
		this.registros = new ArrayList<Registro>();
		this.tiposRegistro = new HashMap<String, TipoRegistro>();
		this.estado = EstadoSolicitud.Ingresada;
		this.video = video;
		this.evento = evento;
	}
	
	public Edicion() {
		
	}
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false)
	private String nombre;
	
	@Column(nullable = false)
	private String sigla;
	
	@Column(nullable = false)
	private String ciudad;
	
	@Column(nullable = false)
	private String pais;
	
	@Column(name = "fecha_inicio",nullable = false)
	private LocalDate fechaIni;
	
	@Column(name = "fecha_fin",nullable = false)
	private LocalDate fechaFin;
	
	@Column(name = "fecha_creacion",nullable = false)
	private LocalDate fechaAlta;
	
	@Column(name = "fecha_archivo",nullable = false)
	private LocalDate fechaArchivo;
	
	@Column(name = "nombre_evento",nullable = false)
	private String nombreEvento;
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "id_organizador", nullable = false)
	private Organizador organizador;
	
	
	private String imagen;
	
	@OneToMany(mappedBy = "edicion", cascade = CascadeType.PERSIST)
	private List<Registro> registros;
	
	@Transient
	private Map<String, TipoRegistro> tiposRegistro;
	@Transient
	private EstadoSolicitud estado;
	@Transient
	private String video;
	@Transient
	private Evento evento;
	
		
	public TipoRegistro getTipoReg(String nombreRegistro) {
		TipoRegistro aux = tiposRegistro.get(nombreRegistro);
		if (aux != null) {
			return aux;
		} else {
			return null;
		}
	}
	
	public void agregarRegistro(Registro registro) {
		registros.add(registro);
	}
	
	public DTDetalleEdicion detalle() {
		List<DTTipoRegistro> tiposReg = new ArrayList<DTTipoRegistro>();
		List<DTRegistro> regs = new ArrayList<DTRegistro>();
		List<DTPatrocinio> pats = new ArrayList<DTPatrocinio>();
		
		for (TipoRegistro tr : tiposRegistro.values()) {
			tiposReg.add(tr.getDT());
			for (Patrocinio pat : tr.getPatrocinios()) {
				pats.add(pat.toDT());
			}
		}
		for (int i = 0; i < registros.size(); i++) {
			regs.add(registros.get(i).getDT());
		}
		DTEvento dtevento = evento.toDTEvento();
		return new DTDetalleEdicion(nombre, sigla, pais, ciudad, fechaAlta, fechaIni, fechaFin, organizador.toDTUsuario(), imagen, estado, tiposReg, regs, pats, video, dtevento);
	}
	
	public boolean altaTipoRegistro(String nombreTipoRegistro, String desc, float costo, int cupos) {
		if (!tiposRegistro.containsKey(nombreTipoRegistro)) {
			TipoRegistro tipoReg = new TipoRegistro(nombreTipoRegistro, desc, costo, cupos, this);
			tiposRegistro.put(tipoReg.getNombre(), tipoReg);
			return true;
		} else
			return false;
	}

	public List<DTPatrocinio> getPatrocinios() {
		List<DTPatrocinio> listaPatrocinio = new ArrayList<>();
		for (TipoRegistro tipoReg: this.tiposRegistro.values()) {
			 listaPatrocinio.addAll(tipoReg.getDTPatrocinios());
		}
		return listaPatrocinio;
	}
	
	public List<DTTipoRegistro> getDTTipoRegistros() {
		List<DTTipoRegistro> res = new ArrayList<DTTipoRegistro>();
		for (TipoRegistro t : tiposRegistro.values()) {
			res.add(t.getDT());
		}
		return res;
	}

	public DTDetallePatrocinio getDetallesPatrocinio(String codigoPatrocinio) {
		Patrocinio patrocinio = null;
		for (TipoRegistro tipoReg: tiposRegistro.values()) {
			patrocinio = tipoReg.existePatrocinio(codigoPatrocinio);
			if (patrocinio !=null) {
				break;
			}
		}
		return patrocinio.getDetalles();
	}
	
	public List<DTTipoRegistro> listarTiposRegistro() {
		List<DTTipoRegistro> ret = new ArrayList<DTTipoRegistro>();
		for (TipoRegistro tr : tiposRegistro.values()) {
			ret.add(tr.getDT());
		}
		return ret;
	}
	
	public DTDetalleTipoRegistro detalleTipoReg(String tipo) {
		TipoRegistro tipoReg = tiposRegistro.get(tipo);
		return tipoReg.detalle();
	}
	
	public DTEdicion getDT() {
		return new DTEdicion(nombre, ciudad, fechaAlta, imagen, estado, organizador.getNombre(), fechaFin);
	}
	
	public boolean estaTipoRegistro(String tipo) {
		for (TipoRegistro tr : tiposRegistro.values()) {
			if (tr.getNombre() == tipo) {
				return true;
			}
		}
		return false;
	}
	
	public void setFechaArchivo(LocalDate fecha){
		this.fechaArchivo = fecha;
	}
	
	public LocalDate getFechaArchivo(){
		return this.fechaArchivo;
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getSigla() {
		return sigla;
	}
	public LocalDate getFechaIni() {
		return fechaIni;
	}
	
	public LocalDate getFechaFin() {
		return fechaFin;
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

	public Organizador getOrganizador() {
		return organizador;
	}

	public List<Registro> getRegistros() {
		return registros;
	}

	public Map<String, TipoRegistro> getTiposRegistro() {
		return tiposRegistro;
	}
	
	public EstadoSolicitud getEstadoSolicitud() {
		return estado;
	}
	
	public void confirmarSol() {
		this.estado = EstadoSolicitud.Confirmada;
	}
	
	public void rechazarSol() {
		this.estado = EstadoSolicitud.Rechazada;
	}

	public void archivar() {
		this.estado = EstadoSolicitud.Archivada;
	}

	public String getImagen() {
		return imagen;
	}
	
	public Long getId() {
		return id;
	}
	
}

