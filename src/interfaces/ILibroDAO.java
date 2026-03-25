package interfaces;

import modelo.Libro;
import java.util.List;

public interface ILibroDAO {

	List<Libro> listarLibros() throws Exception;

	void insertarLibro(Libro l) throws Exception;

	void borrarLibro(int id) throws Exception;

	void actualizarLibro(Libro l) throws Exception;

	void actualizarDisponibilidad(int idLibro, boolean disponible) throws Exception;
}
