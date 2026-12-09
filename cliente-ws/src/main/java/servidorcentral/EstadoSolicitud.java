// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "estadoSolicitud")
@XmlEnum
public enum EstadoSolicitud {

    @XmlEnumValue("Ingresada")
    INGRESADA("Ingresada"),
    @XmlEnumValue("Confirmada")
    CONFIRMADA("Confirmada"),
    @XmlEnumValue("Rechazada")
    RECHAZADA("Rechazada"),
    @XmlEnumValue("Archivada")
    ARCHIVADA("Archivada");
    private final String value;

    EstadoSolicitud(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static EstadoSolicitud fromValue(String v) {
        for (EstadoSolicitud c: EstadoSolicitud.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
