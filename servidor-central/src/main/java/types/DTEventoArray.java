package types;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTEventoArray", propOrder = {"item"})
public class DTEventoArray {
	
	@XmlElement(name = "item")
    private ArrayList<DTEvento> item = new ArrayList<>();

    public ArrayList<DTEvento> getItem() {
        return item;
    }
}

