package controller;

import model.Libro;
import model.Prestamo;
import model.Usuario;
import persistence.PersistenciaBiblioteca;

import java.util.List;
import java.util.UUID;

public class MainController {
    private final PersistenciaBiblioteca persistencia;
    private Usuario usuarioActual;

    public MainController() {
        this.persistencia = new PersistenciaBiblioteca();
        this.usuarioActual = null;
    }

    public PersistenciaBiblioteca getPersistencia() {
        return persistencia;
    }

    //Usuarios
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    public boolean login(String usuario, String contrasena) {
        List<Usuario> usuarios = persistencia.leerUsuarios();
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario) && u.getContrasena().equals(contrasena)) {
                usuarioActual = u;
                return true;
            }
        }
        return false;
    }

    public void logout() {
        usuarioActual = null;
    }

    //Libros
    public List<Libro> getLibros() {
        return persistencia.leerLibros();
    }

    public boolean agregarLibro(String titulo, String autor, String isbn, int anio) {
        String id = UUID.randomUUID().toString();
        Libro libro = new Libro(id, titulo, autor, isbn, anio);
        List<Libro> libros = persistencia.leerLibros();
        libros.add(libro);
        return persistencia.guardarLibros(libros);
    }

    public boolean eliminarLibro(String id) {
        List<Libro> libros = persistencia.leerLibros();
        Libro libro = buscarLibroPorId(id);
        if (libro != null && libro.isDisponible()) {
            libros.remove(libro);
            return persistencia.guardarLibros(libros);
        }
        return false;
    }

    public Libro buscarLibroPorId(String id) {
        return persistencia.leerLibros().stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Libro> getLibrosDisponibles() {
        return persistencia.leerLibros().stream()
                .filter(Libro::isDisponible)
                .toList();
    }

    public void actualizarDisponibilidad(String id, boolean disponible) {
        List<Libro> libros = persistencia.leerLibros();
        for (Libro l : libros) {
            if (l.getId().equals(id)) {
                l.setDisponible(disponible);
                break;
            }
        }
        persistencia.guardarLibros(libros);
    }

    //Prestamos
    public List<Prestamo> getPrestamos() {
        return persistencia.leerPrestamos();
    }

    public List<Prestamo> getPrestamosActivos() {
        return persistencia.leerPrestamos().stream()
                .filter(p -> !p.isDevuelto())
                .toList();
    }

    public boolean realizarPrestamo(String idLibro, String nombreUsuario) {
        Libro libro = buscarLibroPorId(idLibro);
        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        String idPrestamo = UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo(idPrestamo, idLibro, libro.getTitulo(), nombreUsuario);

        List<Prestamo> prestamos = persistencia.leerPrestamos();
        prestamos.add(prestamo);
        persistencia.guardarPrestamos(prestamos);

        actualizarDisponibilidad(idLibro, false);
        return true;
    }

    public boolean devolverLibro(String idPrestamo) {
        List<Prestamo> prestamos = persistencia.leerPrestamos();
        Prestamo prestamo = prestamos.stream()
                .filter(p -> p.getIdPrestamo().equals(idPrestamo) && !p.isDevuelto())
                .findFirst()
                .orElse(null);

        if (prestamo == null) return false;

        prestamo.setDevuelto(true);
        persistencia.guardarPrestamos(prestamos);

        actualizarDisponibilidad(prestamo.getIdLibro(), true);
        return true;
    }
}