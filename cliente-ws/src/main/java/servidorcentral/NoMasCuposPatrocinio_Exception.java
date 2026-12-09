// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "NoMasCuposPatrocinio", targetNamespace = "http://publicar.java.main/")
public class NoMasCuposPatrocinio_Exception
    extends Exception
{

    private NoMasCuposPatrocinio faultInfo;

    public NoMasCuposPatrocinio_Exception(String message, NoMasCuposPatrocinio faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public NoMasCuposPatrocinio_Exception(String message, NoMasCuposPatrocinio faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public NoMasCuposPatrocinio getFaultInfo() {
        return faultInfo;
    }

}
