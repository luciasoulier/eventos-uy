// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtDetalleUsuario", propOrder = {
    "nickname",
    "nombre",
    "email",
    "imagen",
    "seguidor",
    "seguido"
})
@XmlSeeAlso({
    DtAsistente.class,
    DtOrganizador.class
})
public class DtDetalleUsuario {

    protected String nickname;
    protected String nombre;
    protected String email;
    protected String imagen;
    protected List<DtUsuario> seguidor;
    protected List<DtUsuario> seguido;

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String value) {
        this.nickname = value;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String value) {
        this.nombre = value;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String value) {
        this.email = value;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String value) {
        this.imagen = value;
    }

    public List<DtUsuario> getSeguidor() {
        if (seguidor == null) {
            seguidor = new ArrayList<DtUsuario>();
        }
        return this.seguidor;
    }

    public List<DtUsuario> getSeguido() {
        if (seguido == null) {
            seguido = new ArrayList<DtUsuario>();
        }
        return this.seguido;
    }

}
