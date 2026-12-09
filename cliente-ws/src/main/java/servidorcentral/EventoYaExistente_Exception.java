// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EventoYaExistente", targetNamespace = "http://publicar.java.main/")
public class EventoYaExistente_Exception
    extends Exception
{

    private EventoYaExistente faultInfo;

    public EventoYaExistente_Exception(String message, EventoYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public EventoYaExistente_Exception(String message, EventoYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public EventoYaExistente getFaultInfo() {
        return faultInfo;
    }

}
