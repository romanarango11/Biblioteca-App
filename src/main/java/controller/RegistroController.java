package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Usuario;

public class RegistroController extends BaseController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private PasswordField txtConfirmar;

    @FXML
    private ComboBox<String> comboRol;

    @Override
    public void inicializar() {
        comboRol.getItems().setAll("BIBLIOTECARIO", "CONSULTA");
        comboRol.setValue("CONSULTA");
    }

    @FXML
    private void handleRegistrar() {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();
        String confirmar = txtConfirmar.getText();
        String rol = comboRol.getValue();

        if (nombre.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios");
            return;
        }

        if (!contrasena.equals(confirmar)) {
            mostrarAlerta("Error", "Las contraseñas no coinciden");
            txtContrasena.clear();
            txtConfirmar.clear();
            return;
        }

        // Verificar si el usuario ya existe
        boolean existe = controlador.getPersistencia().leerUsuarios().stream()
                .anyMatch(u -> u.getUsuario().equals(usuario));

        if (existe) {
            mostrarAlerta("Error", "El usuario ya existe");
            txtUsuario.clear();
            return;
        }

        Usuario nuevo = new Usuario(nombre, usuario, contrasena, rol);
        var usuarios = controlador.getPersistencia().leerUsuarios();
        usuarios.add(nuevo);

        if (controlador.getPersistencia().guardarUsuarios(usuarios)) {
            mostrarAlertaExito("Registro exitoso", "Usuario registrado correctamente");
            MainApp.cargarVista("/view/Login.fxml", "Sistema de Biblioteca - Inicio", 700, 500);
        } else {
            mostrarAlerta("Error", "No se pudo registrar el usuario");
        }
    }

    @FXML
    private void handleCancelar() {
        MainApp.cargarVista("/view/Login.fxml", "Sistema de Biblioteca - Inicio", 700, 500);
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