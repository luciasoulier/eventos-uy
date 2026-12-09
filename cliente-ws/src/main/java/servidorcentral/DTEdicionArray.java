// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTEdicionArray", propOrder = {
    "item"
})
public class DTEdicionArray {

    protected List<DtEdicion> item;

    public List<DtEdicion> getItem() {
        if (item == null) {
            item = new ArrayList<DtEdicion>();
        }
        return this.item;
    }

}
