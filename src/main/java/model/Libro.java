package model;

public class Libro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anio;
    private boolean disponible;

    public Libro() {}

    public Libro(String id, String titulo, String autor, String isbn, int anio) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anio = anio;
        this.disponible = true;
    }

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }

    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }

    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getAnio() { return anio; }

    public void setAnio(int anio) { this.anio = anio; }

    public boolean isDisponible() { return disponible; }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return titulo + " - " + autor;
    }
}