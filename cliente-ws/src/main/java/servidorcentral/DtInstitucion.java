// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtInstitucion", propOrder = {
    "nombre",
    "descripcion",
    "web",
    "img"
})
public class DtInstitucion {

    protected String nombre;
    protected String descripcion;
    protected String web;
    protected String img;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String value) {
        this.descripcion = value;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String value) {
        this.web = value;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String value) {
        this.img = value;
    }

}
