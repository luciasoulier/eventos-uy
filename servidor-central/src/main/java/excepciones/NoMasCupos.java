package excepciones;

@SuppressWarnings("serial")
public class NoMasCupos extends Exception {

	public NoMasCupos(String mensaje) {
		super(mensaje);
	}
	
}