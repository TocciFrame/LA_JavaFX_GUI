package com.example.la_javafx_gui.character_counter;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class CharacterCounterController {
    @FXML
    private TextArea messageTextArea;
    @FXML
    private TextField characterTextField;
    @FXML
    private Label countLabel;

    @FXML
    private void onClickCount() {
        String message = messageTextArea.getText();
        String character = characterTextField.getText();
        int count = 0;
        char target = character.charAt(0);

        for (int i = 0; i < message.length(); i++) {
            if (message.charAt(i) == target) {
                count++;
            }
        }

        countLabel.setText(String.valueOf(count));
    }
}