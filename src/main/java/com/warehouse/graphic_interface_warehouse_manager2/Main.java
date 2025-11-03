package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.graphic_interface_warehouse_manager2.ConsoleGUI;
import com.warehouse.graphic_interface_warehouse_manager2.GraphicGUI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.warehouse.graphic_interface_warehouse_manager2.Warehouse;

public class Main extends Application {

    private static Warehouse warehouse; // compartido entre ambas interfaces

    public static void main(String[] args) {
        warehouse = new Warehouse();
        warehouse.randomizeData();

        // Ejecutar consola en un hilo aparte
        new Thread(() -> {
            ConsoleGUI console = new ConsoleGUI(warehouse);
            console.start();
        }).start();

        // Lanzar la interfaz gráfica JavaFX
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/warehouse/graphic_interface_warehouse_manager2/graphic_view.fxml"));
        Scene scene = new Scene(loader.load());

        // Pasar el warehouse compartido al controlador gráfico
        GraphicGUI controller = loader.getController();
        controller.setWarehouse(warehouse);

        stage.setTitle("Warehouse Manager - Interfaz Gráfica");
        stage.setScene(scene);
        stage.show();
    }
}
