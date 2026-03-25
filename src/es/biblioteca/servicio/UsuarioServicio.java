package es.biblioteca.servicio;

import interfaces.IUsuarioDAO;
import es.biblioteca.dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import java.util.List;

public class UsuarioServicio {

    private IUsuarioDAO dao = new UsuarioDAO();

    public boolean validarUsuario(String id, String nombre, String telefono, String email) {

        if (id.isBlank() || nombre.isBlank() || telefono.isBlank() || email.isBlank()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            return false;
        }

        if (!id.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "El ID debe ser numérico");
            return false;
        }

        if (!telefono.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "El teléfono debe ser numérico");
            return false;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(null, "El email no es válido");
            return false;
        }

        return true;
    }

    public void agregarUsuario(String id, String nombre, String telefono, String email) throws Exception {

        Usuario u = new Usuario(
                Integer.parseInt(id),
                nombre,
                telefono,
                email
        );

        dao.insertarUsuario(u);
    }

    public void eliminarUsuario(int id) throws Exception {
        dao.borrarUsuario(id);
    }

    public void actualizarUsuario(String id, String nombre, String telefono, String email) throws Exception {

        Usuario u = new Usuario(
                Integer.parseInt(id),
                nombre,
                telefono,
                email
        );

        dao.actualizarUsuario(u);
    }

    public List<Usuario> obtenerUsuarios() throws Exception {
        return dao.listarUsuarios();
    }
}
