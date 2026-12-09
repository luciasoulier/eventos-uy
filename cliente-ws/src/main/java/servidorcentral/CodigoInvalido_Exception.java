// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "CodigoInvalido", targetNamespace = "http://publicar.java.main/")
public class CodigoInvalido_Exception
    extends Exception
{

    private CodigoInvalido faultInfo;

    public CodigoInvalido_Exception(String message, CodigoInvalido faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public CodigoInvalido_Exception(String message, CodigoInvalido faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public CodigoInvalido getFaultInfo() {
        return faultInfo;
    }

}
