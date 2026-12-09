// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtTipoRegistro", propOrder = {
    "nombre",
    "desc",
    "cupos",
    "costo",
    "edicion"
})
public class DtTipoRegistro {

    protected String nombre;
    protected String desc;
    protected int cupos;
    protected float costo;
    protected String edicion;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String value) {
        this.desc = value;
    }

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int value) {
        this.cupos = value;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float value) {
        this.costo = value;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String value) {
        this.edicion = value;
    }

}
