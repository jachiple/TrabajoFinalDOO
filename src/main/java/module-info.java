module cl.duoc.audionorte {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.audionorte to javafx.fxml;
    exports cl.duoc.audionorte.modelo;
    exports cl.duoc.audionorte;
    opens cl.duoc.audionorte.controller to javafx.fxml, javafx.base;

}