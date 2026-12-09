// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "IOException", targetNamespace = "http://publicar.java.main/")
public class IOException_Exception
    extends Exception
{

    private IOException faultInfo;

    public IOException_Exception(String message, IOException faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public IOException_Exception(String message, IOException faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public IOException getFaultInfo() {
        return faultInfo;
    }

}
