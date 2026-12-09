// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "Fault", targetNamespace = "http://publicar.java.main/")
public class Fault_Exception
    extends Exception
{

    private Fault faultInfo;

    public Fault_Exception(String message, Fault faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public Fault_Exception(String message, Fault faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public Fault getFaultInfo() {
        return faultInfo;
    }

}
