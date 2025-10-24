package fes.aragon.posfijapre.inicio;

import fes.aragon.posfijapre.controlador.VentanaController;
import fes.aragon.posfijapre.modelo.ConversionInterfijaPostfija;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Ventana extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Ventana.class.getResource("/fes/aragon/posfijapre/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Conversor a posfija y evaluador de posfija");
        stage.setScene(scene);
        stage.show();
    }
}
