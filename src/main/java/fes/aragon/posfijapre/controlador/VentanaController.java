package fes.aragon.posfijapre.controlador;

import fes.aragon.posfijapre.modelo.ConversionInterfijaPostfija;
import fes.aragon.posfijapre.modelo.ConversionInterfijaPostfijaParentesis;
import fes.aragon.posfijapre.modelo.OperacionPosfija;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class VentanaController {

    @FXML
    private Pane panel;

    @FXML
    private Button btnConvertir;

    @FXML
    private Button btnEvaluar;

    @FXML
    private TextField entrada_inter;

    @FXML
    private TextField entrada_pos;

    @FXML
    private TextField salida_inter;

    @FXML
    private TextField salida_pos;

    @FXML
    private void convertirAPosfija(ActionEvent event) {
        String interfija= entrada_inter.getText().trim();
        if(interfija.isEmpty()){
            mostrarError(("Error al convertir, por favor revise la entrada"));
            return;
        }else{
            ConversionInterfijaPostfijaParentesis conversor = new ConversionInterfijaPostfijaParentesis();
            String posfija= conversor.InterfijaParentesisConvertir(interfija);
            salida_inter.setText(posfija);
            entrada_pos.setText(posfija);
        }
    }

    @FXML
    private void evaluarPosfija(ActionEvent event) {
        String posfija= entrada_pos.getText().trim();
        if (posfija.isEmpty()){
            mostrarError("Error al calcular la expresión, por favor revise");
            return;
        }else {
            OperacionPosfija operacion =new OperacionPosfija();
            try {
                String resultado= String.valueOf(operacion.operacion(posfija));
                salida_pos.setText(resultado);
            }catch (NumberFormatException e){
                mostrarError("La expresión ingresada no es valida ");
            }
        }
    }

    private void mostrarError(String mensaje) {
        var alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setHeaderText("Error");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

}

