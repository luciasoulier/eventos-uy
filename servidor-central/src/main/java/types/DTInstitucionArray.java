package types;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTInstitucionArray", propOrder = {"item"})
public class DTInstitucionArray {
	
	@XmlElement(name = "item")
    private ArrayList<DTInstitucion> item = new ArrayList<>();

    public ArrayList<DTInstitucion> getItem() {
        return item;
    }
}

