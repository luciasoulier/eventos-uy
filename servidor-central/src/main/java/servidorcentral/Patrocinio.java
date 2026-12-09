package servidorcentral;

import java.time.LocalDate;
import types.DTDetallePatrocinio;
import types.DTPatrocinio;

public class Patrocinio {

	private LocalDate fecha;
	private float monto;
	private int cant;
	private int usados;
	private String codigo;
	private NivelPatrocinio nivel;
	private TipoRegistro tipoRegistro;
	private Institucion institucion;
	
	public Patrocinio(Institucion institucion, LocalDate fecha2, float monto, int cant, String codigo, NivelPatrocinio nivel, TipoRegistro tipo) {
		super();
		this.institucion = institucion;
		if (fecha2 == null) {
			fecha2 = LocalDate.now();
		}
		this.fecha = fecha2;
		this.usados = 0;
		this.monto = monto;
		this.cant = cant;
		this.codigo = codigo;
		this.nivel = nivel;
		this.tipoRegistro = tipo;
	}

	public DTPatrocinio toDT() {
		return new DTPatrocinio(institucion.toDTInstitucion(), codigo, monto);
	}

	public DTDetallePatrocinio getDetalles() {
		return new DTDetallePatrocinio(fecha, institucion.toDTInstitucion(), codigo, monto, cant, nivel, tipoRegistro.getNombre());
	}
	
	public boolean patrocinaEdicion(String nombreEdicion) {
		return tipoRegistro.registraEdicion(nombreEdicion);
	}

	public String getCodigo() {
		return codigo;
	}
	
	public int getUsados() {
		return usados;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public float getMonto() {
		return monto;
	}

	public int getCant() {
		return cant;
	}

	public NivelPatrocinio getNivel() {
		return nivel;
	}

	public TipoRegistro getTipoRegistro() {
		return tipoRegistro;
	}

	public Institucion getInstitucion() {
		return institucion;
	}	
	
	public void setUsados(int usadosNuevo) {
		this.usados = usadosNuevo;
	}
}
