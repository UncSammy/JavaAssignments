module com.example.notetakingapplication {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.notetakingapplication.controller to javafx.fxml;

    exports com.example.notetakingapplication;
}