package persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Libro;
import model.Prestamo;
import model.Usuario;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaBiblioteca {

    private static final String DIRECTORIO_DATOS = "data/";
    private static final String LIBROS_JSON = DIRECTORIO_DATOS + "libros.json";
    private static final String PRESTAMOS_JSON = DIRECTORIO_DATOS + "prestamos.json";
    private static final String USUARIOS_JSON = DIRECTORIO_DATOS + "usuarios.json";

    private final Gson gson;

    public PersistenciaBiblioteca() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, (com.google.gson.JsonSerializer<LocalDate>)
                        (src, typeOfSrc, context) ->
                                context.serialize(src.format(DateTimeFormatter.ISO_LOCAL_DATE)))
                .registerTypeAdapter(LocalDate.class, (com.google.gson.JsonDeserializer<LocalDate>)
                        (json, typeOfT, context) ->
                                LocalDate.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE))
                .create();
        crearDirectorioSiNoExiste();
        crearUsuariosPorDefecto();
        crearLibrosPorDefecto();
    }

    private void crearDirectorioSiNoExiste() {
        File directorio = new File(DIRECTORIO_DATOS);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }

    private void crearUsuariosPorDefecto() {
        List<Usuario> usuarios = leerUsuarios();
        if (usuarios.isEmpty()) {
            usuarios.add(new Usuario("Administrador", "admin", "1234", "ADMIN"));
            usuarios.add(new Usuario("Bibliotecario", "biblio", "1234", "BIBLIOTECARIO"));
            guardarUsuarios(usuarios);
        }
    }

    private void crearLibrosPorDefecto() {
        List<Libro> libros = leerLibros();
        if (libros.isEmpty()) {
            libros.add(new Libro("1", "Cien años de soledad", "Gabriel Garcia Marquez", "978-8437604947", 1967));
            libros.add(new Libro("2", "El principito", "Antoine de Saint-Exupery", "978-8426141594", 1943));
            libros.add(new Libro("3", "Don Quijote de la Mancha", "Miguel de Cervantes", "978-8420412146", 1605));
            guardarLibros(libros);
        }
    }

    //Libros
    public List<Libro> leerLibros() {
        List<Libro> lista = new ArrayList<>();
        try {
            File archivo = new File(LIBROS_JSON);
            if (!archivo.exists() || archivo.length() == 0) return lista;
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                Type tipo = new TypeToken<ArrayList<Libro>>() {}.getType();
                List<Libro> datos = gson.fromJson(br, tipo);
                if (datos != null) lista.addAll(datos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean guardarLibros(List<Libro> libros) {
        try {
            File archivo = new File(LIBROS_JSON);
            archivo.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(archivo)) {
                gson.toJson(libros, fw);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    //Prestamos
    public List<Prestamo> leerPrestamos() {
        List<Prestamo> lista = new ArrayList<>();
        try {
            File archivo = new File(PRESTAMOS_JSON);
            if (!archivo.exists() || archivo.length() == 0) return lista;
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                Type tipo = new TypeToken<ArrayList<Prestamo>>() {}.getType();
                List<Prestamo> datos = gson.fromJson(br, tipo);
                if (datos != null) lista.addAll(datos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean guardarPrestamos(List<Prestamo> prestamos) {
        try {
            File archivo = new File(PRESTAMOS_JSON);
            archivo.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(archivo)) {
                gson.toJson(prestamos, fw);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    //Usuarios
    public List<Usuario> leerUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try {
            File archivo = new File(USUARIOS_JSON);
            if (!archivo.exists() || archivo.length() == 0) return lista;
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                Type tipo = new TypeToken<ArrayList<Usuario>>() {}.getType();
                List<Usuario> datos = gson.fromJson(br, tipo);
                if (datos != null) lista.addAll(datos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean guardarUsuarios(List<Usuario> usuarios) {
        try {
            File archivo = new File(USUARIOS_JSON);
            archivo.getParentFile().mkdirs();
            try (FileWriter fw = new FileWriter(archivo)) {
                gson.toJson(usuarios, fw);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}