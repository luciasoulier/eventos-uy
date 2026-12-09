// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtDetalleEdicion", propOrder = {
    "nombre",
    "sigla",
    "pais",
    "ciudad",
    "fechaAlta",
    "fechaIni",
    "fechaFin",
    "imagen",
    "video",
    "estado",
    "organizador",
    "tiposRegistro",
    "registros",
    "patrocinios",
    "evento"
})
public class DtDetalleEdicion {

    protected String nombre;
    protected String sigla;
    protected String pais;
    protected String ciudad;
    protected String fechaAlta;
    protected String fechaIni;
    protected String fechaFin;
    protected String imagen;
    protected String video;
    @XmlSchemaType(name = "string")
    protected EstadoSolicitud estado;
    protected DtUsuario organizador;
    @XmlElement(nillable = true)
    protected List<DtTipoRegistro> tiposRegistro;
    @XmlElement(nillable = true)
    protected List<DtRegistro> registros;
    @XmlElement(nillable = true)
    protected List<DtPatrocinio> patrocinios;
    protected DtEvento evento;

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

    public String getPais() {
        return pais;
    }

    public void setPais(String value) {
        this.pais = value;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String value) {
        this.ciudad = value;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String value) {
        this.fechaAlta = value;
    }

    public String getFechaIni() {
        return fechaIni;
    }

    public void setFechaIni(String value) {
        this.fechaIni = value;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String value) {
        this.fechaFin = value;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String value) {
        this.imagen = value;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String value) {
        this.video = value;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud value) {
        this.estado = value;
    }

    public DtUsuario getOrganizador() {
        return organizador;
    }

    public void setOrganizador(DtUsuario value) {
        this.organizador = value;
    }

    public List<DtTipoRegistro> getTiposRegistro() {
        if (tiposRegistro == null) {
            tiposRegistro = new ArrayList<DtTipoRegistro>();
        }
        return this.tiposRegistro;
    }

    public List<DtRegistro> getRegistros() {
        if (registros == null) {
            registros = new ArrayList<DtRegistro>();
        }
        return this.registros;
    }

    public List<DtPatrocinio> getPatrocinios() {
        if (patrocinios == null) {
            patrocinios = new ArrayList<DtPatrocinio>();
        }
        return this.patrocinios;
    }

    public DtEvento getEvento() {
        return evento;
    }

    public void setEvento(DtEvento value) {
        this.evento = value;
    }

}
