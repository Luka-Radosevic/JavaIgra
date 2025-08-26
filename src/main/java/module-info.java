module hr.tvz.javaIgra {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires javafx.graphics;
    requires lombok;
    requires java.desktop;

    opens hr.tvz.javaIgra to javafx.fxml;
    exports hr.tvz.javaIgra;
}