// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtEdicion", propOrder = {
    "nombre",
    "ciudad",
    "imagen",
    "fechaAlta",
    "estado",
    "organizador",
    "fin"
})
public class DtEdicion {

    protected String nombre;
    protected String ciudad;
    protected String imagen;
    protected LocalDate fechaAlta;
    @XmlSchemaType(name = "string")
    protected EstadoSolicitud estado;
    protected String organizador;
    protected String fin;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String value) {
        this.ciudad = value;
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

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud value) {
        this.estado = value;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String value) {
        this.organizador = value;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String value) {
        this.fin = value;
    }

}
