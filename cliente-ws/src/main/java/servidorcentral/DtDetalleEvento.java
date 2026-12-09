// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtDetalleEvento", propOrder = {
    "nombre",
    "sigla",
    "descripcion",
    "fechaAlta",
    "categorias",
    "edicionesAprobadas",
    "edicionesTodas",
    "imagen",
    "finalizado"
})
public class DtDetalleEvento {

    protected String nombre;
    protected String sigla;
    protected String descripcion;
    protected String fechaAlta;
    @XmlElement(nillable = true)
    protected List<String> categorias;
    @XmlElement(nillable = true)
    protected List<DtEdicion> edicionesAprobadas;
    @XmlElement(nillable = true)
    protected List<DtEdicion> edicionesTodas;
    protected String imagen;
    protected boolean finalizado;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String value) {
        this.sigla = value;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String value) {
        this.descripcion = value;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String value) {
        this.fechaAlta = value;
    }

    public List<String> getCategorias() {
        if (categorias == null) {
            categorias = new ArrayList<String>();
        }
        return this.categorias;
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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String value) {
        this.imagen = value;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean value) {
        this.finalizado = value;
    }

}
