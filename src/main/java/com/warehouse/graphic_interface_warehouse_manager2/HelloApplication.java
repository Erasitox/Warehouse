package com.warehouse.graphic_interface_warehouse_manager2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        VBox gestionAlmacen = new VBox(12);
        gestionAlmacen.setPadding(new Insets(20));
        gestionAlmacen.setAlignment(Pos.TOP_CENTER);
        gestionAlmacen.setStyle("-fx-background-color: #f5f5f5; -fx-border-radius: 8; -fx-background-radius: 8;");


        gestionAlmacen.getChildren().addAll(
                crearCampo("Nombre:"),
                crearCampo("Apellidos:"),
                crearCampo("DNI:"),
                crearCampo("SSN:"),
                crearCampo("Fecha de nacimiento:"),
                crearCampo("Número de cuenta:"),
                crearCampo("Fecha de alta:"),
                crearCampo("Fecha de baja:")
        );


        Button editar = new Button("Editar");
        Button guardar = new Button("Guardar");
        Button cancelar = new Button("Cancelar");

        editar.setPrefWidth(100);
        guardar.setPrefWidth(100);
        cancelar.setPrefWidth(100);

        HBox botones = new HBox(15, editar, guardar, cancelar);
        botones.setAlignment(Pos.CENTER);
        botones.setPadding(new Insets(15, 0, 10, 0));


        BorderPane layout = new BorderPane();
        layout.setCenter(gestionAlmacen);
        layout.setBottom(botones);
        BorderPane.setMargin(gestionAlmacen, new Insets(10));


        Scene scene = new Scene(layout, 420, 520);
        stage.setTitle("Gestión de trabajadores");
        stage.setScene(scene);
        stage.setResizable(false); //Propiedad para fijar tamaño
        stage.show();
    }

    // Creo un metodo crearCampo hBox para crear los campos que luego se podran interactuar
    private HBox crearCampo(String etiqueta) {
        Label label = new Label(etiqueta);
        label.setPrefWidth(160);
        TextField campo = new TextField();
        campo.setPrefWidth(200);

        HBox fila = new HBox(10, label, campo);
        fila.setAlignment(Pos.CENTER_LEFT);
        return fila;
    }
}

//