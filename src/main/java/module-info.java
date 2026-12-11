module com.example.evidenceknih {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.evidenceknih to javafx.fxml;
    exports com.example.evidenceknih;
}