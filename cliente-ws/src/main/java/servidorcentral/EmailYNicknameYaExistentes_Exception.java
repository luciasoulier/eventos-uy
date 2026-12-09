// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "EmailYNicknameYaExistentes", targetNamespace = "http://publicar.java.main/")
public class EmailYNicknameYaExistentes_Exception
    extends Exception
{

    private EmailYNicknameYaExistentes faultInfo;

    public EmailYNicknameYaExistentes_Exception(String message, EmailYNicknameYaExistentes faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public EmailYNicknameYaExistentes_Exception(String message, EmailYNicknameYaExistentes faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public EmailYNicknameYaExistentes getFaultInfo() {
        return faultInfo;
    }

}
