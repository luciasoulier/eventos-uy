// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtAsistente", propOrder = {
    "apellido",
    "fechaNac",
    "registros",
    "institucion"
})
public class DtAsistente
    extends DtDetalleUsuario
{

    protected String apellido;
    protected String fechaNac;
    @XmlElement(nillable = true)
    protected List<DtRegistro> registros;
    protected DtInstitucion institucion;

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String value) {
        this.apellido = value;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String value) {
        this.fechaNac = value;
    }

    public List<DtRegistro> getRegistros() {
        if (registros == null) {
            registros = new ArrayList<DtRegistro>();
        }
        return this.registros;
    }

    public DtInstitucion getInstitucion() {
        return institucion;
    }

    public void setInstitucion(DtInstitucion value) {
        this.institucion = value;
    }

}
