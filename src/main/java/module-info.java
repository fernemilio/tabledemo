module com.tabledemo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.sql;

    opens com.tabledemo to javafx.fxml;
    exports com.tabledemo;
}
