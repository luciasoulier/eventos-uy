package types;

import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import servidorcentral.Edicion;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTOrganizador extends DTDetalleUsuario {
	private static final long serialVersionUID = 1L;

	public DTOrganizador(String nickname, String nombre, String email, String descripcion, String link, List<DTEdicion> aprobadas, List<DTEdicion> todas, String imagen, int cantSeguidos, int cantSeguidores, List<DTUsuario> seguidos, List<DTUsuario> seguidores) {
		super(nickname, nombre, email, imagen, seguidos, seguidores);
		this.descripcion = descripcion;
		this.link = link;
		this.edicionesAprobadas = aprobadas;
		this.edicionesTodas = todas;
	}
	
	public DTOrganizador() {
		super();
	}


	private String descripcion;
	private String link;
	private List<DTEdicion> edicionesAprobadas;
	private List<DTEdicion> edicionesTodas;
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public String getLink() {
		return link;
	}
	
	public List<DTEdicion> getEdicionesAprobadas() {
		return edicionesAprobadas;
	}
	
	public List<DTEdicion> getEdicionesTodas() {
		return edicionesTodas;
	}

}
