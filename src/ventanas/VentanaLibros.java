package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import es.biblioteca.servicio.LibroServicio;
import modelo.Libro;

import java.awt.*;
import java.awt.event.*;

public class VentanaLibros extends JFrame implements ActionListener {

    private LibroServicio servicio = new LibroServicio();
    private static final long serialVersionUID = 1L;

    private JTextField txtId, txtTitulo, txtAutor, txtAnio;
    private JButton btnAgregar, btnEliminar, btnVolver;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaLibros() {

        setTitle("Book Management");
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

        JLabel icono = new JLabel("📖  ");
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));

        JLabel titulo = new JLabel("Book Management");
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

        // Row 1: ID y Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formulario.add(crearLabel("ID", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtId = crearCampo(fieldFont);
        formulario.add(txtId, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Title", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.7;
        txtTitulo = crearCampo(fieldFont);
        formulario.add(txtTitulo, gbc);

        // Row 2: Author y Year
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formulario.add(crearLabel("Author", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.5;
        txtAutor = crearCampo(fieldFont);
        formulario.add(txtAutor, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Year (YYYY)", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.3;
        txtAnio = crearCampo(fieldFont);
        formulario.add(txtAnio, gbc);

        card.add(formulario, BorderLayout.NORTH);

        // ── Buttons ──
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setBackground(Color.WHITE);

        btnAgregar  = crearBoton("Add");
        btnEliminar = crearBoton("Delete");
        btnVolver   = crearBoton("Back");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        card.add(panelBotones, BorderLayout.CENTER);

        // ── Table ──
        modelo = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Year", "Available"}, 0) {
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

        cargarLibros();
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

    private void cargarLibros() {
        try {
            modelo.setRowCount(0);
            for (Libro l : servicio.obtenerLibros()) {
                modelo.addRow(new Object[]{
                        l.getIdLibro(),
                        l.getTitulo(),
                        l.getAutor(),
                        l.getAnio(),
                        l.isDisponible() ? "Yes" : "No"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading books");
        }
    }

    private void agregarLibro() {
        try {
            if (!servicio.validarLibro(txtId.getText(), txtTitulo.getText(),
                    txtAutor.getText(), txtAnio.getText())) return;

            servicio.agregarLibro(txtId.getText(), txtTitulo.getText(),
                    txtAutor.getText(), txtAnio.getText());
            cargarLibros();
            txtId.setText(""); txtTitulo.setText("");
            txtAutor.setText(""); txtAnio.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding book: " + e.getMessage());
        }
    }

    private void eliminarLibro() {
        try {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "You must select a book");
                return;
            }
            int id = (int) tabla.getValueAt(fila, 0);
            servicio.eliminarLibro(id);
            cargarLibros();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting book: " + e.getMessage());
        }
    }

    /**
     * Handles button click events for the book management window.
     * Delegates to addBook, deleteBook or back depending on the button clicked.
     * @param e Action event generated by the user
     */
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAgregar)  agregarLibro();
        if (e.getSource() == btnEliminar) eliminarLibro();
        if (e.getSource() == btnVolver)   dispose();
    }
}