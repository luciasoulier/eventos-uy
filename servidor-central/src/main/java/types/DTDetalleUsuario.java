package types;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "detalleUsuario")
@XmlType(propOrder = {
    "nickname",
    "nombre",
    "email",
    "imagen",
    "seguidores",
    "seguidos"
})
public class DTDetalleUsuario implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nickname;
    private String nombre;
    private String imagen;
    private String email;

    @XmlElement(name = "seguidor")
    private List<DTUsuario> seguidores = new ArrayList<>();

    @XmlElement(name = "seguido")
    private List<DTUsuario> seguidos = new ArrayList<>();

    // Requerido por JAXB.
    public DTDetalleUsuario() {
    }

    public DTDetalleUsuario(String nickname, String nombre, String email, String imagen,
                            List<DTUsuario> seguidos, List<DTUsuario> seguidores) {
        this.nickname = nickname;
        this.nombre = nombre;
        this.email = email;
        this.imagen = imagen;
        this.seguidos = seguidos;
        this.seguidores = seguidores;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<DTUsuario> getSeguidores() {
        return seguidores;
    }

    public void setSeguidores(List<DTUsuario> seguidores) {
        this.seguidores = seguidores;
    }

    public List<DTUsuario> getSeguidos() {
        return seguidos;
    }

    public void setSeguidos(List<DTUsuario> seguidos) {
        this.seguidos = seguidos;
    }
}
