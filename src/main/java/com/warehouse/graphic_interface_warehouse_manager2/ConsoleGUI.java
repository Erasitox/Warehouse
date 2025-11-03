package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.graphic_interface_warehouse_manager2.Warehouse;

import java.util.Scanner;

public class ConsoleGUI {
    private final Warehouse warehouse;

    public ConsoleGUI(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        String command;

        System.out.println("=== INTERFAZ DE CONSOLA - WAREHOUSE ===");
        System.out.println("Comandos disponibles:");
        System.out.println("  list              -> Mostrar inventario");
        System.out.println("  random            -> Generar datos aleatorios");
        System.out.println("  add <nombre> <n>  -> Agregar producto con cantidad n");
        System.out.println("  set <nombre> <n>  -> Cambiar cantidad de un producto");
        System.out.println("  exit              -> Salir");
        System.out.println("----------------------------------------");

        while (true) {
            System.out.print("> ");
            command = sc.nextLine().trim();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Saliendo de la interfaz de consola...");
                break;
            } else if (command.equalsIgnoreCase("list")) {
                warehouse.printInventory();
            } else if (command.equalsIgnoreCase("random")) {
                warehouse.randomizeData();
                System.out.println("Datos aleatorios generados.");
            } else if (command.startsWith("add ")) {
                String[] parts = command.split(" ");
                if (parts.length == 3) {
                    try {
                        String name = parts[1];
                        int qty = Integer.parseInt(parts[2]);
                        warehouse.addItem(name, qty);
                        System.out.println("Producto añadido.");
                    } catch (NumberFormatException e) {
                        System.out.println("Cantidad inválida.");
                    }
                } else {
                    System.out.println("Uso: add <nombre> <cantidad>");
                }
            } else if (command.startsWith("set ")) {
                String[] parts = command.split(" ");
                if (parts.length == 3) {
                    try {
                        String name = parts[1];
                        int qty = Integer.parseInt(parts[2]);
                        if (warehouse.modifyQuantity(name, qty)) {
                            System.out.println("Cantidad actualizada.");
                        } else {
                            System.out.println("Producto no encontrado.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Cantidad inválida.");
                    }
                } else {
                    System.out.println("Uso: set <nombre> <cantidad>");
                }
            } else {
                System.out.println("Comando no reconocido.");
            }
        }

        sc.close();
    }
}


