package interfaces;

import modelo.Usuario;
import java.util.List;

public interface IUsuarioDAO {

	List<Usuario> listarUsuarios() throws Exception;

	void insertarUsuario(Usuario u) throws Exception;

	void borrarUsuario(int id) throws Exception;

	void actualizarUsuario(Usuario u) throws Exception;
}
