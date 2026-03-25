package interfaces;

import modelo.Categoria;
import java.util.List;

public interface ICategoriaDAO {

    List<Categoria> listarCategorias() throws Exception;

    void insertarCategoria(Categoria c) throws Exception;

    void borrarCategoria(int id) throws Exception;
}
