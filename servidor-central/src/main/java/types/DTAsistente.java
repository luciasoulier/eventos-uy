package types;

import java.time.LocalDate;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DTAsistente")
@XmlType(propOrder = { "apellido", "fechaNac", "registros", "institucion" })
public class DTAsistente extends DTDetalleUsuario {
	private static final long serialVersionUID = 1L;
	
	public DTAsistente() {
		super();
	}

	public DTAsistente(String nickname, String nombre, String email, String apellido, LocalDate fechaNac, List<DTRegistro> registros, DTInstitucion institucion, String imagen, int cantSeguidos, int cantSeguidores, List<DTUsuario> seguidos, List<DTUsuario> seguidores) {
		super(nickname, nombre, email, imagen, seguidos, seguidores);
		this.apellido = apellido;
		this.fechaNac = fechaNac;
		this.registros = registros;
		this.institucion = institucion;
	}
	
	private String apellido;
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaNac;
	private List<DTRegistro> registros;
	private DTInstitucion institucion;
	
	public String toString() {
		return this.getNombre() + " " + apellido + " (" + fechaNac + ")";
	}
	
	public String getApellido() {
		return apellido;
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public List<DTRegistro> getRegistros() {
		return registros;
	}
	
	public DTInstitucion getInstitucion() {
		return institucion;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public void setRegistros(List<DTRegistro> registros) {
		this.registros = registros;
	}

	public void setInstitucion(DTInstitucion institucion) {
		this.institucion = institucion;
	}
		
}
