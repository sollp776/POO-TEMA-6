package com.solsystems.solstore.Controller;

import com.solsystems.solstore.Entity.Makeup;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class InventarioController {

    @FXML
    private TableView<Makeup> InventoryTable;

    @FXML
    private ComboBox<String> cbBrand;

    @FXML
    private ComboBox<String> cbType;

    @FXML
    private TableColumn<Makeup, String> colBrand;

    @FXML
    private TableColumn<Makeup, Double> colPrice;

    @FXML
    private TableColumn<Makeup, Integer> colStock;

    @FXML
    private TableColumn<Makeup, String> colType;
    private ObservableList<Makeup> lista = FXCollections.observableArrayList();

    @FXML
    private Label lblTotal;

    @FXML
    private TextField txtPrice;

    @FXML
    private TextField txtStock;

    @FXML
    public void initialize() {
        cbType.setItems(FXCollections.observableArrayList(
                "Base",
                "Labial",
                "Blush",
                "Corrector"
        ));
        cbBrand.setItems(FXCollections.observableArrayList(
                "Maybelline",
                "Bissu",
                "MAC",
                "L'Oréal"
        ));

        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        InventoryTable.setItems(lista);

    }
    private void calcularTotal() {

        double total = 0;

        for (Makeup m : lista) {

            total += m.getPrice() * m.getStock();
        }

        lblTotal.setText("$" + total);
    }

    @FXML
    void onAdd() {
        try {

            String type = cbType.getValue();
            String brand = cbBrand.getValue();
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Makeup producto = new Makeup(type, brand, price, stock);

            lista.add(producto);
            calcularTotal();

            cbType.setValue(null);
            cbBrand.setValue(null);
            txtPrice.clear();
            txtStock.clear();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Datos incorrectos");
            alert.showAndWait();
        }

    }

    @FXML
    void onDelete(ActionEvent event) {
        Makeup seleccionado = InventoryTable.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            lista.remove(seleccionado);
            calcularTotal();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aviso");
            alert.setHeaderText(null);
            alert.setContentText("Selecciona un producto");
            alert.showAndWait();
        }


    }

}
