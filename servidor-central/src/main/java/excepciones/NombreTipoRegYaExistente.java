package excepciones;

@SuppressWarnings("serial")
public class NombreTipoRegYaExistente extends Exception {

	public NombreTipoRegYaExistente(String mensaje) {
		super(mensaje);
	}
	
}