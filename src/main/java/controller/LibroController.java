package controller;

import model.Libro;
import persistence.PersistenciaBiblioteca;

import java.util.List;
import java.util.UUID;

public class LibroController {
    private final PersistenciaBiblioteca persistencia;
    private List<Libro> libros;

    public LibroController(PersistenciaBiblioteca persistencia) {
        this.persistencia = persistencia;
        this.libros = persistencia.leerLibros();
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public boolean agregarLibro(String titulo, String autor, String isbn, int anio) {
        String id = UUID.randomUUID().toString();
        Libro libro = new Libro(id, titulo, autor, isbn, anio);
        libros.add(libro);
        return persistencia.guardarLibros(libros);
    }

    public boolean eliminarLibro(String id) {
        Libro libro = buscarLibroPorId(id);
        if (libro != null && libro.isDisponible()) {
            libros.remove(libro);
            return persistencia.guardarLibros(libros);
        }
        return false;
    }

    public Libro buscarLibroPorId(String id) {
        return libros.stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return libros.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public List<Libro> getLibrosDisponibles() {
        return libros.stream().filter(Libro::isDisponible).toList();
    }

    public void actualizarDisponibilidad(String id, boolean disponible) {
        Libro libro = buscarLibroPorId(id);
        if (libro != null) {
            libro.setDisponible(disponible);
            persistencia.guardarLibros(libros);
        }
    }

    public void recargarLibros() {
        this.libros = persistencia.leerLibros();
    }
}