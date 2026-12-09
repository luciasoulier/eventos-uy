package excepciones;

import jakarta.xml.ws.WebFault;

@WebFault(name = "Fault")
public class Fault extends Exception {

    private static final long serialVersionUID = 1L;

    public Fault(String message) {
        super(message);
    }
}

