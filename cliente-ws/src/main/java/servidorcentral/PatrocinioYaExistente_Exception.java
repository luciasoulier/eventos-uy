// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "PatrocinioYaExistente", targetNamespace = "http://publicar.java.main/")
public class PatrocinioYaExistente_Exception
    extends Exception
{

    private PatrocinioYaExistente faultInfo;

    public PatrocinioYaExistente_Exception(String message, PatrocinioYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public PatrocinioYaExistente_Exception(String message, PatrocinioYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public PatrocinioYaExistente getFaultInfo() {
        return faultInfo;
    }

}
