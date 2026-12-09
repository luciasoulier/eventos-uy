package excepciones;

@SuppressWarnings("serial")
public class UsuarioNoExisteExcepcion extends Exception {

	public UsuarioNoExisteExcepcion(String message) {
		super(message);
	}
}