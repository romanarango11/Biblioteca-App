package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Libro;

public class LibrosViewController extends BaseController {

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtAutor;

    @FXML
    private TextField txtIsbn;

    @FXML
    private TextField txtAnio;

    @FXML
    private TableView<Libro> tablaLibros;

    @FXML
    private TableColumn<Libro, String> colTitulo;

    @FXML
    private TableColumn<Libro, String> colAutor;

    @FXML
    private TableColumn<Libro, String> colIsbn;

    @FXML
    private TableColumn<Libro, Integer> colAnio;

    @FXML
    private TableColumn<Libro, Boolean> colDisponible;

    private ObservableList<Libro> librosObservable;

    @Override
    public void inicializar() {
        System.out.println("LibrosViewController.inicializar() - controlador: " + controlador);
        configurarColumnas();
        cargarLibros();
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colDisponible.setCellValueFactory(new PropertyValueFactory<>("disponible"));
    }

    private void cargarLibros() {
        if (controlador == null) {
            System.out.println("ERROR: controlador es null en LibrosViewController");
            return;
        }
        librosObservable = FXCollections.observableArrayList(controlador.getLibros());
        tablaLibros.setItems(librosObservable);
    }

    @FXML
    private void handleAgregar() {
        if (controlador == null) {
            mostrarAlerta("Error", "Controlador no inicializado");
            return;
        }

        try {
            String titulo = txtTitulo.getText().trim();
            String autor = txtAutor.getText().trim();
            String isbn = txtIsbn.getText().trim();
            String anioStr = txtAnio.getText().trim();

            if (titulo.isEmpty() || autor.isEmpty()) {
                mostrarAlerta("Error", "Titulo y autor son obligatorios");
                return;
            }

            int anio = anioStr.isEmpty() ? 0 : Integer.parseInt(anioStr);

            if (controlador.agregarLibro(titulo, autor, isbn, anio)) {
                limpiarCampos();
                cargarLibros();
                mostrarAlertaExito("Exito", "Libro agregado correctamente");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El año debe ser un número");
        }
    }

    @FXML
    private void handleEliminar() {
        if (controlador == null) {
            mostrarAlerta("Error", "Controlador no inicializado");
            return;
        }

        Libro seleccionado = tablaLibros.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Error", "Seleccione un libro");
            return;
        }

        if (!seleccionado.isDisponible()) {
            mostrarAlerta("Error", "No se puede eliminar un libro prestado");
            return;
        }

        if (controlador.eliminarLibro(seleccionado.getId())) {
            cargarLibros();
            mostrarAlertaExito("Exito", "Libro eliminado correctamente");
        }
    }

    @FXML
    private void handleActualizar() {
        cargarLibros();
    }

    private void limpiarCampos() {
        txtTitulo.clear();
        txtAutor.clear();
        txtIsbn.clear();
        txtAnio.clear();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarAlertaExito(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}