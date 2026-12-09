// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTEventoArray", propOrder = {
    "item"
})
public class DTEventoArray {

    protected List<DtEvento> item;

    public List<DtEvento> getItem() {
        if (item == null) {
            item = new ArrayList<DtEvento>();
        }
        return this.item;
    }

}
