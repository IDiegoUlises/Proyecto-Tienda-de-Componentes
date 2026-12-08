package org.example.tiendadecomponentes;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.tiendadecomponentes.modelo.Bobina;
import org.example.tiendadecomponentes.modelo.ModeloComponente;
import org.example.tiendadecomponentes.modelo.Resistencia;

public class HelloController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtMarca;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtEncapsulado;
    @FXML private TextField txtTolerancia;
    @FXML private TextField txtVoltajeBobina;
    @FXML private TextField txtValorResistencia;
    @FXML private TextField txtVoltajeMax;
    @FXML private Button btnRegistrar;
    @FXML private Label lblMensaje;

    @FXML private TableView<ModeloComponente> tabla;
    @FXML private TableColumn<ModeloComponente, Integer> colId;
    @FXML private TableColumn<ModeloComponente, String> colTipo;
    @FXML private TableColumn<ModeloComponente, String> colNombre;
    @FXML private TableColumn<ModeloComponente, String> colMarca;
    @FXML private TableColumn<ModeloComponente, String> colEstado;
    @FXML private TableColumn<ModeloComponente, String> colDetalle;

    private final ObservableList<ModeloComponente> listaComponentes = FXCollections.observableArrayList();
    private ModeloComponente componenteEnEdicion = null;

    @FXML
    public void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList("Bobina", "Resistencia"));
        cbEstado.setItems(FXCollections.observableArrayList("Nuevo", "Usado", "Reacondicionado"));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoComponente"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreComponente"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marcaComponente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoComponente"));

        colDetalle.setCellValueFactory(cell -> {
            ModeloComponente c = cell.getValue();
            if (c instanceof Bobina b) {
                return new SimpleStringProperty(b.getTipoEncapsulado() + " | " + b.getVoltaje() + "V | ±" + b.getTolerancia() + "%");
            } else if (c instanceof Resistencia r) {
                return new SimpleStringProperty(r.getValorResistencia() + "Ω | " + r.getTipoEncapsulado() + " | " + r.getVoltajeMaximo() + "V | ±" + r.getTolerancia() + "%");
            }
            return new SimpleStringProperty("");
        });

        tabla.setItems(listaComponentes);
        actualizarCamposPorTipo();
    }

    @FXML
    private void onCambioTipo() {
        actualizarCamposPorTipo();
    }

    private void actualizarCamposPorTipo() {
        String tipo = cbTipo.getValue();
        boolean esBobina = "Bobina".equals(tipo);
        boolean esResistencia = "Resistencia".equals(tipo);

        txtVoltajeBobina.setDisable(!esBobina);
        txtValorResistencia.setDisable(!esResistencia);
        txtVoltajeMax.setDisable(!esResistencia);
    }

    @FXML
    private void onRegistrar() {
        try {
            String tipo = cbTipo.getValue();
            String nombre = txtNombre.getText().trim();
            String marca = txtMarca.getText().trim();
            String estado = cbEstado.getValue();
            String encapsulado = txtEncapsulado.getText().trim();

            if (tipo == null || nombre.isEmpty() || marca.isEmpty() || estado == null || encapsulado.isEmpty()) {
                mostrarMensaje("Completa todos los campos generales.", true);
                return;
            }

            int tolerancia = Integer.parseInt(txtTolerancia.getText().trim());

            if ("Bobina".equals(tipo)) {
                int voltaje = Integer.parseInt(txtVoltajeBobina.getText().trim());
                if (componenteEnEdicion instanceof Bobina b) {
                    b.setNombreComponente(nombre);
                    b.setMarcaComponente(marca);
                    b.setEstadoComponente(estado);
                    b.setTipoEncapsulado(encapsulado);
                    b.setTolerencia(tolerancia);
                    b.setVoltaje(voltaje);
                    tabla.refresh();
                    mostrarMensaje("Bobina actualizada.", false);
                } else {
                    listaComponentes.add(new Bobina(estado, marca, nombre, tipoBobina, encapsulado, tolerancia, voltaje));
                    mostrarMensaje("Bobina registrada.", false);
                }
            } else if ("Resistencia".equals(tipo)) {
                int valor = Integer.parseInt(txtValorResistencia.getText().trim());
                int voltajeMax = Integer.parseInt(txtVoltajeMax.getText().trim());
                if (componenteEnEdicion instanceof Resistencia r) {
                    r.setNombreComponente(nombre);
                    r.setMarcaComponente(marca);
                    r.setEstadoComponente(estado);
                    r.setTipoEncapsulado(encapsulado);
                    r.setTolerancia(tolerancia);
                    r.setValorResistencia(valor);
                    r.setVoltajeMaximo(voltajeMax);
                    tabla.refresh();
                    mostrarMensaje("Resistencia actualizada.", false);
                } else {
                    listaComponentes.add(new Resistencia(estado, marca, nombre, encapsulado, valor, tolerancia, voltajeMax));
                    mostrarMensaje("Resistencia registrada.", false);
                }
            }
            limpiarFormulario();
        } catch (NumberFormatException e) {
            mostrarMensaje("Error: Tolerancia, voltaje y valor deben ser números enteros.", true);
        }
    }

    @FXML
    private void onEditar() {
        ModeloComponente seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un componente de la tabla para editar.", true);
            return;
        }
        componenteEnEdicion = seleccionado;
        cbTipo.setValue(seleccionado.getTipoComponente());
        cbTipo.setDisable(true);
        txtNombre.setText(seleccionado.getNombreComponente());
        txtMarca.setText(seleccionado.getMarcaComponente());
        cbEstado.setValue(seleccionado.getEstadoComponente());

        if (seleccionado instanceof Bobina b) {
            txtEncapsulado.setText(b.getTipoEncapsulado());
            txtTolerancia.setText(String.valueOf(b.getTolerencia()));
            txtVoltajeBobina.setText(String.valueOf(b.getVoltaje()));
        } else if (seleccionado instanceof Resistencia r) {
            txtEncapsulado.setText(r.getTipoEncapsulado());
            txtTolerancia.setText(String.valueOf(r.getTolerancia()));
            txtValorResistencia.setText(String.valueOf(r.getValorResistencia()));
            txtVoltajeMax.setText(String.valueOf(r.getVoltajeMaximo()));
        }
        actualizarCamposPorTipo();
        btnRegistrar.setText("Guardar cambios");
        mostrarMensaje("Editando ID " + seleccionado.getId(), false);
    }

    @FXML
    private void onEliminar() {
        ModeloComponente seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un componente de la tabla para eliminar.", true);
            return;
        }
        listaComponentes.remove(seleccionado);
        if (seleccionado == componenteEnEdicion) {
            limpiarFormulario();
        }
        mostrarMensaje("Componente eliminado.", false);
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarMensaje("Edición cancelada.", false);
    }

    private void limpiarFormulario() {
        componenteEnEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtNombre.clear();
        txtMarca.clear();
        cbEstado.setValue(null);
        txtEncapsulado.clear();
        txtTolerancia.clear();
        txtVoltajeBobina.clear();
        txtValorResistencia.clear();
        txtVoltajeMax.clear();
        btnRegistrar.setText("Registrar");
        actualizarCamposPorTipo();
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError ? "-fx-text-fill: #c62828; -fx-font-weight: bold;"
                : "-fx-text-fill: #2e7d32; -fx-font-weight: bold;");
    }
}
