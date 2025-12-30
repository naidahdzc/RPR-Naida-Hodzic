module com.example.lv092 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.lv092 to javafx.fxml;
    exports com.example.lv092;
}