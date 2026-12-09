// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtUsuario", propOrder = {
    "nickname",
    "nombre",
    "imagen"
})
public class DtUsuario {

    protected String nickname;
    protected String nombre;
    protected String imagen;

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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String value) {
        this.imagen = value;
    }

}
