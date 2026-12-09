// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EmailYaExistente", targetNamespace = "http://publicar.java.main/")
public class EmailYaExistente_Exception
    extends Exception
{

    private EmailYaExistente faultInfo;

    public EmailYaExistente_Exception(String message, EmailYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public EmailYaExistente_Exception(String message, EmailYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public EmailYaExistente getFaultInfo() {
        return faultInfo;
    }

}
