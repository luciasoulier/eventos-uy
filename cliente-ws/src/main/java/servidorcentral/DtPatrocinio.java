// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtPatrocinio", propOrder = {
    "institucion",
    "codigo",
    "monto"
})
public class DtPatrocinio {

    protected DtInstitucion institucion;
    protected String codigo;
    protected float monto;

    public DtInstitucion getInstitucion() {
        return institucion;
    }

    public void setInstitucion(DtInstitucion value) {
        this.institucion = value;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String value) {
        this.codigo = value;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float value) {
        this.monto = value;
    }

}
