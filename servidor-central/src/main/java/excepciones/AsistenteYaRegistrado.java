package excepciones;

@SuppressWarnings("serial")
public class AsistenteYaRegistrado extends Exception {

	public AsistenteYaRegistrado(String mensaje) {
		super(mensaje);
	}
	
}