package com.example.la_javafx_gui.number_counter;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class NumberCounterController {
    @FXML
    private Label countLabel;

    private static int count = 0;

    @FXML
    private void onClickDecrease() {
        count--;
        countLabel.setText(String.valueOf(count));
    }

    @FXML
    private void onClickIncrease() {
        count++;
        countLabel.setText(String.valueOf(count));
    }
}