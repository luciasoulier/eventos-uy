// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtEvento", propOrder = {
    "nombre",
    "descripcion",
    "imagen",
    "fechaAlta",
    "visitas"
})
public class DtEvento {

    protected String nombre;
    protected String descripcion;
    protected String imagen;
    protected LocalDate fechaAlta;
    protected int visitas;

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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String value) {
        this.imagen = value;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate value) {
        this.fechaAlta = value;
    }

    public int getVisitas() {
        return visitas;
    }

    public void setVisitas(int value) {
        this.visitas = value;
    }

}
