# Biblioteca - DAM Full Stack Project

## Descripción
Aplicación de gestión de biblioteca desarrollada en Java con interfaz gráfica Swing
y base de datos MySQL. Permite gestionar libros, usuarios, categorías y préstamos.

## Tecnologías utilizadas
- Java 22
- Swing (AWT)
- MySQL
- JDBC
- XML

## Estructura del proyecto
- `es.biblioteca.dao` — Capa de acceso a datos (JDBC)
- `es.biblioteca.servicio` — Capa de lógica de negocio
- `interfaces` — Interfaces propias del proyecto
- `modelo` — Clases del modelo de datos
- `ventanas` — Interfaz gráfica de usuario (Swing)

## Funcionalidades
- CRUD completo de libros, usuarios, categorías y préstamos
- Gestión de préstamos y devoluciones de libros
- Exportación de categorías a fichero XML
- Llamada a procedimientos almacenados de MySQL desde Java
- Validación de datos en formularios

## Base de datos
La base de datos se llama `BIBLIOTECA` y contiene las tablas:
- `USUARIO` — Datos de los usuarios
- `LIBRO` — Catálogo de libros
- `CATEGORIA` — Categorías de libros
- `PRESTAMO` — Registro de préstamos
- `PRESTAMO_LIBRO` — Relación entre préstamos y libros

## Procedimientos almacenados
- `AnadirUsuario` — Inserta un usuario con manejo de excepciones
- `BuscarLibroPorAutor` — Busca libros por autor
- `InsertarLibro` — Inserta un libro
- `VerPrestamos` — Muestra préstamos con nombre de usuario
- `LibrosPorCategoria` — Lista libros de una categoría
- `ContarLibrosPrestados` — Cuenta libros no disponibles
- `BuscarIdUsuario` — Busca el ID de un usuario por nombre
- `MostrarPrestamosVencidos` — Lista préstamos vencidos usando cursor

## Configuración
Editar el fichero `configClase.properties` con los datos de conexión:
```
Conn=jdbc:mysql://localhost:3306/BIBLIOTECA
DBUser=tu_usuario
DBPass=tu_contraseña
```

## Autores
Proyecto desarrollado por el equipo de 1DAM como reto final del curso.