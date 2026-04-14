package org.example.javafxdb_sql_shellcode;

import java.io.IOException;
import javafx.fxml.FXML;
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
}
