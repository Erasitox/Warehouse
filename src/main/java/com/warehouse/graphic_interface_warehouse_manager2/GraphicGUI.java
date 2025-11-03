package com.warehouse.graphic_interface_warehouse_manager2;



import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import com.warehouse.graphic_interface_warehouse_manager2.Item;
import com.warehouse.graphic_interface_warehouse_manager2.Warehouse;

public class GraphicGUI {

    @FXML private TableView<Item> tableItems;
    @FXML private TableColumn<Item, String> colName;
    @FXML private TableColumn<Item, Number> colQty;
    @FXML private TextField txtName;
    @FXML private TextField txtQty;

    private Warehouse warehouse;

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
        ObservableList<Item> data = warehouse.getItems();

        // Configurar columnas
        colName.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        colQty.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

        // Vincular la tabla a la lista observable del Warehouse
        tableItems.setItems(data);
    }

    @FXML
    private void onAddItem() {
        try {
            String name = txtName.getText();
            int qty = Integer.parseInt(txtQty.getText());
            warehouse.addItem(name, qty);
            txtName.clear();
            txtQty.clear();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Cantidad inválida.").show();
        }
    }

    @FXML
    private void onRandomize() {
        warehouse.randomizeData();
    }
}
