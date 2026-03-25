package es.biblioteca.dao;

import modelo.AccesoBD;
import modelo.PrestamoLibro;

import java.sql.*;

import interfaces.IPrestamoLibroDAO;

public class PrestamoLibroDAO implements IPrestamoLibroDAO {

    private final String SQL_INSERTAR = "INSERT INTO PRESTAMO_LIBRO VALUES (?,?)";
    private final String SQL_BORRAR = "DELETE FROM PRESTAMO_LIBRO WHERE ID_PRESTAMO=? AND ID_LIBRO=?";

    @Override
    public void agregarLibroAPrestamo(int idPrestamo, int idLibro) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_INSERTAR)) {

            stmt.setInt(1, idPrestamo);
            stmt.setInt(2, idLibro);

            stmt.executeUpdate();
        }
    }

    @Override
    public void quitarLibroDePrestamo(int idPrestamo, int idLibro) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_BORRAR)) {

            stmt.setInt(1, idPrestamo);
            stmt.setInt(2, idLibro);

            stmt.executeUpdate();
        }
    }

	
}
