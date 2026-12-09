// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTUsuarioArray", propOrder = {
    "item"
})
public class DTUsuarioArray {

    protected List<DtUsuario> item;

    public List<DtUsuario> getItem() {
        if (item == null) {
            item = new ArrayList<DtUsuario>();
        }
        return this.item;
    }

}
