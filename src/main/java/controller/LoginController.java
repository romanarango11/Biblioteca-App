package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class LoginController extends BaseController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private Button btnLogin;

    @FXML
    private Hyperlink linkRegistro;

    @Override
    public void inicializar() {
        // Configurar evento de Enter para login
        txtContrasena.setOnAction(e -> handleLogin());
    }

    @FXML
    private void handleLogin() {
        String usuario = txtUsuario.getText();
        String contrasena = txtContrasena.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta("Error", "Ingrese usuario y contraseña");
            return;
        }

        if (controlador.login(usuario, contrasena)) {
            MainApp.cargarVista("/view/MainView.fxml", "Sistema de Biblioteca", 950, 650);
        } else {
            mostrarAlerta("Error", "Usuario o contraseña incorrectos");
            txtContrasena.clear();
        }
    }

    @FXML
    private void handleRegistro() {
        MainApp.cargarVista("/view/RegistroView.fxml", "Registro de Usuario", 500, 400);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}