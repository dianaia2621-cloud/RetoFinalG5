package es.biblioteca.servicio;

import es.biblioteca.dao.*;
import modelo.*;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class PrestamoServicio {

    private PrestamoDAO prestamoDAO = new PrestamoDAO();
    private PrestamoLibroDAO prestamoLibroDAO = new PrestamoLibroDAO();
    private LibroDAO libroDAO = new LibroDAO();

    public boolean validarPrestamo(String idPrestamo, String idUsuario, String fecha, String limite) {

        if (idPrestamo.isBlank() || idUsuario.isBlank() || fecha.isBlank() || limite.isBlank()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            return false;
        }

        if (!idPrestamo.matches("\\d+") || !idUsuario.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "ID y Usuario deben ser numéricos");
            return false;
        }

        return true;
    }

    public void registrarPrestamo(String idPrestamo, String idUsuario, String fecha, String limite) throws Exception {

        Prestamo p = new Prestamo(
                Integer.parseInt(idPrestamo),
                Integer.parseInt(idUsuario),
                LocalDate.parse(fecha),
                LocalDate.parse(limite)
        );

        prestamoDAO.insertarPrestamo(p);
    }

    public void agregarLibro(int idPrestamo, int idLibro) throws Exception {

        PrestamoLibro pl = new PrestamoLibro(idPrestamo, idLibro);
        prestamoLibroDAO.agregarLibroAPrestamo(idPrestamo, idLibro);

        libroDAO.actualizarDisponibilidad(idLibro, false);
    }

    public void devolverLibro(int idPrestamo, int idLibro) throws Exception {

        prestamoLibroDAO.quitarLibroDePrestamo(idPrestamo, idLibro);

        libroDAO.actualizarDisponibilidad(idLibro, true);
    }

    public List<Prestamo> obtenerPrestamos() throws Exception {
        return prestamoDAO.listarPrestamos();
    }
}
