// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "NombreTipoRegYaExistente", targetNamespace = "http://publicar.java.main/")
public class NombreTipoRegYaExistente_Exception
    extends Exception
{

    private NombreTipoRegYaExistente faultInfo;

    public NombreTipoRegYaExistente_Exception(String message, NombreTipoRegYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public NombreTipoRegYaExistente_Exception(String message, NombreTipoRegYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public NombreTipoRegYaExistente getFaultInfo() {
        return faultInfo;
    }

}
