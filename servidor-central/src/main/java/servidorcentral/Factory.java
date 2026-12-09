package servidorcentral;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Factory {
	private Factory() {
		super();
	}
	private static Factory instance = null;
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("ManagerPersistencia");

	
	public static Factory getInstance() {
		if (instance == null){
			instance = new Factory();
		}
		return instance;
	}
	
	public static IControladorEvento getIControladorEvento() {
		return new ControladorEvento(emf);
	}
	
	public static IControladorInstitucion getIControladorInstitucion() {
		return new ControladorInstitucion();
	}
	
	public static IControladorUsuario getIControladorUsuario() {
        return new ControladorUsuario();
    }
}
