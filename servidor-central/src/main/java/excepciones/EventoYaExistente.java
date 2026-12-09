package excepciones;

@SuppressWarnings("serial")
public class EventoYaExistente extends Exception {

	public EventoYaExistente(String mensaje) {
		super(mensaje);
	}
	
}