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
    @FXML private Label lblMensaje;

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
    public void onRegistrar() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/vista/vistaSecundaria.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();

            stage.setTitle("-Nueva Orden-");
            stage.setScene(scene);

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            actualizarTabla();
            actualizarIndicadores();

        } catch (Exception e) {
            lblMensaje.setText("ERROR! " + e.getMessage());
            e.printStackTrace();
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
    public void onEditar() {

        OrdenFila seleccionado = tabla.getSelectionModel().getSelectedItem();

        if("FINALIZADA".equals(seleccionado.getEstado())){
            this.lblMensaje.setText("Orden no se puede editar");
            return;
        }
        if (seleccionado == null) {
            lblMensaje.setText("ERROR! Debe seleccionar una solicitud");
            return;
        }

        if ("FINALIZADA".equals(seleccionado.getEstado())) {
            lblMensaje.setText("ERROR! No se puede editar una orden finalizada");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/vista/vistaSecundaria.fxml"));

            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));

            VistaSecundariaController controller = loader.getController();

            controller.cargarOrden(seleccionado.getOrden());

            stage.setTitle("-Editar Orden-");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            actualizarTabla();
            actualizarIndicadores();

        } catch (Exception e) {
            lblMensaje.setText("ERROR! " + e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {


        OrdenFila seleccionado = tabla.getSelectionModel().getSelectedItem();


        if("FINALIZADA".equals(seleccionado.getEstado())){
            this.lblMensaje.setText("Orden no se puede eliminar");
            return;
        }

        if ( seleccionado == null){
            this.lblMensaje.setText("Seleccione un elemento de la tabla...");
        }

        try {
            this.repository.eliminarOrden(seleccionado.getCodigo());

            actualizarTabla();
            actualizarIndicadores();

            this.lblMensaje.setText("Orden eliminada con exito!!");
        } catch (RuntimeException e) {
            this.lblMensaje.setText("ERROR! al eliminar orden "+e.getMessage() );
        }
    }

    @FXML
    private void onAvanzarEstado() {

        OrdenFila seleccionado = tabla.getSelectionModel().getSelectedItem();

        if(seleccionado==null){
            this.lblMensaje.setText("Seleccione un elemento de la tabla...");
            return;
        }

        try {

            this.repository.avanzarEstado(seleccionado.getCodigo());

            actualizarTabla();
            actualizarIndicadores();

            this.lblMensaje.setText("Estado actualizado correctamente!!");
        } catch (RuntimeException e) {
            this.lblMensaje.setText("ERROR! al avanzar estado de orden "+ e.getMessage());
        }
    }
}