// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.ws.WebFault;

@WebFault(name = "NicknameYaExistente", targetNamespace = "http://publicar.java.main/")
public class NicknameYaExistente_Exception
    extends Exception
{

    private NicknameYaExistente faultInfo;

    public NicknameYaExistente_Exception(String message, NicknameYaExistente faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public NicknameYaExistente_Exception(String message, NicknameYaExistente faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }

    public NicknameYaExistente getFaultInfo() {
        return faultInfo;
    }

}
