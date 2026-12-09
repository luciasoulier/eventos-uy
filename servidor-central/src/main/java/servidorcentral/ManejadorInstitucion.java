package servidorcentral;
import java.util.Map;
import java.util.TreeMap;

public class ManejadorInstitucion {
	private ManejadorInstitucion() {
		super();
		instituciones = new TreeMap<String, Institucion>();
	}

	private static ManejadorInstitucion instance = null;
	private Map<String, Institucion> instituciones;
	
	public static ManejadorInstitucion getInstance() {
		if (instance == null){
			instance = new ManejadorInstitucion();
		}
		return instance;
	}
	
	public Institucion getInstitucion(String nombre) {
		return instituciones.get(nombre);
	}
	
	public void agregarInstitucion(Institucion ins) {
		instituciones.put(ins.getNombre(), ins);
	}
	
	public void eliminarInstitucion(String ins) {
		instituciones.remove(ins);
	}
	
	public Map<String, Institucion> getInstituciones() {
		return instituciones;
	}
		
	public boolean existeInstitucion(String nombre) {
		return instituciones.containsKey(nombre);
	}
}