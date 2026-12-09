package types;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTEdicionArray", propOrder = {"item"})
public class DTEdicionArray {
	
	@XmlElement(name = "item")
    private ArrayList<DTEdicion> item = new ArrayList<>();

    public ArrayList<DTEdicion> getItem() {
        return item;
    }
}

