package es.biblioteca.dao;

import modelo.AccesoBD;
import modelo.Categoria;
import interfaces.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la gestión de categorías en la base de datos. Implementa las
 * operaciones sobre la tabla CATEGORIA.
 */
public class CategoriaDAO implements ICategoriaDAO {

	/**
	 * Obtiene todas las categorías almacenadas en la base de datos.
	 * 
	 * @return Lista de objetos Categoria
	 * @throws Exception si ocurre un error de conexión o consulta
	 */
	@Override
	public List<Categoria> listarCategorias() throws Exception {
		List<Categoria> lista = new ArrayList<>();
		String sql = "SELECT ID_CATEGORIA, TIPO_CATEGORIA, DESCRIPCION FROM CATEGORIA";
		try (Connection con = AccesoBD.getConnection();
				PreparedStatement stmt = con.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				Categoria c = new Categoria(rs.getInt("ID_CATEGORIA"), rs.getString("TIPO_CATEGORIA"),
						rs.getString("DESCRIPCION"));
				lista.add(c);
			}
		}
		return lista;
	}

	/**
	 * Inserta una nueva categoría en la base de datos.
	 * 
	 * @param c Objeto Categoria con los datos a insertar
	 * @throws Exception si ocurre un error de conexión o consulta
	 */
	@Override
	public void insertarCategoria(Categoria c) throws Exception {
		String sql = "INSERT INTO CATEGORIA (ID_CATEGORIA, TIPO_CATEGORIA, DESCRIPCION) VALUES (?, ?, ?)";
		try (Connection con = AccesoBD.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setInt(1, c.getIdCategoria());
			stmt.setString(2, c.getTipoCategoria().name());
			stmt.setString(3, c.getDescripcion());
			stmt.executeUpdate();
		}
	}

	/**
	 * Elimina una categoría de la base de datos por su ID.
	 * 
	 * @param id Identificador de la categoría a eliminar
	 * @throws Exception si ocurre un error de conexión o consulta
	 */
	@Override
	public void borrarCategoria(int id) throws Exception {
		String sql = "DELETE FROM CATEGORIA WHERE ID_CATEGORIA = ?";
		try (Connection con = AccesoBD.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();
		}
	}
}

