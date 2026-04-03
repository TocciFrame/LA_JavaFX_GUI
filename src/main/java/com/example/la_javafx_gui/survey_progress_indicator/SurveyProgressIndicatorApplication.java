package com.example.la_javafx_gui.survey_progress_indicator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SurveyProgressIndicatorApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SurveyProgressIndicatorApplication.class.getResource("/com/example/la_javafx_gui/survey-progress-indicator-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 475);
        stage.setTitle("Survey Progress Indicator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
