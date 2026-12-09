package servidorcentral;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

@SuppressWarnings("serial")
@Embeddable
public class RegistroId implements Serializable {

    private Long idAsistente;
    private Long idEdicion;

    public RegistroId() {}

    public RegistroId(Long idEdicion, Long idAsistente) {
        this.idEdicion = idEdicion;
        this.idAsistente = idAsistente;
    }

    public Long getIdAsistente() {
        return idAsistente;
    }

    public void setIdAsistente(Long idAsistente) {
        this.idAsistente = idAsistente;
    }

    public Long getIdEdicion() {
        return idEdicion;
    }

    public void setIdEdicion(Long idEdicion) {
        this.idEdicion = idEdicion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RegistroId)) return false;
        RegistroId that = (RegistroId) o;
        return Objects.equals(idAsistente, that.idAsistente)
            && Objects.equals(idEdicion, that.idEdicion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAsistente, idEdicion);
    }
}
