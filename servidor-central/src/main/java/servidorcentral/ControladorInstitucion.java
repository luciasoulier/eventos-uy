package servidorcentral;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import types.DTDetallePatrocinio;
import types.DTEdicion;
import types.DTEvento;
import types.DTInstitucion;
import types.DTPatrocinio;
import types.DTTipoRegistro;

import excepciones.NombreInstitucionYaExistente;
import excepciones.PatrocinioYaExistente;
import excepciones.RegistrosSuperan20;

public class ControladorInstitucion implements IControladorInstitucion {
	public ControladorInstitucion() {
		super();
	}
	
	public void altaInstitucion(String nombre, String desc, String web, String img) throws NombreInstitucionYaExistente {
	    ManejadorInstitucion manejadorInstitucion = ManejadorInstitucion.getInstance();
	    if (manejadorInstitucion.existeInstitucion(nombre)) {
	        throw new NombreInstitucionYaExistente("Ya existe una institución con ese nombre");
	    } else {
	    	if (img.equals(""))
	    		img = "institucionGral.jpg";
	        Institucion inst = new Institucion(nombre, desc, web, img);
	        manejadorInstitucion.agregarInstitucion(inst);
	    }
	}
	
	public List<DTTipoRegistro> listarTiposRegistroEdicion(String nombre) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edi = manejadorEvento.getEdicion(nombre);
		return edi.getDTTipoRegistros();
	}
	
	public List<DTEvento> listarEventos(){
		IControladorEvento contrEvento = Factory.getIControladorEvento();
		return contrEvento.listarEventos();
	}
	
	public List<DTEdicion> listarEdicionesEvento(String nombreEvento){
		IControladorEvento contrEvento = Factory.getIControladorEvento();
		return contrEvento.listarEdicionesEvento(nombreEvento);
	}
	
	
	public List<DTPatrocinio> listarPatrociniosEdicion(String nombreEdicion){
		IControladorEvento contrEvento = Factory.getIControladorEvento();
		return contrEvento.listarPatrociniosEdicion(nombreEdicion);
	}
	
	
	public DTDetallePatrocinio consultaPatrocinio(String nombreEdicion, String codigoPatrocinio){
		IControladorEvento contrEvento = Factory.getIControladorEvento();
		return contrEvento.consultaPatrocinio(nombreEdicion, codigoPatrocinio);
	}
	
	public Institucion getInstitucion(String nombre) {
		ManejadorInstitucion manejadorInstitucion = ManejadorInstitucion.getInstance();
		return manejadorInstitucion.getInstitucion(nombre);
	}
	
	public List<DTInstitucion> listarInstituciones() {
		ManejadorInstitucion manejadorInstitucion = ManejadorInstitucion.getInstance();
		List<DTInstitucion> res = new ArrayList<DTInstitucion>();
		for (Institucion ins : manejadorInstitucion.getInstituciones().values()) {
			res.add(ins.toDTInstitucion());
		}
		return res;
	}
	
	public void altaPatrocinio(String nombreEdicion, String nombreInstitucion, NivelPatrocinio nivel, float monto, String nombreTipoRegistro, int cant, String codigo, LocalDate fecha) throws PatrocinioYaExistente, RegistrosSuperan20{		
		// La institución no puede tener otro patrocinio en esta edición.
		ManejadorInstitucion manejadorInstitucion = ManejadorInstitucion.getInstance();
		Institucion institucion = manejadorInstitucion.getInstitucion(nombreInstitucion);
		if (institucion.existePatrocinioEdicion(nombreEdicion)) {
			throw new PatrocinioYaExistente("La institucion ya otorgo un patrocinio a esta edicion");
		}
		// Los registros gratuitos no pueden superar el 20% del monto otorgado.
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		Edicion edi = manejadorEvento.getEdicion(nombreEdicion);
		TipoRegistro tipoReg = edi.getTipoReg(nombreTipoRegistro);
		if (tipoReg.getCosto() * cant > monto/5) {
			throw new RegistrosSuperan20("Los registros gratuitos superan el 20% del aporte");
		}
		Patrocinio patrocinio = new Patrocinio(institucion, fecha, monto, cant, codigo, nivel, tipoReg);
		institucion.agregarPatrocinio(patrocinio);
		tipoReg.agregarPatrocinio(patrocinio);
	}
}
