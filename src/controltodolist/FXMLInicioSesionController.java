/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controltodolist;

import dominio.InicioSesionImp;
import dto.RSAutenticacionUsuario;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Usuario;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLInicioSesionController implements Initializable {

    @FXML
    private PasswordField pfContrasenia;
    @FXML
    private TextField tfRfc;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void clicIniciarSesion(ActionEvent event) {
        String rfc = tfRfc.getText();
        String contrasenia = pfContrasenia.getText();
        
        if (!rfc.isEmpty() && !contrasenia.isEmpty()) {
            verificarCredenciales(rfc, contrasenia);
        } else {
            Utilidades.mostrarAlertaSimple("Campos requeridos", "Ingresar todos los datos requeridos", Alert.AlertType.WARNING);
        }
    }
    
    private void verificarCredenciales(String rfc, String contrasenia) {
        RSAutenticacionUsuario respuesta = InicioSesionImp.verificarCredenciales(rfc, contrasenia);
        
        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Credenciales verificadas", "Bienvenido (a) usuario (a) " + respuesta.usuario.getNombre() + " " + respuesta.usuario.getApellidoPaterno() + " " + respuesta.usuario.getApellidoMaterno(), Alert.AlertType.INFORMATION);
            irPantallaInicio(respuesta.getUsuario());
        } else {
            Utilidades.mostrarAlertaSimple("Error de credenciales", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }
    
    private void irPantallaInicio(Usuario usuario) {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLInicio.fxml"));
            Parent vista = cargador.load();
            FXMLInicioController controlador = cargador.getController();
            controlador.cargarInformacion(usuario);
            Scene escenaInicio = new Scene(vista);
            
            Stage stInicio = (Stage) tfRfc.getScene().getWindow();
            stInicio.setScene(escenaInicio);
            stInicio.setTitle("Inicio");
            stInicio.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void clicCrearCuenta(ActionEvent event) {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("FXMLRegistroUsuario.fxml"));
            Parent vista = cargador.load();
            
            Scene escenaRegistro = new Scene(vista);
            
            Stage escenarioActual = (Stage) tfRfc.getScene().getWindow();
            
            escenarioActual.setScene(escenaRegistro);
            escenarioActual.setTitle("Crear Cuenta Nueva");
            escenarioActual.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
            Utilidades.mostrarAlertaSimple("Error", "Ocurrió un error al intentar abrir la ventana de registro.", Alert.AlertType.ERROR);
        }
    }
}
