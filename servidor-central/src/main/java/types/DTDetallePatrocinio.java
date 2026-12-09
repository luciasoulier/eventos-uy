package types;

import java.time.LocalDate;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import servidorcentral.NivelPatrocinio;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTDetallePatrocinio")
@XmlType(propOrder = { "fecha", "institucion", "nombreTipoRegistro", "codigo", "monto", "cantidad", "nivel" })
public class DTDetallePatrocinio {
	public DTDetallePatrocinio() {
	}

	public DTDetallePatrocinio(LocalDate fecha2, DTInstitucion institucion, String codigo2, float monto, int cantidad,
			NivelPatrocinio nivel, String nombreTipoRegistro) {
		super();
		this.fecha = fecha2;
		this.institucion = institucion;
		this.codigo = codigo2;
		this.monto = monto;
		this.cantidad = cantidad;
		this.nivel = nivel;
		this.nombreTipoRegistro = nombreTipoRegistro;
	}
	
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fecha;
	private DTInstitucion institucion;
	private String nombreTipoRegistro;
	private String codigo;
	private float monto;
	private int cantidad;
	private NivelPatrocinio nivel;
	
	public String toString() {
		return "Codigo: " + codigo + "\n" +
				"Institucion: " + institucion.getNombre() + "\n" +
				"Monto: " + monto + "\n" +
				"Cantidad: " + cantidad + "\n" +
				"Nivel: " + nivel + "\n" +
				"Tipo de registro: " + nombreTipoRegistro + "\n" +
				"Fecha de alta: " + fecha + "\n";
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	
	public String getNombreInstitucion() {
		return institucion != null ? institucion.getNombre() : null;
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public float getMonto() {
		return monto;
	}
	
	public int getCantidad() {
		return cantidad;
	}
	
	public NivelPatrocinio getNivel() {
		return nivel;
	}
	
	public String getNombreTipoRegistro() {
		return nombreTipoRegistro;
	}
	
	public DTInstitucion getInstitucion() {
		return institucion;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public void setInstitucion(DTInstitucion institucion) {
		this.institucion = institucion;
	}

	public void setNombreTipoRegistro(String nombreTipoRegistro) {
		this.nombreTipoRegistro = nombreTipoRegistro;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public void setMonto(float monto) {
		this.monto = monto;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public void setNivel(NivelPatrocinio nivel) {
		this.nivel = nivel;
	}
	
}