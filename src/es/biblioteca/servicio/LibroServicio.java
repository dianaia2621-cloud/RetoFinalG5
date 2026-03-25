package es.biblioteca.servicio;

import es.biblioteca.dao.LibroDAO;
import modelo.Libro;

import javax.swing.*;

public class LibroServicio {

    private LibroDAO dao = new LibroDAO();

    public boolean validarLibro(String id, String titulo, String autor, String anio) {

        if (id.isBlank() || titulo.isBlank() || autor.isBlank() || anio.isBlank()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            return false;
        }

        if (!id.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numérico");
            return false;
        }

        if (!anio.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(null, "El año debe tener 4 dígitos");
            return false;
        }

        return true;
    }

    public void agregarLibro(String id, String titulo, String autor, String anio) throws Exception {

        Libro l = new Libro(
                Integer.parseInt(id),
                titulo,
                autor,
                Integer.parseInt(anio),
                true
        );

        dao.insertarLibro(l);
    }

    public void eliminarLibro(int id) throws Exception {
        dao.borrarLibro(id);
    }

    public java.util.List<Libro> obtenerLibros() throws Exception {
        return dao.listarLibros();
    }
}
