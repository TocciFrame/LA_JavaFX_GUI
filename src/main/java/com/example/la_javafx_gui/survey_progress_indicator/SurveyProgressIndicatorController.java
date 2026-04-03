package com.example.la_javafx_gui.survey_progress_indicator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;

public class SurveyProgressIndicatorController {
    @FXML private ProgressBar progressBar;
    @FXML private TextField nameField;
    @FXML private TextField birthField;
    @FXML private TextField genderField;
    @FXML private TextField numberField;
    @FXML private TextField emailField;
    @FXML private Label messageLabel;
    @FXML private Button submitButton;

    private final double FIELDS = 5.0;
    private double currentProgress = 0;

    @FXML
    private void updateProgressBar() {
        double count = 0;
        if (!nameField.getText().trim().isEmpty()) {
            count++;
        }
        if (!birthField.getText().trim().isEmpty()) {
            count++;
        }
        if (!genderField.getText().trim().isEmpty()) {
            count++;
        }
        if (!numberField.getText().trim().isEmpty()) {
            count++;
        }
        if (!emailField.getText().trim().isEmpty()) {
            count++;
        }

        currentProgress = count / FIELDS;
        progressBar.setProgress(currentProgress);
    }

    @FXML
    private void onClickSubmit() {
        if (currentProgress >= 1.0) {
            messageLabel.setText("Thank you for answering");
        } else {
            messageLabel.setText("All fields are required");
        }
    }
}
