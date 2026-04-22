package org.example.javafxdb_sql_shellcode;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    void showHelp() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Help");
        alert.setHeaderText("Challenges Faced");

        alert.setContentText(
                "1. DB connection issues fixed by checking URL\n" +
                        "2. FXML errors fixed by proper structure\n" +
                        "3. TableView not loading fixed using initialize()"
        );

        alert.showAndWait();
    }
}