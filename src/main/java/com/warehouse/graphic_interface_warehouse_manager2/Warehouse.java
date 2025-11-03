package com.warehouse.graphic_interface_warehouse_manager2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Random;

public class Warehouse {

    // Lista observable: se puede vincular a JavaFX sin cambios adicionales
    private final ObservableList<Item> items = FXCollections.observableArrayList();

    // --- Métodos públicos ---
    public ObservableList<Item> getItems() {
        return items;
    }

    // Poblar con datos aleatorios
    public void randomizeData() {
        items.clear();
        Random r = new Random();
        for (int i = 1; i <= 10; i++) {
            items.add(new Item("Producto " + i, r.nextInt(100)));
        }
    }

    // Añadir un nuevo producto
    public void addItem(String name, int quantity) {
        items.add(new Item(name, quantity));
    }

    // Modificar cantidad de un producto existente
    public boolean modifyQuantity(String name, int newQuantity) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.setQuantity(newQuantity);
                return true;
            }
        }
        return false; // no encontrado
    }

    // Mostrar todos los productos
    public void printInventory() {
        if (items.isEmpty()) {
            System.out.println("El almacén está vacío.");
        } else {
            System.out.println("=== Inventario actual ===");
            items.forEach(System.out::println);
        }
    }
}
