/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controltodolist;

import dominio.UsuarioImp;
import dto.Respuesta;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Usuario;
import utilidad.Utilidades;

public class FXMLRegistroUsuarioController implements Initializable {

    @FXML
    private TextField tfRfc;
    @FXML
    private TextField tfNombre;
    @FXML
    private TextField tfApellidoPaterno;
    @FXML
    private TextField tfApellidoMaterno;
    @FXML
    private DatePicker dpFechaNacimiento;
    @FXML
    private PasswordField pfPassword;
    @FXML
    private PasswordField pfPasswordRepetido;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void clicRegistrar(ActionEvent event) {
        String rfc = tfRfc.getText().toUpperCase(); 
        String nombre = tfNombre.getText();
        String apellidoPaterno = tfApellidoPaterno.getText();
        String apellidoMaterno = tfApellidoMaterno.getText();
        String password = pfPassword.getText();
        String passwordRepetido = pfPasswordRepetido.getText();
        LocalDate fecha = dpFechaNacimiento.getValue();

        if (rfc.trim().isEmpty() || nombre.trim().isEmpty() || apellidoPaterno.trim().isEmpty() || 
            password.trim().isEmpty() || passwordRepetido.trim().isEmpty() || fecha == null) {
            Utilidades.mostrarAlertaSimple("Campos incompletos", "Por favor, completa todos los campos obligatorios.", Alert.AlertType.WARNING);
            return;
        }
        
        String regexRFC = "^[A-ZÑ&]{4}\\d{6}[A-Z0-9]{3}$";
        if (!rfc.matches(regexRFC)) {
            Utilidades.mostrarAlertaSimple("RFC Inválido", "El formato del RFC no es correcto. Debe contener 4 letras, 6 números y 3 caracteres alfanuméricos para la homoclave.", Alert.AlertType.WARNING);
            return;
        }
        
        if (fecha.isAfter(LocalDate.now())) {
            Utilidades.mostrarAlertaSimple("Fecha Inválida", "La fecha de nacimiento no puede ser mayor al día de hoy.", Alert.AlertType.WARNING);
            return;
        }

        if (!password.equals(passwordRepetido)) {
            Utilidades.mostrarAlertaSimple("Contraseñas no coinciden", "Las contraseñas ingresadas no son iguales. Por favor, verifícalas.", Alert.AlertType.WARNING);
            return;
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setRfc(rfc);
        nuevoUsuario.setNombre(nombre);
        nuevoUsuario.setApellidoPaterno(apellidoPaterno);
        nuevoUsuario.setApellidoMaterno(apellidoMaterno);
        nuevoUsuario.setFechaNacimiento(fecha.toString());
        nuevoUsuario.setPassword(password);

        Respuesta respuesta = UsuarioImp.agregar(nuevoUsuario);

        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Registro exitoso", "Tu cuenta ha sido creada correctamente. Ahora puedes iniciar sesión.", Alert.AlertType.INFORMATION);
            regresarInicioSesion();
        } else {
            Utilidades.mostrarAlertaSimple("Error en el registro", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicCancelar(ActionEvent event) {
        regresarInicioSesion();
    }

    private void regresarInicioSesion() {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLInicioSesion.fxml"));
            Parent vista = cargador.load();
            Scene escenaLogin = new Scene(vista);
            Stage escenarioActual = (Stage) tfRfc.getScene().getWindow();
            
            escenarioActual.setScene(escenaLogin);
            escenarioActual.setTitle("Inicio de Sesión");
            escenarioActual.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}