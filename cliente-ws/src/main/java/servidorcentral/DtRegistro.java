// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtRegistro", propOrder = {
    "asistente",
    "fecha",
    "tipo",
    "costo",
    "edicion",
    "asistio"
})
public class DtRegistro {

    protected DtUsuario asistente;
    protected String fecha;
    protected String tipo;
    protected float costo;
    protected DtEdicion edicion;
    protected boolean asistio;

    public DtUsuario getAsistente() {
        return asistente;
    }

    public void setAsistente(DtUsuario value) {
        this.asistente = value;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String value) {
        this.fecha = value;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String value) {
        this.tipo = value;
    }

    public float getCosto() {
        return costo;
    }

    public void setCosto(float value) {
        this.costo = value;
    }

    public DtEdicion getEdicion() {
        return edicion;
    }

    public void setEdicion(DtEdicion value) {
        this.edicion = value;
    }

    public boolean isAsistio() {
        return asistio;
    }

    public void setAsistio(boolean value) {
        this.asistio = value;
    }

}
