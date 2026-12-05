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
    private void initialize() {
        cmbTipoSolicitud.setItems(FXCollections.observableArrayList("Grabación", "Mezcla"));
        cmbEstado.setItems(FXCollections.observableArrayList("Pendiente", "En proceso", "Finalizada"));
        cmbFormato.setItems(FXCollections.observableArrayList("Mono", "Estéreo"));
        cmbGenero.setItems(FXCollections.observableArrayList("Voz", "Instrumental"));
        cmbEntrega.setItems(FXCollections.observableArrayList("Digital", "Masterizada"));

        cmbTipoSolicitud.valueProperty().addListener((observable, oldValue, newValue) -> actualizarCamposPorTipo());
        chkNuevoArtista.selectedProperty().addListener((observable, oldValue, newValue) -> actualizarCamposArtista());

        limpiarFormulario();
        cargarArtistas();
    }


    //METODOS OPCIONALES

    //limpia el formulario :D
    private void limpiarFormulario() {
        cmbTipoSolicitud.setDisable(false);
        cmbTipoSolicitud.setValue("Grabación");
        ;
        cmbEstado.setValue("Pendiente");
        cmbEstado.setDisable(true);
        chkNuevoArtista.setSelected(false);
        cmbFormato.getSelectionModel().clearSelection();
        cmbGenero.getSelectionModel().clearSelection();
        cmbEntrega.getSelectionModel().clearSelection();
        cambiarTipoSolicitud();
        checkNuevoArtista();
    }

    //consulta al repositorio de los artistas que estan disponibles
    private void cargarArtistas() {
        try {
            List<Artista> artistas = this.repository.listarArtistas();
            this.cmbArtista.setItems(FXCollections.observableArrayList(artistas));
            if (!artistas.isEmpty()) {
                this.cmbArtista.getSelectionModel().selectFirst();
                //Selecciona el primero para que el cmb no este vacio si es que HAY artistas

            }
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar artistas: " + e.getMessage());
        }
    }


    //revisa el chk de artitsta y habilita los campos para rellenar y bloque al cmb de artista
    private void actualizarCamposArtista() {
    }


    //lee el cmb de tipo solicitud y bloque grabacion o mezcla
    private void actualizarCamposPorTipo() {
    }


    //llama a actualizarCamposPorTipo
    @FXML
    private void cambiarTipoSolicitud() {
    }


    //METODOS
    //llama a actualizarCamposArtista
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

