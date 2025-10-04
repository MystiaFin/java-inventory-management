package com.gudang.controller;

import com.gudang.model.Supplier;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SupplierController {

    @FXML
    private TextField txtKode, txtNama, txtAlamat, txtTelepon;

    @FXML
    private TableView<Supplier> tableSupplier;

    @FXML
    private TableColumn<Supplier, String> colKode, colNama, colAlamat, colTelepon;

    @FXML
    private Label lblMessage;

    private ObservableList<Supplier> data = FXCollections.observableArrayList();
    private Supplier selectedSupplier = null;

    @FXML
    private void initialize() {
        colKode.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getKode()));
        colNama.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNama()));
        colAlamat.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getAlamat()));
        colTelepon.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getTelepon()));
        tableSupplier.setItems(data);
    }

    @FXML
    private void handleTambah() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String telepon = txtTelepon.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || telepon.isEmpty()) {
            lblMessage.setText("Kode, Nama, dan Telepon wajib diisi!");
            return;
        }

        if (selectedSupplier == null) {
            for (Supplier s : data) {
                if (s.getKode().equals(kode)) {
                    lblMessage.setText("Kode supplier sudah ada!");
                    return;
                }
            }
            Supplier supplier = new Supplier(kode, nama, alamat, telepon);
            data.add(supplier);
            lblMessage.setText("Supplier ditambahkan!");
        } else {
            selectedSupplier.setNama(nama);
            selectedSupplier.setAlamat(alamat);
            selectedSupplier.setTelepon(telepon);
            tableSupplier.refresh();
            lblMessage.setText("Supplier diperbarui!");
            selectedSupplier = null;
        }

        clearForm();
    }

    @FXML
    private void handleEdit() {
        Supplier supplier = tableSupplier.getSelectionModel().getSelectedItem();
        if (supplier != null) {
            txtKode.setText(supplier.getKode());
            txtNama.setText(supplier.getNama());
            txtAlamat.setText(supplier.getAlamat());
            txtTelepon.setText(supplier.getTelepon());
            txtKode.setDisable(true); // kode cannot be changed
            selectedSupplier = supplier;
            lblMessage.setText("Ubah data lalu klik Tambah untuk menyimpan");
        } else {
            lblMessage.setText("Pilih supplier untuk diedit!");
        }
    }

    @FXML
    private void handleHapus() {
        Supplier supplier = tableSupplier.getSelectionModel().getSelectedItem();
        if (supplier != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Konfirmasi");
            alert.setHeaderText("Hapus Supplier");
            alert.setContentText("Yakin ingin menghapus supplier " + supplier.getNama() + "?");

            if (alert.showAndWait().get() == ButtonType.OK) {
                data.remove(supplier);
                lblMessage.setText("Supplier dihapus!");
            }
        } else {
            lblMessage.setText("Pilih supplier untuk dihapus!");
        }
    }

    private void clearForm() {
        txtKode.clear();
        txtNama.clear();
        txtAlamat.clear();
        txtTelepon.clear();
        txtKode.setDisable(false);
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Menu.fxml"));
            Scene scene = new Scene(loader.load(), 300, 200);

            Stage stage = (Stage) tableSupplier.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menu Utama");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
