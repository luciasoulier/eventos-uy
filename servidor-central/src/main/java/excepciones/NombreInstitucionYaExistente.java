package excepciones;

@SuppressWarnings("serial")
public class NombreInstitucionYaExistente extends Exception {

	public NombreInstitucionYaExistente(String mensaje) {
		super(mensaje);
	}
	
}