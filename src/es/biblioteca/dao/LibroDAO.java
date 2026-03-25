package es.biblioteca.dao;

import modelo.AccesoBD;
import modelo.Libro;

import java.sql.*;
import java.util.*;

import interfaces.ILibroDAO;

public class LibroDAO implements ILibroDAO {

    private final String SQL_LISTAR = "SELECT * FROM LIBRO";
    private final String SQL_INSERTAR = "INSERT INTO LIBRO VALUES (?,?,?,?,?)";
    private final String SQL_BORRAR = "DELETE FROM LIBRO WHERE ID_LIBRO=?";
    private final String SQL_ACTUALIZAR = "UPDATE LIBRO SET TITULO=?, AUTOR=?, ANIO=?, DISPONIBLE=? WHERE ID_LIBRO=?";
    private final String SQL_DISPONIBLE = "UPDATE LIBRO SET DISPONIBLE=? WHERE ID_LIBRO=?";

    @Override
    public List<Libro> listarLibros() throws Exception {

        List<Libro> lista = new ArrayList<>();

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Libro l = new Libro(
                        rs.getInt("ID_LIBRO"),
                        rs.getString("TITULO"),
                        rs.getString("AUTOR"),
                        rs.getInt("ANIO"),
                        rs.getBoolean("DISPONIBLE")
                );
                lista.add(l);
            }
        }

        return lista;
    }

    @Override
    public void insertarLibro(Libro l) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_INSERTAR)) {

            stmt.setInt(1, l.getIdLibro());
            stmt.setString(2, l.getTitulo());
            stmt.setString(3, l.getAutor());
            stmt.setInt(4, l.getAnio());
            stmt.setBoolean(5, l.isDisponible());

            stmt.executeUpdate();
        }
    }

    @Override
    public void borrarLibro(int id) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_BORRAR)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void actualizarLibro(Libro l) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_ACTUALIZAR)) {

            stmt.setString(1, l.getTitulo());
            stmt.setString(2, l.getAutor());
            stmt.setInt(3, l.getAnio());
            stmt.setBoolean(4, l.isDisponible());
            stmt.setInt(5, l.getIdLibro());

            stmt.executeUpdate();
        }
    }

    @Override
    public void actualizarDisponibilidad(int idLibro, boolean disponible) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_DISPONIBLE)) {

            stmt.setBoolean(1, disponible);
            stmt.setInt(2, idLibro);

            stmt.executeUpdate();
        }
    }
}
