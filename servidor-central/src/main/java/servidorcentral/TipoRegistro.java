package servidorcentral;
import java.util.ArrayList;
import java.util.List;

import types.DTDetalleTipoRegistro;
import types.DTPatrocinio;
import types.DTTipoRegistro;


public class TipoRegistro {
	public TipoRegistro(String nombre, String desc, float costo, int cupos, Edicion edicion) {
		super();
		this.nombre = nombre;
		this.desc = desc;
		this.costo = costo;
		this.cupos = cupos;
		this.vendidos = 0;
		this.edicion = edicion;
		this.patrocinios = new ArrayList<Patrocinio>();
	}
	
	private String nombre;
	private String desc;
	private float costo;
	private int cupos;
	private int vendidos;
	private Edicion edicion;
	private List<Patrocinio> patrocinios;
	
	public String getNombreEdicion() {
		return edicion.getNombre();
	}
	
	public DTTipoRegistro getDT() {
		return new DTTipoRegistro(nombre, desc, edicion.getNombre() , cupos, costo);
	}
	
	public boolean registraEdicion(String nombreEdicion) {
		return nombreEdicion.equals(edicion.getNombre());
	}
	
	public DTDetalleTipoRegistro detalle() {
		List<DTPatrocinio> pats = new ArrayList<DTPatrocinio>();
		for (int i = 0; i < patrocinios.size(); i++) {
			pats.add(patrocinios.get(i).toDT());
		}
		return new DTDetalleTipoRegistro(nombre, desc, costo, cupos, vendidos, edicion.getNombre(), pats);
	}
	
	public List<DTPatrocinio> getDTPatrocinios(){
		List<DTPatrocinio> ret = new ArrayList<>();
		for (Patrocinio p: patrocinios) {
			ret.add(p.toDT());
		}
		return ret;
	}

	public Patrocinio existePatrocinio(String codigoPatrocinio) {
		Patrocinio ret = null;
		for (Patrocinio p: patrocinios) {
			if (p.getCodigo().equals(codigoPatrocinio)) {
				ret = p;
				break;
			}
		}
		return ret;
	}
	
	public void agregarPatrocinio(Patrocinio patrocinio) {
		patrocinios.add(patrocinio);
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public float getCosto() {
		return costo;
	}
	public void setCosto(float costo) {
		this.costo = costo;
	}
	public int getCupos() {
		return cupos;
	}
	public void setCupos(int cupos) {
		this.cupos = cupos;
	}
	public int getVendidos() {
		return vendidos;
	}
	public void setVendidos(int vendidos) {
		this.vendidos = vendidos;
	}
	public boolean nuevaVenta() {
		return false;
	}

	public Edicion getEdicion() {
		return edicion;
	}

	public void setEdicion(Edicion edicion) {
		this.edicion = edicion;
	}

	public List<Patrocinio> getPatrocinios() {
		return patrocinios;
	}

	public void setPatrocinios(List<Patrocinio> patrocinios) {
		this.patrocinios = patrocinios;
	}
}
