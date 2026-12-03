package cl.duoc.audionorte.controller;

import cl.duoc.audionorte.excepciones.ValidacionException;
import cl.duoc.audionorte.modelo.OrdenAudio;
import cl.duoc.audionorte.repository.AudioNorteRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class VistaPrincipalController {

    @FXML private TableView<OrdenFila> tabla;
    @FXML private TextField txtBuscar;

    @FXML private TableColumn<OrdenFila, String> colCodigo;
    @FXML private TableColumn<OrdenFila, String> colTipo;
    @FXML private TableColumn<OrdenFila, String> colArtista;
    @FXML private TableColumn<OrdenFila, String> colEstado;
    @FXML private TableColumn<OrdenFila, Double> colValor;

    @FXML private Label lblTotal;
    @FXML private Label lblSolicitud;

    private final AudioNorteRepository repository =
            new AudioNorteRepository();

    private final ObservableList<OrdenFila> filas =
            FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colArtista.setCellValueFactory(new PropertyValueFactory<>("artista"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));

        //Tabla
        tabla.setItems(filas);
        actualizarTabla();
        actualizarIndicadores();

        //Para la busqueda en tiempo real
        txtBuscar.textProperty().addListener((
                observable,
                Anterior, Actual) -> onBuscar() );
    }

    private void actualizarTabla() {
        this.filas.clear();

        for (OrdenAudio orden : repository.listarOrdenes()){
            this.filas.add(new OrdenFila(orden));
        }
    }

    private void actualizarIndicadores() {
        //INDICADORES : VALOR TOTAL, SOLICITUDES
        this.lblSolicitud.setText("("+repository.obtenerCantidadTotal()+")");
        this.lblTotal.setText("$"+this.repository.obtenerValorTotal());
    }

    @FXML
    private void onRegistrar() {
        try {

            //Crea la nueva ventana
            Stage stage = new Stage();

            //Carga el fxml de la vista secund y lo asgina al stage
            stage.setScene(new Scene(FXMLLoader.load(
                    getClass().getResource("/cl/duoc/audionorte/vistaSecundaria.fxml"))));

            stage.setTitle("-Nueva Orden-");

            //Bloquea la ventana principal.
            stage.initModality(Modality.APPLICATION_MODAL);

            //Abre la ventana y espera que se cierre
            stage.showAndWait();

            actualizarTabla();
            actualizarIndicadores();

        } catch (IOException e) {
            throw new RuntimeException("Error al abrir la ventana", e);
        }
    }

    @FXML
    private void onBuscar() {

        String busqueda = this.txtBuscar.getText();

        List<OrdenAudio> resultado = repository.buscarOrdenes(busqueda);


        this.filas.clear();

        for (OrdenAudio orden : resultado) {
            filas.add(new OrdenFila(orden));
        }
    }

    @FXML
    private void onEditar() {

    }

    @FXML
    private void onEliminar() {

    }

    @FXML
    private void onAvanzarEstado() {

    }
}