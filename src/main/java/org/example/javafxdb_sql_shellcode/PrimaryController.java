package org.example.javafxdb_sql_shellcode;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.javafxdb_sql_shellcode.db.ConnDbOps;

import java.sql.*;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }

    @FXML
    private TableView<Person> tableView;

    @FXML
    private TableColumn<Person, Integer> colId;

    @FXML
    private TableColumn<Person, String> colName;

    @FXML
    private TableColumn<Person, String> colEmail;

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    public void loadData() {
        ObservableList<Person> list = FXCollections.observableArrayList();

        try {
            ConnDbOps db = new ConnDbOps();
            Connection conn = DriverManager.getConnection("jdbc:derby:PersonDB;create=true");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            while (rs.next()) {
                list.add(new Person(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        tableView.setItems(list);
    }

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        loadData();
    }

    @FXML
    void handleAdd() {

        try {
            Connection conn = DriverManager.getConnection("jdbc:derby:PersonDB;create=true");

            String sql = "INSERT INTO users (name, email, phone, address, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());
            ps.setString(3, "123");
            ps.setString(4, "NY");
            ps.setString(5, "pass");

            ps.executeUpdate();

            loadData(); // 🔥 refresh table

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleDelete() {

        Person selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) return;

        try {
            Connection conn = DriverManager.getConnection("jdbc:derby:PersonDB;create=true");

            String sql = "DELETE FROM users WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, selected.getId());

            ps.executeUpdate();

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
