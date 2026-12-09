// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtOrganizador", propOrder = {
    "descripcion",
    "link",
    "edicionesAprobadas",
    "edicionesTodas"
})
public class DtOrganizador
    extends DtDetalleUsuario
{

    protected String descripcion;
    protected String link;
    @XmlElement(nillable = true)
    protected List<DtEdicion> edicionesAprobadas;
    @XmlElement(nillable = true)
    protected List<DtEdicion> edicionesTodas;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String value) {
        this.descripcion = value;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String value) {
        this.link = value;
    }

    public List<DtEdicion> getEdicionesAprobadas() {
        if (edicionesAprobadas == null) {
            edicionesAprobadas = new ArrayList<DtEdicion>();
        }
        return this.edicionesAprobadas;
    }

    public List<DtEdicion> getEdicionesTodas() {
        if (edicionesTodas == null) {
            edicionesTodas = new ArrayList<DtEdicion>();
        }
        return this.edicionesTodas;
    }

}
