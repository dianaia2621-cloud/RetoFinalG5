package es.biblioteca.dao;

import modelo.AccesoBD;
import modelo.Usuario;

import java.sql.*;
import java.util.*;

import interfaces.IUsuarioDAO;

public class UsuarioDAO implements IUsuarioDAO {

    private final String SQL_LISTAR = "SELECT * FROM USUARIO";
    private final String SQL_INSERTAR = "INSERT INTO USUARIO VALUES (?,?,?,?)";
    private final String SQL_BORRAR = "DELETE FROM USUARIO WHERE ID_USUARIO=?";
    private final String SQL_ACTUALIZAR = "UPDATE USUARIO SET NOMBRE=?, TELEFONO=?, EMAIL=? WHERE ID_USUARIO=?";

    @Override
    public List<Usuario> listarUsuarios() throws Exception {

        List<Usuario> lista = new ArrayList<>();

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("ID_USUARIO"),
                        rs.getString("NOMBRE"),
                        rs.getString("TELEFONO"),
                        rs.getString("EMAIL")
                );
                lista.add(u);
            }
        }

        return lista;
    }

    @Override
    public void insertarUsuario(Usuario u) throws Exception {

        String sql = "{CALL AnadirUsuario(?, ?, ?, ?)}";

        try (Connection con = AccesoBD.getConnection();
             CallableStatement stmt = con.prepareCall(sql)) {

            stmt.setInt(1, u.getIdUsuario());
            stmt.setString(2, u.getNombre());
            stmt.setString(3, u.getTelefono());
            stmt.setString(4, u.getEmail());

            stmt.execute();
        }
    }

    @Override
    public void borrarUsuario(int id) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_BORRAR)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void actualizarUsuario(Usuario u) throws Exception {

        try (Connection con = AccesoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQL_ACTUALIZAR)) {

            stmt.setString(1, u.getNombre());
            stmt.setString(2, u.getTelefono());
            stmt.setString(3, u.getEmail());
            stmt.setInt(4, u.getIdUsuario());

            stmt.executeUpdate();
        }
    }
}
