// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UsuarioIncorrectoMovilExcepcion", targetNamespace = "http://publicar.java.main/")
public class UsuarioIncorrectoMovilExcepcion_Exception
    extends Exception
{

    private UsuarioIncorrectoMovilExcepcion faultInfo;

    public UsuarioIncorrectoMovilExcepcion_Exception(String message, UsuarioIncorrectoMovilExcepcion faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public UsuarioIncorrectoMovilExcepcion_Exception(String message, UsuarioIncorrectoMovilExcepcion faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public UsuarioIncorrectoMovilExcepcion getFaultInfo() {
        return faultInfo;
    }

}
