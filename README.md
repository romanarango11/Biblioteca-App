# Biblioteca MVC

Sistema de gestion bibliotecaria desarrollado en Java con JavaFX. Aplicacion de escritorio para administracion de libros, prestamos y usuarios.

## Tecnologias

- Java 17
- JavaFX
- Maven
- Gson

## Funcionalidades

- Login y registro de usuarios
- Gestion de libros (CRUD)
- Gestion de prestamos
- Persistencia en archivos JSON

## Estructura del proyecto

Biblioteca/
├── data/
│   ├── libros.json
│   ├── prestamos.json
│   └── usuarios.json
├── src/
│   └── main/
│       ├── java/
│       │   ├── app/
│       │   │   ├── MainApp.java
│       │   │   └── Launch.java
│       │   ├── controller/
│       │   │   ├── BaseController.java
│       │   │   ├── MainController.java
│       │   │   ├── LoginController.java
│       │   │   ├── RegistroController.java
│       │   │   ├── MainViewController.java
│       │   │   ├── LibrosViewController.java
│       │   │   └── PrestamosViewController.java
│       │   ├── model/
│       │   │   ├── Libro.java
│       │   │   ├── Prestamo.java
│       │   │   └── Usuario.java
│       │   └── persistence/
│       │       └── PersistenciaBiblioteca.java
│       └── resources/
│           └── view/
│               ├── Login.fxml
│               ├── RegistroView.fxml
│               ├── MainView.fxml
│               ├── LibrosView.fxml
│               ├── PrestamosView.fxml
│               └── estilos.css
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml

## Instalacion

1. Clonar el repositorio
2. Abrir con IDE compatible con Maven
3. Ejecutar la clase app.Launch

## Uso

Credenciales por defecto:

Usuario: admin
Contrasena: 1234
Rol: ADMIN

Usuario: biblio
Contrasena: 1234
Rol: BIBLIOTECARIO

## Persistencia

Los datos se almacenan en archivos JSON en la carpeta data/

## Licencia

Proyecto academico sin fines comerciales.

## Autor

Roman Arango
