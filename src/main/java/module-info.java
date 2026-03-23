module sio.tp5slam {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens sio.tp5slam to javafx.fxml;
    exports sio.tp5slam;
}