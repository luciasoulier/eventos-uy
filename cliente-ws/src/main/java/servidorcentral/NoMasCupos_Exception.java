// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "NoMasCupos", targetNamespace = "http://publicar.java.main/")
public class NoMasCupos_Exception
    extends Exception
{

    private NoMasCupos faultInfo;

    public NoMasCupos_Exception(String message, NoMasCupos faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public NoMasCupos_Exception(String message, NoMasCupos faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public NoMasCupos getFaultInfo() {
        return faultInfo;
    }

}
