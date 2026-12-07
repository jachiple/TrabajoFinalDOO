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
    @FXML
    private TextField txtSesiones;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtCodigoArtista;
    @FXML
    private TextField txtNombreArtista;
    @FXML
    private TextField txtCorreoArtista;


    // Datos de la solicitud
    @FXML
    private ComboBox<String> cmbTipoSolicitud;
    @FXML
    private ComboBox<String> cmbEstado;

    // Datos del artista
    @FXML
    private ComboBox<Artista> cmbArtista;
    @FXML
    private CheckBox chkNuevoArtista;

    // Datos de Grabacion
    @FXML
    private ComboBox<String> cmbFormato;
    @FXML
    private TextField txtPistas;
    // Datos de Mezcla
    @FXML
    private ComboBox<String> cmbGenero;
    @FXML
    private ComboBox<String> cmbEntrega;

    private OrdenAudio ordenEditar;
    private final AudioNorteRepository repository = new AudioNorteRepository();

    @FXML
    public void initialize() {
        this.cmbTipoSolicitud.getItems().addAll("Grabacion", "Mezcla");
        this.cmbEstado.getItems().addAll("PENDIENTE", "EN_PROCESO");
        cargarArtistas();
        this.cmbFormato.getItems().addAll("Mono", "Estereo");
        this.cmbGenero.getItems().addAll("Voz", "Instrumental");
        this.cmbEntrega.getItems().addAll("Digital", "Masterizada");
        limpiarFormulario();
        this.txtCodigoArtista.setDisable(true);
        this.txtNombreArtista.setDisable(true);
        this.txtCorreoArtista.setDisable(true);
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
    public void cancelar() {
        Stage stage = (Stage) this.cmbTipoSolicitud.getScene().getWindow();

        stage.close();
    }

    @FXML
    public void guardarSolicitud() {
        try {

            //ORDEN
            String tipo = this.cmbTipoSolicitud.getValue();

            if (tipo == null) {
                this.lblTituloFormulario.setText("Ingrese tipo de orden.");
                return;
            }

            String codigo = this.txtCodigo.getText().trim();

            if (codigo == null) {
                this.lblTituloFormulario.setText("Ingrese codigo.");
            }

            int sesiones;
            try {
                sesiones = Integer.parseInt(this.txtSesiones.getText().trim());
                if (sesiones <= 0) {
                    this.lblTituloFormulario.setText("Sesiones deben ser mayor a igual a 0.");
                }
            } catch (NumberFormatException e) {
                this.lblTituloFormulario.setText("ERROR! sesiones debe ser un numero");
                return;
            }
            String estado = this.cmbEstado.getValue();


            //Artista
            Artista artista;
            if (this.chkNuevoArtista.isSelected()) {
                String codigoArtista = this.txtCodigoArtista.getText().trim();

                if (codigoArtista == null) {
                    this.lblTituloFormulario.setText("Ingrese codigo de artista.");
                    return;
                }
                String nombreArtista = this.txtNombreArtista.getText().trim();

                if (nombreArtista == null) {
                    this.lblTituloFormulario.setText("Ingrese nombre de artista.");
                    return;
                }
                String correoArtista = this.txtCorreoArtista.getText().trim();

                if (correoArtista == null) {
                    this.lblTituloFormulario.setText("Ingrese correo de artista.");
                    return;
                }

                artista = new Artista(codigoArtista, nombreArtista, correoArtista);
                this.repository.registrarArtista(artista);
            } else {
                this.txtCodigoArtista.setDisable(true);
                this.txtNombreArtista.setDisable(true);
                this.txtCorreoArtista.setDisable(true);
                artista = this.cmbArtista.getValue();
            }

            OrdenAudio orden;
            if ("Grabacion".equals(tipo)) {

                String formato = this.cmbFormato.getValue();

                if (formato == null) {
                    this.lblTituloFormulario.setText("Ingrese formato.");
                    return;
                }

                int pistas;
                try {
                    pistas = Integer.parseInt(txtPistas.getText().trim());
                    if (pistas <= 0) {
                        this.lblTituloFormulario.setText("Pistas deben ser mayor o igual a 1.");
                    }
                } catch (NumberFormatException e) {
                    this.lblTituloFormulario.setText("ERROR! pistas debe un numero");
                    return;
                }
                orden = new Grabacion(codigo, tipo, sesiones, artista, formato, pistas);

            } else if ("Mezcla".equals(tipo)) {

                String genero = this.cmbGenero.getValue();
                if (genero == null) {
                    this.lblTituloFormulario.setText("Ingrese genero.");
                    return;
                }
                String entrega = this.cmbEntrega.getValue();

                if (entrega == null) {
                    this.lblTituloFormulario.setText("Ingrese tipo de entrega.");
                    return;
                }

                orden = new Mezcla(codigo, tipo, sesiones, artista, genero, entrega);
            } else {
                this.lblTituloFormulario.setText("ERROR! tipo de orden invalido");
                return;
            }

            if (this.repository.existeOrden(orden)) {
                this.repository.actualizarOrden(orden);
            } else {
                this.repository.registrarOrden(orden);
            }

            /////////////////////////
            this.lblTituloFormulario.setText("¡¡Orden guardada con exito!!");
            limpiarFormulario();
            Stage stage = (Stage) this.cmbTipoSolicitud.getScene().getWindow();
            stage.close();

        } catch (RuntimeException e) {
            this.lblTituloFormulario.setText("ERROR! al registrar solicitud: " + e.getMessage());
        }
    }


    //AUXIALIARES

    public void cargarOrden(OrdenAudio orden) {

        this.ordenEditar = orden;

        this.lblTituloFormulario.setText("Editar Solicitud");

        this.txtCodigo.setText(orden.getCodigo());
        this.txtCodigo.setEditable(false);
        this.txtCodigo.setDisable(true);

        this.txtSesiones.setText(
                String.valueOf(orden.getCantidadSesiones()));

        this.cmbEstado.setValue(orden.getEstadoOrden());
        this.cmbEstado.setDisable(false);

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
        this.cmbArtista.setValue(null);
    }


    private void cargarArtistas() {
        try {
            for (Artista artista : repository.listarArtistas()) {
                this.cmbArtista.getItems().add(artista);
            }
        } catch (RuntimeException e) {
            this.lblTituloFormulario.setText("ERROR! al cargar artistas " + e.getMessage());
        }
    }


}
