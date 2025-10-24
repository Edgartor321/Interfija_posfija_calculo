module fes.aragon.posfijapre {
    requires javafx.controls;
    requires javafx.fxml;
    requires Herramientas;


    opens fes.aragon.posfijapre to javafx.fxml;
    exports fes.aragon.posfijapre;
    exports fes.aragon.posfijapre.controlador;
    opens fes.aragon.posfijapre.controlador to javafx.fxml;
    exports fes.aragon.posfijapre.inicio;
    opens fes.aragon.posfijapre.inicio to javafx.fxml;
}