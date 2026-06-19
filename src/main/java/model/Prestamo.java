package model;

import java.time.LocalDate;

public class Prestamo {
    private String idPrestamo;
    private String idLibro;
    private String tituloLibro;
    private String nombreUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean devuelto;

    public Prestamo() {}

    public Prestamo(String idPrestamo, String idLibro, String tituloLibro, String nombreUsuario) {
        this.idPrestamo = idPrestamo;
        this.idLibro = idLibro;
        this.tituloLibro = tituloLibro;
        this.nombreUsuario = nombreUsuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = LocalDate.now().plusDays(7);
        this.devuelto = false;
    }

    public String getIdPrestamo() { return idPrestamo; }

    public void setIdPrestamo(String idPrestamo) { this.idPrestamo = idPrestamo; }

    public String getIdLibro() { return idLibro; }

    public void setIdLibro(String idLibro) { this.idLibro = idLibro; }

    public String getTituloLibro() { return tituloLibro; }

    public void setTituloLibro(String tituloLibro) { this.tituloLibro = tituloLibro; }

    public String getNombreUsuario() { return nombreUsuario; }

    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public LocalDate getFechaPrestamo() { return fechaPrestamo; }

    public void setFechaPrestamo(LocalDate fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDate getFechaDevolucion() { return fechaDevolucion; }

    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public boolean isDevuelto() { return devuelto; }

    public void setDevuelto(boolean devuelto) { this.devuelto = devuelto; }
}