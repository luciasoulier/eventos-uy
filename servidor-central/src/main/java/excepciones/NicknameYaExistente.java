package excepciones;

@SuppressWarnings("serial")
public class NicknameYaExistente extends Exception {

	public NicknameYaExistente(String mensaje) {
		super(mensaje);
	}
	
}
