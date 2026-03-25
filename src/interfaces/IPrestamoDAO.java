package interfaces;

import modelo.Prestamo;
import java.util.List;

public interface IPrestamoDAO {

	List<Prestamo> listarPrestamos() throws Exception;

	void insertarPrestamo(Prestamo p) throws Exception;

	void borrarPrestamo(int id) throws Exception;
}
