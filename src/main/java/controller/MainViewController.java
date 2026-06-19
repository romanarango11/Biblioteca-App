package controller;

import app.MainApp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class MainViewController extends BaseController {

    @FXML
    private Label lblUsuario;

    @FXML
    private TabPane tabPane;

    @Override
    public void inicializar() {
        if (controlador.getUsuarioActual() != null) {
            lblUsuario.setText("Bienvenido: " + controlador.getUsuarioActual().getNombre());
        }

        // Cargar manualmente las vistas hijas con el controlador
        cargarVistaHija("LibrosView.fxml", 0);
        cargarVistaHija("PrestamosView.fxml", 1);
    }

    private void cargarVistaHija(String fxmlFile, int index) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/view/" + fxmlFile));
            VBox content = loader.load();

            // Obtener el controlador de la vista hija y pasarle el MainController
            Object childController = loader.getController();
            if (childController instanceof BaseController) {
                ((BaseController) childController).setControlador(controlador);
                ((BaseController) childController).inicializar();
            }

            // Asignar el contenido al Tab correspondiente
            Tab tab = tabPane.getTabs().get(index);
            tab.setContent(content);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout() {
        controlador.logout();
        MainApp.cargarVista("/view/Login.fxml", "Sistema de Biblioteca - Inicio", 700, 500);
    }
}