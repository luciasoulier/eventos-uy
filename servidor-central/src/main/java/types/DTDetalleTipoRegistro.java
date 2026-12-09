package types;

import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class DTDetalleTipoRegistro {
	public DTDetalleTipoRegistro(String nombre, String desc, float costo, int cupos, int vendidos, String edicion,
			List<DTPatrocinio> patrocinios) {
		super();
		this.nombre = nombre;
		this.desc = desc;
		this.costo = costo;
		this.cupos = cupos;
		this.vendidos = vendidos;
		this.edicion = edicion;
		this.patrocinios = patrocinios;
	}
	
	public DTDetalleTipoRegistro() {
	}
	
	private String nombre;
	private String desc;
	private float costo;
	private int cupos;
	private int vendidos;
	private String edicion;
	private List<DTPatrocinio> patrocinios;
	
	public String getNombre() {
		return nombre;
	}
	
	public String getDesc() {
		return desc;
	}
	
	public float getCosto() {
		return costo;
	}
	
	public int getCupos() {
		return cupos;
	}
	
	public int getVendidos() {
		return vendidos;
	}
	
	public String getEdicion() {
		return edicion;
	}
	
	public List<DTPatrocinio> getPatrocinios() {
		return patrocinios;
	}
	
}
