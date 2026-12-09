// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "NombreInstitucionYaExistente", targetNamespace = "http://publicar.java.main/")
public class NombreInstitucionYaExistente_Exception
    extends Exception
{

    private NombreInstitucionYaExistente faultInfo;

    public NombreInstitucionYaExistente_Exception(String message, NombreInstitucionYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public NombreInstitucionYaExistente_Exception(String message, NombreInstitucionYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public NombreInstitucionYaExistente getFaultInfo() {
        return faultInfo;
    }

}
