package org.example.it211_ss02_hw03;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JacksonXmlRootElement(localName = "item")
public class Item {

    private Long id;
    private String name;
    private int quantity;
    private double price;

    public Item() {
    }

    public Item(Long id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

}
