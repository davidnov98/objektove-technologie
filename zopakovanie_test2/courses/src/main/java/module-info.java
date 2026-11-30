module com.example.courses {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.courses to javafx.fxml;
    exports com.example.courses;
}