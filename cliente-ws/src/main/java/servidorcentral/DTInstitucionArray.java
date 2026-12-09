// Generado con wsimport a partir del WSDL del servidor central.

package servidorcentral;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTInstitucionArray", propOrder = {
    "item"
})
public class DTInstitucionArray {

    protected List<DtInstitucion> item;

    public List<DtInstitucion> getItem() {
        if (item == null) {
            item = new ArrayList<DtInstitucion>();
        }
        return this.item;
    }

}
