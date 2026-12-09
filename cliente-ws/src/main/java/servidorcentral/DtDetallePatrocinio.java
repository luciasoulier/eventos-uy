// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtDetallePatrocinio", propOrder = {
    "fecha",
    "institucion",
    "nombreTipoRegistro",
    "codigo",
    "monto",
    "cantidad",
    "nivel"
})
public class DtDetallePatrocinio {

    protected String fecha;
    protected DtInstitucion institucion;
    protected String nombreTipoRegistro;
    protected String codigo;
    protected float monto;
    protected int cantidad;
    @XmlSchemaType(name = "string")
    protected NivelPatrocinio nivel;

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String value) {
        this.fecha = value;
    }

    public DtInstitucion getInstitucion() {
        return institucion;
    }

    public void setInstitucion(DtInstitucion value) {
        this.institucion = value;
    }

    public String getNombreTipoRegistro() {
        return nombreTipoRegistro;
    }

    public void setNombreTipoRegistro(String value) {
        this.nombreTipoRegistro = value;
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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int value) {
        this.cantidad = value;
    }

    public NivelPatrocinio getNivel() {
        return nivel;
    }

    public void setNivel(NivelPatrocinio value) {
        this.nivel = value;
    }

}
