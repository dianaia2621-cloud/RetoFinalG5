package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import es.biblioteca.servicio.UsuarioServicio;
import modelo.Usuario;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaUsuarios extends JFrame implements ActionListener {

    private JTextField txtId, txtNombre, txtTelefono, txtEmail;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnVolver;
    private JTable tabla;
    private DefaultTableModel modelo;
    private UsuarioServicio servicio = new UsuarioServicio();

    public VentanaUsuarios() {

        setTitle("User Management");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel fondo = new JPanel(new BorderLayout(0, 0));
        fondo.setBackground(new Color(244, 239, 230));
        setContentPane(fondo);

        JPanel centro = new JPanel(new BorderLayout(0, 20));
        centro.setBackground(new Color(244, 239, 230));
        centro.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        fondo.add(centro, BorderLayout.CENTER);

        // ── Header ──
        JPanel cabecera = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        cabecera.setBackground(new Color(244, 239, 230));

        JLabel icono = new JLabel("👤  ");
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));

        JLabel titulo = new JLabel("User Management");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(80, 60, 40));

        cabecera.add(icono);
        cabecera.add(titulo);
        centro.add(cabecera, BorderLayout.NORTH);

        // ── Card ──
        JPanel card = new JPanel(new BorderLayout(0, 20));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 183, 156), 1),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));
        centro.add(card, BorderLayout.CENTER);

        // ── Form ──
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 13);

        // Row 1: ID y Name
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formulario.add(crearLabel("ID", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtId = crearCampo(fieldFont);
        formulario.add(txtId, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Name", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.7;
        txtNombre = crearCampo(fieldFont);
        formulario.add(txtNombre, gbc);

        // Row 2: Phone y Email
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formulario.add(crearLabel("Phone", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtTelefono = crearCampo(fieldFont);
        formulario.add(txtTelefono, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Email", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.7;
        txtEmail = crearCampo(fieldFont);
        formulario.add(txtEmail, gbc);

        card.add(formulario, BorderLayout.NORTH);

        // ── Buttons ──
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setBackground(Color.WHITE);

        btnAgregar    = crearBoton("Add");
        btnActualizar = crearBoton("Update");
        btnEliminar   = crearBoton("Delete");
        btnVolver     = crearBoton("Back");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        card.add(panelBotones, BorderLayout.CENTER);

        // ── Table ──
        modelo = new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Email"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.setShowGrid(false);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setSelectionBackground(new Color(200, 183, 156));
        tabla.setSelectionForeground(Color.BLACK);

        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 247, 242));
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        });

        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(139, 111, 71));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 32));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 183, 156)));
        card.add(scroll, BorderLayout.SOUTH);

        cargarUsuarios();
    }

    private JLabel crearLabel(String texto, Font f) {
        JLabel l = new JLabel(texto);
        l.setFont(f);
        l.setForeground(new Color(80, 60, 40));
        return l;
    }

    private JTextField crearCampo(Font f) {
        JTextField tf = new JTextField();
        tf.setFont(f);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 183, 156)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        tf.setPreferredSize(new Dimension(0, 32));
        return tf;
    }

    private JButton crearBoton(String texto) {
        JButton b = new JButton(texto);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBackground(new Color(139, 111, 71));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(130, 36));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(this);
        return b;
    }

    private void cargarUsuarios() {
        try {
            modelo.setRowCount(0);
            List<Usuario> usuarios = servicio.obtenerUsuarios();
            for (Usuario u : usuarios) {
                modelo.addRow(new Object[]{
                        u.getIdUsuario(),
                        u.getNombre(),
                        u.getTelefono(),
                        u.getEmail()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading users");
        }
    }

    private void agregarUsuario() {
        try {
            if (!servicio.validarUsuario(txtId.getText(), txtNombre.getText(),
                    txtTelefono.getText(), txtEmail.getText())) return;

            servicio.agregarUsuario(txtId.getText(), txtNombre.getText(),
                    txtTelefono.getText(), txtEmail.getText());
            cargarUsuarios();
            txtId.setText(""); txtNombre.setText("");
            txtTelefono.setText(""); txtEmail.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding user: " + e.getMessage());
        }
    }

    private void actualizarUsuario() {
        try {
            if (!servicio.validarUsuario(txtId.getText(), txtNombre.getText(),
                    txtTelefono.getText(), txtEmail.getText())) return;

            servicio.actualizarUsuario(txtId.getText(), txtNombre.getText(),
                    txtTelefono.getText(), txtEmail.getText());
            cargarUsuarios();
            txtId.setText(""); txtNombre.setText("");
            txtTelefono.setText(""); txtEmail.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + e.getMessage());
        }
    }

    private void eliminarUsuario() {
        try {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "You must select a user");
                return;
            }
            int id = (int) tabla.getValueAt(fila, 0);
            servicio.eliminarUsuario(id);
            cargarUsuarios();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting user: " + e.getMessage());
        }
    }

    /**
     * Handles button click events for the user management window.
     * Delegates to addUser, updateUser, deleteUser or back depending on the button clicked.
     * @param e Action event generated by the user
     */
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAgregar)    agregarUsuario();
        if (e.getSource() == btnActualizar) actualizarUsuario();
        if (e.getSource() == btnEliminar)   eliminarUsuario();
        if (e.getSource() == btnVolver)     dispose();
    }
}