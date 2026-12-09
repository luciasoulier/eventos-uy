package excepciones;

@SuppressWarnings("serial")
public class EmailYaExistente extends Exception {

	public EmailYaExistente(String mensaje) {
		super(mensaje);
	}
	
}