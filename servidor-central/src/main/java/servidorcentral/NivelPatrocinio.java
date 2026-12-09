package servidorcentral;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "NivelPatrocinio")
@XmlEnum
public enum NivelPatrocinio {

    @XmlEnumValue("Platino")
    PLATINO("Platino"),

    @XmlEnumValue("Oro")
    ORO("Oro"),

    @XmlEnumValue("Plata")
    PLATA("Plata"),

    @XmlEnumValue("Bronce")
    BRONCE("Bronce");

    private final String value;

    NivelPatrocinio(String v) {
        value = v;
    }

    /** Valor que se usa en el XML. */
    public String value() {
        return value;
    }

    /** Convierte el valor del XML al enum. */
    public static NivelPatrocinio fromValue(String v) {
        for (NivelPatrocinio c : NivelPatrocinio.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}
