package excepciones;

@SuppressWarnings("serial")
public class PatrocinioYaExistente extends Exception {

	public PatrocinioYaExistente(String mensaje) {
		super(mensaje);
	}
	
}