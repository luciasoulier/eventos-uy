package types;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTTipoRegistro {
	private String nombre;
	private String desc;
	private int cupos;
	private float costo;
	private String edicion;
	
	public DTTipoRegistro(String nombre, String desc, String edicion, int cupos, float costo) {
		super();
		this.nombre = nombre;
		this.desc = desc;
		this.cupos = cupos;
		this.costo = costo;
		this.setEdicion(edicion);
		
	}

	@Override
	public String toString() {
		return nombre + ": " + desc + " ($" + costo + ", cupos: " + cupos + ")";
	}

	public String getNombre() {
		return nombre;
	}

	public String getDesc() {
		return desc;
	}

	public int getCupos() {
		return cupos;
	}

	public float getCosto() {
		return costo;
	}

	public String getEdicion() {
		return edicion;
	}

	public void setEdicion(String edicion) {
		this.edicion = edicion;
	}	
}
