package es.biblioteca.dao;

import modelo.AccesoBD;
import modelo.Prestamo;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

import interfaces.IPrestamoDAO;

public class PrestamoDAO implements IPrestamoDAO {

    private final String SQL_LISTAR = "SELECT * FROM PRESTAMO";
    private final String SQL_INSERTAR = "INSERT INTO PRESTAMO VALUES (?,?,?,?)";
    private final String SQL_BORRAR = "DELETE FROM PRESTAMO WHERE ID_PRESTAMO=?";

    @Override
    public List<Prestamo> listarPrestamos() throws Exception {

        List<Prestamo> lista = new ArrayList<>();

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Prestamo p = new Prestamo(
                        rs.getInt("ID_PRESTAMO"),
                        rs.getInt("ID_USUARIO"),
                        rs.getDate("FECHA_PRESTAMO").toLocalDate(),
                        rs.getDate("FECHA_LIMITE").toLocalDate()
                );
                lista.add(p);
            }
        }

        return lista;
    }

    @Override
    public void insertarPrestamo(Prestamo p) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_INSERTAR)) {

            stmt.setInt(1, p.getIdPrestamo());
            stmt.setInt(2, p.getIdUsuario());
            stmt.setDate(3, Date.valueOf(p.getFechaPrestamo()));
            stmt.setDate(4, Date.valueOf(p.getFechaLimite()));

            stmt.executeUpdate();
        }
    }

    @Override
    public void borrarPrestamo(int id) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_BORRAR)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
