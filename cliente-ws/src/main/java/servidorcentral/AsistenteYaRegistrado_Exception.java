// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "AsistenteYaRegistrado", targetNamespace = "http://publicar.java.main/")
public class AsistenteYaRegistrado_Exception
    extends Exception
{

    private AsistenteYaRegistrado faultInfo;

    public AsistenteYaRegistrado_Exception(String message, AsistenteYaRegistrado faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public AsistenteYaRegistrado_Exception(String message, AsistenteYaRegistrado faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public AsistenteYaRegistrado getFaultInfo() {
        return faultInfo;
    }

}
