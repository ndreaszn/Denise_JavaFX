package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Controller {

    @FXML
    private Label messageLabel;

    private Model model = new Model();

    @FXML
    private void onButtonClick() {
        messageLabel.setText(model.getMessage());
        messageLabel.setVisible(true);
    }
}