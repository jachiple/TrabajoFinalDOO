package cl.duoc.audionorte.controller;

import cl.duoc.audionorte.excepciones.ValidacionException;
import cl.duoc.audionorte.modelo.Artista;
import cl.duoc.audionorte.modelo.Grabacion;
import cl.duoc.audionorte.modelo.Mezcla;
import cl.duoc.audionorte.modelo.OrdenAudio;
import cl.duoc.audionorte.repository.AudioNorteRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VistaSecundariaController {

    // Titulo del formulario
    @FXML
    private Label lblTituloFormulario;
    @FXML private TextField txtSesiones;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtCodigoArtista;
    @FXML private TextField txtNombreArtista;
    @FXML private TextField txtCorreoArtista;



    // Datos de la solicitud
    @FXML private ComboBox<String> cmbTipoSolicitud;
    @FXML private ComboBox<String> cmbEstado;

    // Datos del artista
    @FXML private ComboBox<Artista> cmbArtista;
    @FXML private CheckBox chkNuevoArtista;

    // Datos de Grabacion
    @FXML private ComboBox<String> cmbFormato;
    @FXML private TextField txtPistas;
    // Datos de Mezcla
    @FXML private ComboBox<String> cmbGenero;
    @FXML private ComboBox<String> cmbEntrega;

    private OrdenAudio ordenEditar;
    private final AudioNorteRepository repository = new AudioNorteRepository();

    @FXML
    public void initialize(){
        this.cmbTipoSolicitud.getItems().addAll("Grabacion", "Mezcla");
        this.cmbEstado.getItems().addAll("PENDIENTE", "EN_PROCESO");
        cargarArtistas();
        this.cmbFormato.getItems().addAll("Mono", "Estereo");
        this.cmbGenero.getItems().addAll("Voz", "Instrumental");
        this.cmbEntrega.getItems().addAll("Digital", "Masterizada");
        limpiarFormulario();
    }

    @FXML
    public void cambiarTipoSolicitud() {

        String tipo = this.cmbTipoSolicitud.getValue();

        if ("Mezcla".equals(tipo)) {

            cmbFormato.setDisable(true);
            txtPistas.setDisable(true);

            cmbGenero.setDisable(false);
            cmbEntrega.setDisable(false);

        } else if ("Grabacion".equals(tipo)) {

            cmbFormato.setDisable(false);
            txtPistas.setDisable(false);

            cmbGenero.setDisable(true);
            cmbEntrega.setDisable(true);

        } else {

            cmbFormato.setDisable(true);
            txtPistas.setDisable(true);
            cmbGenero.setDisable(true);
            cmbEntrega.setDisable(true);
        }
    }

    @FXML
    public void cancelar(){
        Stage stage = (Stage) this.cmbTipoSolicitud.getScene().getWindow();

        stage.close();
    }

    @FXML
    public void guardarSolicitud(){
        try {

            //ORDEN
            String tipo = this.cmbTipoSolicitud.getValue();
            String codigo = this.txtCodigo.getText().trim();
            int sesiones;
            try {
                sesiones = Integer.parseInt(this.txtSesiones.getText().trim());
            } catch (NumberFormatException e) {
                this.lblTituloFormulario.setText("ERROR! sesiones debe ser mayor o igual a 1");
                return;
            }
            String estado = this.cmbEstado.getValue();


            //Artista
            Artista artista;
            if(this.chkNuevoArtista.isSelected()){
                String codigoArtista = this.txtCodigoArtista.getText().trim();
                String nombreArtista = this.txtNombreArtista.getText().trim();
                String correoArtista = this.txtCorreoArtista.getText().trim();

                artista = new Artista(codigoArtista, nombreArtista, correoArtista);
                this.repository.registrarArtista(artista);
            }else {
                artista = this.cmbArtista.getValue();
            }

            OrdenAudio orden = null;
            if ("Grabacion".equals(tipo)) {

                String formato = this.cmbFormato.getValue();

                int pistas;
                try {
                    pistas = Integer.parseInt(txtPistas.getText().trim());
                } catch (NumberFormatException e) {
                    this.lblTituloFormulario.setText("ERROR! pistas debe ser mayor o igual 1");
                    return;
                }
                orden = new Grabacion(codigo, tipo, sesiones, artista, formato, pistas);

            } else if ("Mezcla".equals(tipo)) {

                String genero = this.cmbGenero.getValue();
                String entrega = this.cmbEntrega.getValue();

                orden = new Mezcla(codigo, tipo, sesiones, artista, genero, entrega);
            }else {
                this.lblTituloFormulario.setText("ERROR! tipo de orden invalido");
                return;
            }

            /////////////////////////
            this.repository.registrarOrden(orden);
            this.lblTituloFormulario.setText("Orden registrada con exito!!");
            limpiarFormulario();
            Stage stage = (Stage) this.cmbTipoSolicitud.getScene().getWindow();
            stage.close();

        } catch (RuntimeException e) {
            this.lblTituloFormulario.setText("ERROR! al registrar solicitud");
        }
    }




    //AUXIALIARES

    public void cargarOrden(OrdenAudio orden) {

        this.ordenEditar = orden;

        this.lblTituloFormulario.setText("Editar Solicitud");

        this.txtCodigo.setText(orden.getCodigo());
        this.txtCodigo.setEditable(false);

        this.txtSesiones.setText(
                String.valueOf(orden.getCantidadSesiones()));

        this.cmbEstado.setValue(orden.getEstadoOrden());
        this.cmbEstado.setDisable(true);

        this.cmbArtista.setValue(orden.getArtista());
        this.chkNuevoArtista.setSelected(false);

        if (orden instanceof Grabacion g) {

            this.cmbTipoSolicitud.setValue("Grabacion");
            this.cmbFormato.setValue(g.getFormato());
            this.txtPistas.setText(String.valueOf(g.getPistas()));

        } else if (orden instanceof Mezcla m) {

            this.cmbTipoSolicitud.setValue("Mezcla");
            this.cmbGenero.setValue(m.getGenero());
            this.cmbEntrega.setValue(m.getEntrega());
        }

        this.cmbTipoSolicitud.setDisable(true);

        cambiarTipoSolicitud();
        checkNuevoArtista();
    }

    private void limpiarFormulario() {
        this.txtSesiones.clear();
        this.txtCodigo.clear();
        this.txtCodigoArtista.clear();
        this.txtNombreArtista.clear();
        this.txtCorreoArtista.clear();
        this.txtPistas.clear();
        this.cmbTipoSolicitud.setValue(null);
        this.cmbArtista.setValue(null);
        this.cmbEntrega.setValue(null);
        this.cmbGenero.setValue(null);
        this.cmbFormato.setValue(null);
        this.cmbEstado.setValue("PENDIENTE");
        this.cmbEstado.setDisable(true);
        this.chkNuevoArtista.setSelected(false);
        this.lblTituloFormulario.setText("Nueva Solicitud");
    }

    @FXML
    private void checkNuevoArtista() {

        boolean nuevo = this.chkNuevoArtista.isSelected();

        this.txtCodigoArtista.setDisable(!nuevo);
        this.txtNombreArtista.setDisable(!nuevo);
        this.txtCorreoArtista.setDisable(!nuevo);
        this.cmbArtista.setDisable(nuevo);
    }



    private void cargarArtistas(){
        try {
            for (Artista artista : repository.listarArtistas()){
                this.cmbArtista.getItems().add(artista);
            }
        } catch (RuntimeException e) {
            this.lblTituloFormulario.setText("ERROR! al cargar artistas "+e.getMessage());
        }
    }
}
