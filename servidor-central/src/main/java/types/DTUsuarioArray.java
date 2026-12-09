package types;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DTUsuarioArray", propOrder = {"item"})
public class DTUsuarioArray {
	
	@XmlElement(name = "item")
    private ArrayList<DTUsuario> item = new ArrayList<>();

    public ArrayList<DTUsuario> getItem() {
        return item;
    }
}

