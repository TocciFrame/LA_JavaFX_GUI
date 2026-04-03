module com.example.la_javafx_gui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.la_javafx_gui to javafx.fxml;

    exports com.example.la_javafx_gui.number_counter;
    opens com.example.la_javafx_gui.number_counter to javafx.fxml;

    exports com.example.la_javafx_gui.character_counter;
    opens com.example.la_javafx_gui.character_counter to javafx.fxml;

    exports com.example.la_javafx_gui.survey_progress_indicator;
    opens com.example.la_javafx_gui.survey_progress_indicator to javafx.fxml;
}