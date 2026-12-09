package excepciones;

@SuppressWarnings("serial")
public class RegistrosSuperan20 extends Exception {

	public RegistrosSuperan20(String mensaje) {
		super(mensaje);
	}
	
}