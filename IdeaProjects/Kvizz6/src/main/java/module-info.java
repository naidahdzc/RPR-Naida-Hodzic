module com.example.kvizz6 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;


    opens com.example.kvizz6 to javafx.fxml;
    exports com.example.kvizz6;
}