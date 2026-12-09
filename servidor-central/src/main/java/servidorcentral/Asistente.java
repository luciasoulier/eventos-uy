package servidorcentral;

import java.time.LocalDate;

import types.DTAsistente;
import types.DTRegistro;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@PrimaryKeyJoinColumn(name = "id_usuario")
@Table(name = "Asistentes")
public class Asistente extends Usuario {
	
	@Column(name="apellido", nullable=false)
	private String apellido;
	@Column(name="nacimiento", nullable=false)
	private LocalDate nacimiento;
	
	@OneToMany(mappedBy = "asistente", cascade = CascadeType.PERSIST)
	private List<Registro> registros;
	
	@Column(name="institucion", nullable = true)
	private String nombreInstitucion;
	
	@Transient
	private Institucion institucion;
	
	public Asistente() {};
	
	
	public Asistente(String nickname, String nombre, String email, String imagen, String contr, String apellido, LocalDate nacimiento, Institucion institucion) {
		super(nickname, nombre, email, imagen, contr);
		this.apellido = apellido;
		this.nacimiento = nacimiento;
		this.institucion = institucion;
		this.nombreInstitucion = institucion != null ? institucion.getNombre(): null;
		this.registros = new ArrayList<Registro>();
	}
	
	public DTAsistente toDTDetalle() {
		List<DTRegistro> dtregs = new ArrayList<DTRegistro>();
		if (!registros.isEmpty()) {
			for (Registro r: registros){
				dtregs.add(r.getDT());
			}	
		}
		
		if (this.institucion == null) {
			return new DTAsistente(this.getNickname(), this.getNombre(), this.getEmail(), this.apellido, this.nacimiento, dtregs, null, this.getImagen(), this.getSeguidos().size(), this.getSeguidores().size(), this.getSeguidos(), this.getSeguidores());
		}else {
		return new DTAsistente(this.getNickname(), this.getNombre(), this.getEmail(), this.apellido, this.nacimiento, dtregs, this.institucion.toDTInstitucion(), this.getImagen(), this.getSeguidos().size(), this.getSeguidores().size(), this.getSeguidos(), this.getSeguidores());
		}
}
	
	public boolean estaRegistradoEdicion(String nombreEdicion) {
		boolean esta = false;
		for (int i = 0; i < registros.size() && !esta; i++) {
			esta = registros.get(i).getNombreEdicion().equals(nombreEdicion);
		}
		return esta;
	}
	
	public DTRegistro getDTRegistroEdicion(String nombreEdicion) {
		Registro reg = null;
		for (int i = 0; i < registros.size() && reg == null; i++) {
			if (registros.get(i).getNombreEdicion().equals(nombreEdicion)) {
				reg = registros.get(i);
			}
		}
		if (reg == null) {
			return null;
		} else {
			return reg.getDT();
		}
	}
	
	public Registro getRegistro(String nombreEdicion) {
		Registro reg = null;
		for (int i = 0; i < registros.size() && reg == null; i++) {
			if (registros.get(i).getNombreEdicion().equals(nombreEdicion)) {
				reg = registros.get(i);
			}
		}
		if (reg == null) {
			return null;
		} else {
			return reg;
		}
	}
	
	public Registro altaRegistro(LocalDate fecha, TipoRegistro tipoReg, boolean tieneCodigo, Edicion edicion) {
		Registro reg;
		if (tieneCodigo) {
			reg = new Registro(fecha, 0, tipoReg, this, edicion);
		} else {
			reg = new Registro(fecha, tipoReg.getCosto(), tipoReg, this, edicion);			
		}
		registros.add(reg);
		return reg;
	}
	
	public List<DTRegistro> listarRegistros() {
		List<DTRegistro> regs = new ArrayList<DTRegistro>();
		for (Registro r: registros) {
			regs.add(r.getDT());
		}
		return regs;
	}
	
	public DTRegistro getDTRegistroTipo(String tipo) {
		int indice = 0;
		while (indice < registros.size() && registros.get(indice).getTipo().getNombre() != tipo) {
			indice++;
		}
		return registros.get(indice).getDT();
	}
	
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public LocalDate getNacimiento() {
		return nacimiento;
	}
	public void setNacimiento(LocalDate nacimiento) {
		this.nacimiento = nacimiento;
	}
	public Institucion getInstitucion() {
		return institucion;
	}
	public void setInstitucion(Institucion institucion) {
		this.institucion = institucion;
	}
	public List<Registro> getRegistros() {
		return registros;
	}
	public void setRegistros(List<Registro> registros) {
		this.registros = registros;
	}
	
}
