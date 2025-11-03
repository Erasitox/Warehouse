package com.warehouse.graphic_interface_warehouse_manager2;

import javafx.beans.property.*;

public class Item {
    private final StringProperty name = new SimpleStringProperty();
    private final IntegerProperty quantity = new SimpleIntegerProperty();

    public Item(String name, int quantity) {
        this.name.set(name);
        this.quantity.set(quantity);
    }

    // Getters y Setters
    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value); }
    public StringProperty nameProperty() { return name; }

    public int getQuantity() { return quantity.get(); }
    public void setQuantity(int value) { quantity.set(value); }
    public IntegerProperty quantityProperty() { return quantity; }

    @Override
    public String toString() {
        return String.format("%s (cantidad: %d)", getName(), getQuantity());
    }
}
