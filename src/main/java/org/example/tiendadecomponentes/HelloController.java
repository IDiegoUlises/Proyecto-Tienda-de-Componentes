package org.example.tiendadecomponentes;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.tiendadecomponentes.dao.ImplementarDao;
import org.example.tiendadecomponentes.dao.PersistenciaException;
import org.example.tiendadecomponentes.modelo.Bobina;
import org.example.tiendadecomponentes.modelo.ModeloComponente;
import org.example.tiendadecomponentes.modelo.Resistencia;

public class HelloController {

    private final ImplementarDao dao = new ImplementarDao();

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
    @FXML private Button btnCancelar;

    @FXML private TableView<ModeloComponente> tabla;
    @FXML private TableColumn<ModeloComponente, Integer> colId;
    @FXML private TableColumn<ModeloComponente, String> colTipo;
    @FXML private TableColumn<ModeloComponente, String> colNombre;
    @FXML private TableColumn<ModeloComponente, String> colMarca;
    @FXML private TableColumn<ModeloComponente, String> colEstado;
    @FXML private TableColumn<ModeloComponente, String> colDetalle;

    @FXML private Label lblMensaje;

    /** Registro que se está editando; null cuando el formulario registra uno nuevo. */
    private ModeloComponente enEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList("Bobina", "Resistencia"));
        cbEstado.setItems(FXCollections.observableArrayList("Nuevo", "Usado", "Reacondicionado"));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoComponente()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreComponente()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarcaComponente()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstadoComponente()));
        colDetalle.setCellValueFactory(c -> new SimpleStringProperty(formatearDetalle(c.getValue())));

        tabla.setPlaceholder(new Label("No hay componentes para mostrar."));

        limpiarFormulario();
        cargarTabla();
    }

    // ---------------------------------------------------------------- acciones

    @FXML
    private void onRegistrar() {
        if (!hayDao()) {
            return;
        }
        ModeloComponente componente;
        try {
            componente = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                dao.insertar(componente);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(componente) + " registrado correctamente.");
            } else {
                componente.setId(enEdicion.getId());
                dao.actualizar(componente);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(componente) + " actualizado correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEditar() {
        ModeloComponente seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un componente de la tabla para editar.");
            return;
        }
        enEdicion = seleccionado;
        cbTipo.setValue(seleccionado instanceof Bobina ? "Bobina" : "Resistencia");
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

        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtNombre.requestFocus();
        mostrarInfo("Editando " + describir(seleccionado)
                + ". Modifica los datos y presiona Guardar cambios.");
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminar() {
        if (!hayDao()) {
            return;
        }
        ModeloComponente seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un componente de la tabla para eliminar.");
            return;
        }
        try {
            dao.eliminar(seleccionado.getId());
            if (enEdicion != null && enEdicion.getId() == seleccionado.getId()) {
                limpiarFormulario();
            }
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    // ---------------------------------------------------------------- apoyo

    private void cargarTabla() {
        if (!hayDao()) {
            tabla.getItems().clear();
            return;
        }
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de componenteDao asignada en el controlador.");
            return false;
        }
        return true;
    }

    private ModeloComponente crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de componente.");
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        String marca = txtMarca.getText().trim();
        if (marca.isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        String estado = cbEstado.getValue();
        if (estado == null) {
            throw new IllegalArgumentException("Selecciona el estado del componente.");
        }
        String encapsulado = txtEncapsulado.getText().trim();
        if (encapsulado.isEmpty()) {
            throw new IllegalArgumentException("El encapsulado no puede estar vacío.");
        }
        int tolerancia = leerEntero(txtTolerancia.getText(), "Tolerancia: debe ser un número entero.");

        if ("Bobina".equals(tipo)) {
            int voltaje = leerEntero(txtVoltajeBobina.getText(), "Voltaje: debe ser un número entero.");
            return new Bobina(estado, marca, nombre, "Bobina", encapsulado, tolerancia, voltaje);
        }
        int valor = leerEntero(txtValorResistencia.getText(), "Valor de resistencia: debe ser un número entero.");
        int voltajeMax = leerEntero(txtVoltajeMax.getText(), "Voltaje máximo: debe ser un número entero.");
        return new Resistencia(estado, marca, nombre, "Resistencia", encapsulado, valor, tolerancia, voltajeMax);
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void actualizarCamposPorTipo() {
        boolean esBobina = "Bobina".equals(cbTipo.getValue());
        boolean esResistencia = "Resistencia".equals(cbTipo.getValue());
        txtVoltajeBobina.setDisable(!esBobina);
        txtValorResistencia.setDisable(!esResistencia);
        txtVoltajeMax.setDisable(!esResistencia);
    }

    private void limpiarFormulario() {
        enEdicion = null;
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
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }

    private String describir(ModeloComponente registro) {
        return registro.getNombreComponente() + " (" + registro.getTipoComponente() + ")";
    }

    private String formatearDetalle(ModeloComponente c) {
        if (c instanceof Bobina b) {
            return b.getTipoEncapsulado() + " | " + b.getVoltaje() + "V | ±" + b.getTolerencia() + "%";
        }
        if (c instanceof Resistencia r) {
            return r.getValorResistencia() + "Ω | " + r.getTipoEncapsulado() + " | " + r.getVoltajeMaximo() + "V | ±" + r.getTolerancia() + "%";
        }
        return "";
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}