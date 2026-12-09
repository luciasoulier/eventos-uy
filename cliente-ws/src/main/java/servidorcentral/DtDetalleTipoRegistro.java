// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtDetalleTipoRegistro", propOrder = {
    "nombre",
    "desc",
    "costo",
    "cupos",
    "vendidos",
    "edicion",
    "patrocinios"
})
public class DtDetalleTipoRegistro {

    protected String nombre;
    protected String desc;
    protected float costo;
    protected int cupos;
    protected int vendidos;
    protected String edicion;
    @XmlElement(nillable = true)
    protected List<DtPatrocinio> patrocinios;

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

    public float getCosto() {
        return costo;
    }

    public void setCosto(float value) {
        this.costo = value;
    }

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int value) {
        this.cupos = value;
    }

    public int getVendidos() {
        return vendidos;
    }

    public void setVendidos(int value) {
        this.vendidos = value;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String value) {
        this.edicion = value;
    }

    public List<DtPatrocinio> getPatrocinios() {
        if (patrocinios == null) {
            patrocinios = new ArrayList<DtPatrocinio>();
        }
        return this.patrocinios;
    }

}
