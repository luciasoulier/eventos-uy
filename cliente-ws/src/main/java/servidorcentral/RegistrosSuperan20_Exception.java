// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "RegistrosSuperan20", targetNamespace = "http://publicar.java.main/")
public class RegistrosSuperan20_Exception
    extends Exception
{

    private RegistrosSuperan20 faultInfo;

    public RegistrosSuperan20_Exception(String message, RegistrosSuperan20 faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public RegistrosSuperan20_Exception(String message, RegistrosSuperan20 faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public RegistrosSuperan20 getFaultInfo() {
        return faultInfo;
    }

}
