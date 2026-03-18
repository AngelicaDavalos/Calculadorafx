package utez.edu.mx.operaciones;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label lblResultado;
    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;



    @FXML
    protected void onSumarClick() {
        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        double resultado=num1+num2;


        lblResultado.setText("El resultado es : "+resultado);
    }
    @FXML
    protected void onRestarClick(){
        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        double resultado=num1-num2;


        lblResultado.setText("El resultado es : "+resultado);
    }
    @FXML
    protected void onMultiplicaClick(){
        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        double resultado=num1*num2;


        lblResultado.setText("El resultado es : "+resultado);
    }
    @FXML
    protected void onDividirClick(){
        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        double resultado=num1/num2;


        lblResultado.setText("El resultado es : "+resultado);
    }
}
