package interfaces;

public interface IPrestamoLibroDAO {

	void agregarLibroAPrestamo(int idPrestamo, int idLibro) throws Exception;

	void quitarLibroDePrestamo(int idPrestamo, int idLibro) throws Exception;
}
