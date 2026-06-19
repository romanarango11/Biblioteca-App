package controller;

public abstract class BaseController {
    protected MainController controlador;

    public void setControlador(MainController controlador) {
        this.controlador = controlador;
    }

    public abstract void inicializar();
}