// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EdicionYaExistente", targetNamespace = "http://publicar.java.main/")
public class EdicionYaExistente_Exception
    extends Exception
{

    private EdicionYaExistente faultInfo;

    public EdicionYaExistente_Exception(String message, EdicionYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public EdicionYaExistente_Exception(String message, EdicionYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public EdicionYaExistente getFaultInfo() {
        return faultInfo;
    }

}
