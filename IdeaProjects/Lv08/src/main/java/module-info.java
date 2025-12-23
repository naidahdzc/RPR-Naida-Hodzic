module com.example.lv08 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lv08 to javafx.fxml;
    exports com.example.lv08;
}