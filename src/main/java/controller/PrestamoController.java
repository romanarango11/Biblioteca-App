package controller;

import model.Libro;
import model.Prestamo;
import persistence.PersistenciaBiblioteca;

import java.util.List;
import java.util.UUID;

public class PrestamoController {
    private final PersistenciaBiblioteca persistencia;
    private final LibroController libroController;
    private List<Prestamo> prestamos;

    public PrestamoController(PersistenciaBiblioteca persistencia, LibroController libroController) {
        this.persistencia = persistencia;
        this.libroController = libroController;
        this.prestamos = persistencia.leerPrestamos();
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public List<Prestamo> getPrestamosActivos() {
        return prestamos.stream().filter(p -> !p.isDevuelto()).toList();
    }

    public boolean realizarPrestamo(String idLibro, String nombreUsuario) {
        Libro libro = libroController.buscarLibroPorId(idLibro);
        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        String idPrestamo = UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo(idPrestamo, idLibro, libro.getTitulo(), nombreUsuario);
        prestamos.add(prestamo);

        libro.setDisponible(false);
        libroController.actualizarDisponibilidad(idLibro, false);

        return persistencia.guardarPrestamos(prestamos);
    }

    public boolean devolverLibro(String idPrestamo) {
        Prestamo prestamo = prestamos.stream()
                .filter(p -> p.getIdPrestamo().equals(idPrestamo) && !p.isDevuelto())
                .findFirst()
                .orElse(null);

        if (prestamo == null) return false;

        prestamo.setDevuelto(true);
        libroController.actualizarDisponibilidad(prestamo.getIdLibro(), true);

        return persistencia.guardarPrestamos(prestamos);
    }

    public List<Prestamo> buscarPrestamosPorUsuario(String nombre) {
        return prestamos.stream()
                .filter(p -> p.getNombreUsuario().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }

    public void recargarPrestamos() {
        this.prestamos = persistencia.leerPrestamos();
    }
}