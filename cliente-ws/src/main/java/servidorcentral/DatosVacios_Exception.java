// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "DatosVacios", targetNamespace = "http://publicar.java.main/")
public class DatosVacios_Exception
    extends Exception
{

    private DatosVacios faultInfo;

    public DatosVacios_Exception(String message, DatosVacios faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public DatosVacios_Exception(String message, DatosVacios faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public DatosVacios getFaultInfo() {
        return faultInfo;
    }

}
