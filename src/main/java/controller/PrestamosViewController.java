package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Libro;
import model.Prestamo;

import java.time.format.DateTimeFormatter;

public class PrestamosViewController extends BaseController {

    @FXML
    private ComboBox<Libro> comboLibros;

    @FXML
    private TextField txtUsuario;

    @FXML
    private TableView<Prestamo> tablaPrestamos;

    @FXML
    private TableColumn<Prestamo, String> colUsuario;

    @FXML
    private TableColumn<Prestamo, String> colLibro;

    @FXML
    private TableColumn<Prestamo, String> colFechaP;

    @FXML
    private TableColumn<Prestamo, String> colFechaD;

    @FXML
    private TableColumn<Prestamo, Boolean> colDevuelto;

    private ObservableList<Prestamo> prestamosObservable;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void inicializar() {
        System.out.println("PrestamosViewController.inicializar() - controlador: " + controlador);
        configurarColumnas();
        cargarPrestamos();
        cargarComboLibros();
    }

    private void configurarColumnas() {
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        colLibro.setCellValueFactory(new PropertyValueFactory<>("tituloLibro"));
        colDevuelto.setCellValueFactory(new PropertyValueFactory<>("devuelto"));

        colFechaP.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setText(null);
                else {
                    Prestamo p = getTableView().getItems().get(getIndex());
                    setText(p.getFechaPrestamo().format(formatter));
                }
            }
        });

        colFechaD.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setText(null);
                else {
                    Prestamo p = getTableView().getItems().get(getIndex());
                    setText(p.getFechaDevolucion().format(formatter));
                }
            }
        });
    }

    private void cargarPrestamos() {
        if (controlador == null) {
            System.out.println("ERROR: controlador es null en PrestamosViewController");
            return;
        }
        prestamosObservable = FXCollections.observableArrayList(controlador.getPrestamos());
        tablaPrestamos.setItems(prestamosObservable);
    }

    private void cargarComboLibros() {
        if (controlador == null) {
            System.out.println("ERROR: controlador es null en PrestamosViewController");
            return;
        }
        comboLibros.setItems(FXCollections.observableArrayList(controlador.getLibrosDisponibles()));
        comboLibros.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Libro item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getTitulo() + " - " + item.getAutor());
            }
        });
    }

    @FXML
    private void handlePrestar() {
        if (controlador == null) {
            mostrarAlerta("Error", "Controlador no inicializado");
            return;
        }

        Libro libro = comboLibros.getValue();
        String usuario = txtUsuario.getText().trim();

        if (libro == null) {
            mostrarAlerta("Error", "Seleccione un libro");
            return;
        }

        if (usuario.isEmpty()) {
            mostrarAlerta("Error", "Ingrese el nombre del usuario");
            return;
        }

        if (controlador.realizarPrestamo(libro.getId(), usuario)) {
            cargarPrestamos();
            cargarComboLibros();
            txtUsuario.clear();
            mostrarAlertaExito("Exito", "Prestamo realizado correctamente");
        } else {
            mostrarAlerta("Error", "No se pudo realizar el prestamo");
        }
    }

    @FXML
    private void handleDevolver() {
        if (controlador == null) {
            mostrarAlerta("Error", "Controlador no inicializado");
            return;
        }

        Prestamo seleccionado = tablaPrestamos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Error", "Seleccione un prestamo de la tabla");
            return;
        }

        if (seleccionado.isDevuelto()) {
            mostrarAlerta("Error", "Este libro ya fue devuelto");
            return;
        }

        if (controlador.devolverLibro(seleccionado.getIdPrestamo())) {
            cargarPrestamos();
            cargarComboLibros();
            mostrarAlertaExito("Exito", "Libro devuelto correctamente");
        } else {
            mostrarAlerta("Error", "No se pudo devolver el libro");
        }
    }

    @FXML
    private void handleActualizar() {
        cargarPrestamos();
        cargarComboLibros();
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