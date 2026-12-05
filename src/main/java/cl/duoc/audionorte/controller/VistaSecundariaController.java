package cl.duoc.audionorte.controller;


import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.repository.AudioNorteRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;

public class VistaSecundariaController {

    //Usar el lbl para poner las alertas de error ? o agregar otro lbl

    @FXML
    private Label lblTituloFormulario;
    @FXML
    private ComboBox<String> cmbTipoSolicitud;
    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private ComboBox<Artista> cmbArtista;
    @FXML
    private CheckBox chkNuevoArtista;

    @FXML
    private ComboBox<String> cmbFormato;

    @FXML
    private ComboBox<String> cmbGenero;
    @FXML
    private ComboBox<String> cmbEntrega;

    private final AudioNorteRepository repository = new AudioNorteRepository();



    @FXML
    private void cambiarTipoSolicitud() {
    }
    
    @FXML
    private void checkNuevoArtista() {
    }

    @FXML
    private void cancelar() {
    }

    @FXML
    private void guardarSolicitud() {
    }
}

