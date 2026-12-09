// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UsuarioOrganizadorMovilExcepcion", targetNamespace = "http://publicar.java.main/")
public class UsuarioOrganizadorMovilExcepcion_Exception
    extends Exception
{

    private UsuarioOrganizadorMovilExcepcion faultInfo;

    public UsuarioOrganizadorMovilExcepcion_Exception(String message, UsuarioOrganizadorMovilExcepcion faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public UsuarioOrganizadorMovilExcepcion_Exception(String message, UsuarioOrganizadorMovilExcepcion faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public UsuarioOrganizadorMovilExcepcion getFaultInfo() {
        return faultInfo;
    }

}
