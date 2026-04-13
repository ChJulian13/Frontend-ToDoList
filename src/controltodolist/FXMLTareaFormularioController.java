/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controltodolist;

import dominio.TareaImp;
import dto.Respuesta;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pojo.Tarea;
import utilidad.Utilidades;

/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLTareaFormularioController implements Initializable {

    @FXML
    private Label lbTituloFormulario; 
    
    @FXML
    private TextField tfTitulo;
    @FXML
    private TextField tfDescripcion;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private Button btnGuardar;

    private Tarea tareaEdicion;
    private int idUsuario;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    


    public void inicializarInformacion(Tarea tareaEdicion, int idUsuario, boolean esSoloVista) {
        this.tareaEdicion = tareaEdicion;
        this.idUsuario = idUsuario;

        if (esSoloVista) {
            lbTituloFormulario.setText("Detalles de la Tarea");
        } else if (this.tareaEdicion != null) {
            lbTituloFormulario.setText("Editar Tarea");
        } else {
            lbTituloFormulario.setText("Agregar Tarea");
        }

        if (this.tareaEdicion != null) {
            tfTitulo.setText(this.tareaEdicion.getTitulo());
            tfDescripcion.setText(this.tareaEdicion.getDescripcion());
            
            if (this.tareaEdicion.getFechaRealizacion() != null) {
                try {
                    dpFecha.setValue(LocalDate.parse(this.tareaEdicion.getFechaRealizacion()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        if (esSoloVista) {
            tfTitulo.setEditable(false);
            tfDescripcion.setEditable(false);
            dpFecha.setDisable(true); 
            
            if (btnGuardar != null) {
                btnGuardar.setVisible(false);
                btnGuardar.setManaged(false);
            }
        }
    }

    @FXML
    private void clicCancelar(ActionEvent event) {
        cerrarVentana();
    }

    @FXML
    private void clicGuardar(ActionEvent event) {
        String titulo = tfTitulo.getText();
        String descripcion = tfDescripcion.getText();
        LocalDate fecha = dpFecha.getValue();

        if (titulo.trim().isEmpty() || descripcion.trim().isEmpty() || fecha == null) {
            Utilidades.mostrarAlertaSimple("Campos requeridos", "Por favor, completa todos los campos para guardar la tarea.", Alert.AlertType.WARNING);
            return;
        }

        Tarea tareaGuardar = new Tarea();
        tareaGuardar.setTitulo(titulo);
        tareaGuardar.setDescripcion(descripcion);
        tareaGuardar.setFechaRealizacion(fecha.toString()); 
        tareaGuardar.setUsuarioId(idUsuario);

        Respuesta respuesta;

        if (tareaEdicion == null) {
            respuesta = TareaImp.agregar(tareaGuardar);
        } else {
            tareaGuardar.setId(tareaEdicion.getId());
            respuesta = TareaImp.editar(tareaGuardar);
        }

        if (!respuesta.isError()) {
            Utilidades.mostrarAlertaSimple("Éxito", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
            cerrarVentana();
        } else {
            Utilidades.mostrarAlertaSimple("Error", respuesta.getMensaje(), Alert.AlertType.ERROR);
        }
    }
    
    private void cerrarVentana() {
        Stage stageActual = (Stage) tfTitulo.getScene().getWindow();
        stageActual.close();
    }
}