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
        if (txtNumero1.getText().equals("0") || txtNumero2.getText().equals("0")) {
            lblResultado.setText("No se permite ingresar 0");
            return;
        }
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
        if (num1 ==0 || num2 ==0) {
            lblResultado.setText("No se permite ingresar 0");
            return;
        }

        lblResultado.setText("El resultado es : "+resultado);
    }
    @FXML
    protected void onMultiplicaClick(){

        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        if (num1 ==0 || num2 ==0) {
            lblResultado.setText("No se permite ingresar 0");

        }else{ double resultado=num1*num2;


            lblResultado.setText("El resultado es : "+resultado);
        }
    }

    @FXML
    protected void onDividirClick(){
        if (txtNumero1.getText().equals("0") || txtNumero2.getText().equals("0")) {
            lblResultado.setText("No se permite ingresar 0");
            return;
        }
        double num1=Double.parseDouble(txtNumero1.getText());
        double num2=Double.parseDouble(txtNumero2.getText());
        double resultado=num1/num2;


        lblResultado.setText("El resultado es : "+resultado);
    }
}
