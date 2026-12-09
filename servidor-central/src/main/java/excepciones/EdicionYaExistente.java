package excepciones;

@SuppressWarnings("serial")
public class EdicionYaExistente extends Exception {

	public EdicionYaExistente(String mensaje) {
		super(mensaje);
	}
	
}