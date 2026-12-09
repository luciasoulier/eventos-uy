package excepciones;

@SuppressWarnings("serial")
public class EmailYNicknameYaExistentes extends Exception {

	public EmailYNicknameYaExistentes(String mensaje) {
		super(mensaje);
	}
	
}