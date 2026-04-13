package controltodolist;

import dominio.UsuarioImp;
import dto.Respuesta;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import utilidad.Utilidades;

public class FXMLCambiarContraseniaController implements Initializable {

    @FXML
    private PasswordField pfPasswordActual;
    @FXML
    private PasswordField pfPasswordNueva;
    @FXML
    private PasswordField pfConfirmarPassword;

    private int idUsuario;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    

    public void inicializarInformacion(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    @FXML
    private void clicGuardar(ActionEvent event) {
        String actual = pfPasswordActual.getText();
        String nueva = pfPasswordNueva.getText();
        String confirmar = pfConfirmarPassword.getText();

        if (actual.trim().isEmpty() || nueva.trim().isEmpty() || confirmar.trim().isEmpty()) {
            Utilidades.mostrarAlertaSimple("Campos vacíos", "Por favor ingresa todos los datos.", Alert.AlertType.WARNING);
            return;
        }

        if (!nueva.equals(confirmar)) {
            Utilidades.mostrarAlertaSimple("Error", "La nueva contraseña y su confirmación no coinciden.", Alert.AlertType.WARNING);
            return;
        }

        Respuesta respuesta = UsuarioImp.cambiarPassword(idUsuario, actual, nueva);

        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Éxito", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
            cerrarVentana();
        } else {
            Utilidades.mostrarAlertaSimple("Error", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicCancelar(ActionEvent event) {
        cerrarVentana();
    }
    
    private void cerrarVentana() {
        Stage stageActual = (Stage) pfPasswordActual.getScene().getWindow();
        stageActual.close();
    }
}