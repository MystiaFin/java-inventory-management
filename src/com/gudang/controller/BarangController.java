package com.gudang.controller;

import com.gudang.model.Barang;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class BarangController {

    @FXML
    private TextField txtNama;

    @FXML
    private TextField txtJumlah;

    @FXML
    private TableView<Barang> tableBarang;

    @FXML
    private TableColumn<Barang, String> colNama;

    @FXML
    private TableColumn<Barang, Integer> colJumlah;

    @FXML
    private Label lblMessage;

    private ObservableList<Barang> data = FXCollections.observableArrayList();
    private Barang selectedBarang = null;

    @FXML
    private void initialize() {
        colNama.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNama()));
        colJumlah.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getJumlah()).asObject());
        tableBarang.setItems(data);
    }

    @FXML
    private void handleTambah() {
        String nama = txtNama.getText();
        String jumlahText = txtJumlah.getText();

        if (nama.isEmpty() || jumlahText.isEmpty()) {
            lblMessage.setText("Semua field harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);

            if (selectedBarang == null) {
                // Add new
                Barang barang = new Barang(nama, jumlah);
                data.add(barang);
                lblMessage.setText("Barang ditambahkan!");
            } else {
                // Edit existing
                selectedBarang.setNama(nama);
                selectedBarang.setJumlah(jumlah);
                tableBarang.refresh();
                lblMessage.setText("Barang diperbarui!");
                selectedBarang = null;
            }

            txtNama.clear();
            txtJumlah.clear();

        } catch (NumberFormatException e) {
            lblMessage.setText("Jumlah harus angka!");
        }
    }

    @FXML
    private void handleEdit() {
        Barang barang = tableBarang.getSelectionModel().getSelectedItem();
        if (barang != null) {
            txtNama.setText(barang.getNama());
            txtJumlah.setText(String.valueOf(barang.getJumlah()));
            selectedBarang = barang;
            lblMessage.setText("Ubah data dan tekan Tambah untuk menyimpan");
        } else {
            lblMessage.setText("Pilih barang untuk diedit!");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Menu.fxml"));
            Scene scene = new Scene(loader.load(), 300, 200);

            Stage stage = (Stage) tableBarang.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menu Utama");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleHapus() {
        Barang barang = tableBarang.getSelectionModel().getSelectedItem();
        if (barang != null) {
            data.remove(barang);
            lblMessage.setText("Barang dihapus!");
        } else {
            lblMessage.setText("Pilih barang untuk dihapus!");
        }
    }

}
