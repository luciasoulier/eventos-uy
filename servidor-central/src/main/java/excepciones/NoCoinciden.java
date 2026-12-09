package excepciones;

@SuppressWarnings("serial")
public class NoCoinciden extends Exception {
	public NoCoinciden(String mensaje) {
			super(mensaje);
	}
}