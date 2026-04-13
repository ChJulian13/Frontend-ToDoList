/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controltodolist;

import dominio.TareaImp;
import javafx.scene.input.MouseEvent;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pojo.Tarea;
import pojo.Usuario;
import utilidad.Utilidades;
import java.util.Optional;
import javafx.scene.control.ButtonType;
/**
 * FXML Controller class
 *
 * @author julia
 */
public class FXMLInicioController implements Initializable {

    @FXML
    private TableView<Tarea> tvTareas;
    @FXML
    private TableColumn tcTitulo;
    @FXML
    private TableColumn tcDescripcion;
    @FXML
    private TableColumn tcEstado;
    @FXML
    private TableColumn tcFecha;
    @FXML
    private Label lbBienvenida;
    @FXML
    private MenuButton mbEstado;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnTerminada;
    @FXML
    private MenuButton mbOpciones;
    
    private ObservableList<Tarea> tareas;
    
    private Usuario usuarioSesion;
    @FXML
    private MenuItem miPendientes;
    @FXML
    private MenuItem miTerminadas;
    @FXML
    private MenuItem miCambiarContrasenia;
    @FXML
    private MenuItem miCerrarSesion;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarTabla();
    }    
    
    public void cargarInformacion(Usuario usuario) {
        this.usuarioSesion = usuario;
        
        lbBienvenida.setText("Hola, " + usuarioSesion.getNombre() + " " + "¿Qué haremos hoy?");
        
        mbEstado.setText("Pendientes");
        
        btnTerminada.setVisible(true);
        btnTerminada.setManaged(true);
        
        cargarInformacionTareas(usuarioSesion.getId());
    }
    
    private void configurarTabla() {
        tcTitulo.setCellValueFactory(new PropertyValueFactory("titulo"));
        tcDescripcion.setCellValueFactory(new PropertyValueFactory("descripcion"));
        tcEstado.setCellValueFactory(new PropertyValueFactory("estado"));
        tcFecha.setCellValueFactory(new PropertyValueFactory("fechaRealizacion"));
        
        tvTareas.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                Tarea tareaSeleccionada = tvTareas.getSelectionModel().getSelectedItem();
                if (tareaSeleccionada != null) {
                    irFormulario(tareaSeleccionada, true);
                }
            }
        });
    }
    
    private void cargarInformacionTareas(int idUsuario) {
        HashMap<String, Object> respuesta = TareaImp.obtenerPendientes(idUsuario);
        procesarRespuestaTabla(respuesta);
    }

    private void cargarTareasTerminadas(int idUsuario) {
        HashMap<String, Object> respuesta = TareaImp.obtenerTerminadas(idUsuario);
        procesarRespuestaTabla(respuesta);
    }

    private void procesarRespuestaTabla(HashMap<String, Object> respuesta) {
        boolean esError = (boolean) respuesta.get("error");
        if (!esError) {
            List<Tarea> tareaAPI = (List<Tarea>) respuesta.get("tareas");
            tareas = FXCollections.observableArrayList();
            
            if (tareaAPI != null) {
                tareas.addAll(tareaAPI);
            }
            tvTareas.setItems(tareas);
        } else {
            Utilidades.mostrarAlertaSimple("Error al cargar", (String) respuesta.get("mensaje"), Alert.AlertType.ERROR);
        }
    }

    // ==========================================
    // EVENTOS DE LOS MENU ITEMS
    // ==========================================
    
    @FXML
    private void clicMiPendientes(ActionEvent event) {
        mbEstado.setText("Pendientes");
        btnTerminada.setVisible(true);
        btnTerminada.setManaged(true);
        cargarInformacionTareas(usuarioSesion.getId());
    }

    @FXML
    private void clicMiTerminadas(ActionEvent event) {
        mbEstado.setText("Terminadas");
        btnTerminada.setVisible(false);
        btnTerminada.setManaged(false);
        cargarTareasTerminadas(usuarioSesion.getId());
    }

    @FXML
    private void clicCambiarContrasenia(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("FXMLCambiarContrasenia.fxml"));
            Parent vista = loader.load();
            
            FXMLCambiarContraseniaController controlador = loader.getController();
            controlador.inicializarInformacion(usuarioSesion.getId());
            
            Scene escena = new Scene(vista);
            Stage stage = new Stage();
            stage.setScene(escena);
            stage.setTitle("Cambiar Contraseña");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait(); 
            
        } catch (IOException ex) {
            ex.printStackTrace();
            Utilidades.mostrarAlertaSimple("Error", "Ocurrió un error al cargar la ventana.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicCerrarSesion(ActionEvent event) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource("FXMLInicioSesion.fxml"));
            
            Scene sceneInicioSesion = new Scene(vista);
            
            Stage stageInicioSesion = (Stage) tvTareas.getScene().getWindow();
            
            stageInicioSesion.setScene(sceneInicioSesion);
            stageInicioSesion.setTitle("Inicio de Sesión");
            stageInicioSesion.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void clicAgregar(ActionEvent event) {
        irFormulario(null, false);
    }

    @FXML
    private void clicEditar(ActionEvent event) {
        Tarea tareaSeleccionada = tvTareas.getSelectionModel().getSelectedItem();
        
        if (tareaSeleccionada != null) {
            irFormulario(tareaSeleccionada, false);
        } else {
            Utilidades.mostrarAlertaSimple("Selección requerida", "Por favor, selecciona una tarea de la tabla para poder editarla.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void clicTerminada(ActionEvent event) {
        Tarea tareaSeleccionada = tvTareas.getSelectionModel().getSelectedItem();
        
        if (tareaSeleccionada != null) {
            dto.Respuesta respuesta = TareaImp.terminar(tareaSeleccionada.getId());
            if (!respuesta.isError()) {
                Utilidades.mostrarAlertaSimple("Éxito", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
                cargarInformacionTareas(usuarioSesion.getId());
            } else {
                Utilidades.mostrarAlertaSimple("Error", respuesta.getMensaje(), Alert.AlertType.ERROR);
            }
        } else {
            Utilidades.mostrarAlertaSimple("Selección requerida", "Por favor, selecciona una tarea de la tabla para marcarla como terminada.", Alert.AlertType.WARNING);
        }
    }
    
    private void irFormulario(Tarea tareaEdicion, boolean esSoloVista) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("FXMLTareaFormulario.fxml"));
            Parent vista = loader.load();
            
            FXMLTareaFormularioController controlador = loader.getController();
            controlador.inicializarInformacion(tareaEdicion, usuarioSesion.getId(), esSoloVista);
            
            Scene escenaFormulario = new Scene(vista);
            Stage stageFormulario = new Stage();
            stageFormulario.setScene(escenaFormulario);
            
            if (esSoloVista) {
                stageFormulario.setTitle("Detalles de la Tarea");
            } else {
                stageFormulario.setTitle(tareaEdicion == null ? "Agregar Tarea" : "Editar Tarea");
            }
            
            stageFormulario.initModality(Modality.APPLICATION_MODAL);
            stageFormulario.showAndWait(); 

            if (!esSoloVista) {
                if (mbEstado.getText().equals("Pendientes")) {
                    cargarInformacionTareas(usuarioSesion.getId());
                } else {
                    cargarTareasTerminadas(usuarioSesion.getId());
                }
            }
            
        } catch (IOException ex) {
            ex.printStackTrace();
            Utilidades.mostrarAlertaSimple("Error", "Ocurrió un error al cargar la ventana del formulario.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clicEliminar(ActionEvent event) {
        Tarea tareaSeleccionada = tvTareas.getSelectionModel().getSelectedItem();
        
        if (tareaSeleccionada != null) {
            
            Alert alertaConfirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            alertaConfirmacion.setTitle("Confirmar eliminación");
            
            if ("pendiente".equalsIgnoreCase(tareaSeleccionada.getEstado())) {
                alertaConfirmacion.setHeaderText("¡Atención! Tarea Pendiente");
                alertaConfirmacion.setContentText("Esta tarea aún está en estado pendiente. ¿Realmente deseas eliminarla sin haberla terminado?");
            } else {
                alertaConfirmacion.setHeaderText("Eliminar Tarea");
                alertaConfirmacion.setContentText("¿Estás seguro de que deseas eliminar esta tarea terminada?");
            }
            
            Optional<ButtonType> resultado = alertaConfirmacion.showAndWait();
            
            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                
                dto.Respuesta respuesta = TareaImp.eliminar(tareaSeleccionada.getId());
                
                if (!respuesta.isError()) {
                    Utilidades.mostrarAlertaSimple("Éxito", respuesta.getMensaje(), Alert.AlertType.INFORMATION);
                    
                    if (mbEstado.getText().equals("Pendientes")) {
                        cargarInformacionTareas(usuarioSesion.getId());
                    } else {
                        cargarTareasTerminadas(usuarioSesion.getId());
                    }
                } else {
                    Utilidades.mostrarAlertaSimple("Error", respuesta.getMensaje(), Alert.AlertType.ERROR);
                }
            }
            
        } else {
            Utilidades.mostrarAlertaSimple("Selección requerida", "Por favor, selecciona una tarea de la tabla para poder eliminarla.", Alert.AlertType.WARNING);
        }
    }
}