package types;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTPatrocinio {
	private DTInstitucion institucion;
	private String codigo;
	private float monto;
	
	public DTPatrocinio(DTInstitucion institucion, String codigo2, float monto) {
		super();
		this.institucion = institucion;
		this.codigo = codigo2;
		this.monto = monto;
	}
	
	 public DTPatrocinio() {
	 }
	
	public String toString() {
		return codigo + " (" + institucion.getNombre() + ", monto: $" + monto + ")";
	}

	public DTInstitucion getInstitucion() {
		return institucion;
	}

	public String getCodigo() {
		return codigo;
	}

	public float getMonto() {
		return monto;
	}
}
