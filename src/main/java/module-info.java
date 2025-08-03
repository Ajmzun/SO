module com.example.so {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.so to javafx.fxml;
    exports com.example.so;
}