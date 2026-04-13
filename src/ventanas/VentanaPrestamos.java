package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import es.biblioteca.servicio.PrestamoServicio;
import modelo.Prestamo;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaPrestamos extends JFrame implements ActionListener {

    private JTextField txtIdPrestamo, txtIdUsuario, txtFecha, txtLimite, txtIdLibro;
    private JButton btnRegistrar, btnAgregarLibro, btnDevolverLibro, btnVolver;
    private JTable tablaPrestamos;
    private DefaultTableModel modeloPrestamos;
    private PrestamoServicio servicio = new PrestamoServicio();

    public VentanaPrestamos() {

        setTitle("Loan Management");
        setSize(800, 500);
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

        JLabel icono = new JLabel("📋  ");
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));

        JLabel titulo = new JLabel("Loan Management");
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

        // Row 1: Loan ID y User ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formulario.add(crearLabel("Loan ID", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtIdPrestamo = crearCampo(fieldFont);
        formulario.add(txtIdPrestamo, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("User ID", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.3;
        txtIdUsuario = crearCampo(fieldFont);
        formulario.add(txtIdUsuario, gbc);

        // Row 2: Dates
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formulario.add(crearLabel("Date (YYYY-MM-DD)", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtFecha = crearCampo(fieldFont);
        formulario.add(txtFecha, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Limit (YYYY-MM-DD)", labelFont), gbc);

        gbc.gridx = 3; gbc.weightx = 0.3;
        txtLimite = crearCampo(fieldFont);
        formulario.add(txtLimite, gbc);

        // Row 3: Book ID
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formulario.add(crearLabel("Book ID", labelFont), gbc);

        gbc.gridx = 1; gbc.weightx = 0.3;
        txtIdLibro = crearCampo(fieldFont);
        formulario.add(txtIdLibro, gbc);

        card.add(formulario, BorderLayout.NORTH);

        // ── Buttons ──
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 10, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(5, 80, 5, 80));

        btnRegistrar     = crearBoton("Register Loan");
        btnAgregarLibro  = crearBoton("Add Book");
        btnDevolverLibro = crearBoton("Return Book");
        btnVolver        = crearBoton("Back");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnAgregarLibro);
        panelBotones.add(btnDevolverLibro);
        panelBotones.add(btnVolver);

        JPanel contenedorBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
        contenedorBotones.setBackground(Color.WHITE);
        contenedorBotones.add(panelBotones);

        card.add(contenedorBotones, BorderLayout.CENTER);

        // ── Table ──
        modeloPrestamos = new DefaultTableModel(
                new String[]{"ID", "User ID", "Date", "Limit"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaPrestamos = new JTable(modeloPrestamos);
        tablaPrestamos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaPrestamos.setRowHeight(28);
        tablaPrestamos.setShowGrid(false);
        tablaPrestamos.setIntercellSpacing(new Dimension(0, 0));
        tablaPrestamos.setSelectionBackground(new Color(200, 183, 156));
        tablaPrestamos.setSelectionForeground(Color.BLACK);

        tablaPrestamos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 247, 242));
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        });

        JTableHeader header = tablaPrestamos.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(139, 111, 71));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 32));

        JScrollPane scroll = new JScrollPane(tablaPrestamos);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 183, 156)));
        scroll.setPreferredSize(new Dimension(0, 150));
        card.add(scroll, BorderLayout.SOUTH);

        cargarPrestamos();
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
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(this);
        return b;
    }

    private void cargarPrestamos() {
        try {
            modeloPrestamos.setRowCount(0);
            List<Prestamo> prestamos = servicio.obtenerPrestamos();
            for (Prestamo p : prestamos) {
                modeloPrestamos.addRow(new Object[]{
                        p.getIdPrestamo(),
                        p.getIdUsuario(),
                        p.getFechaPrestamo(),
                        p.getFechaLimite()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading loans");
        }
    }

    private void registrarPrestamo() {
        try {
            if (!servicio.validarPrestamo(txtIdPrestamo.getText(),
                    txtIdUsuario.getText(), txtFecha.getText(), txtLimite.getText())) return;

            servicio.registrarPrestamo(txtIdPrestamo.getText(),
                    txtIdUsuario.getText(), txtFecha.getText(), txtLimite.getText());
            cargarPrestamos();
            txtIdPrestamo.setText(""); txtIdUsuario.setText("");
            txtFecha.setText(""); txtLimite.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error registering loan: " + e.getMessage());
        }
    }

    private void agregarLibro() {
        try {
            int idPrestamo = Integer.parseInt(txtIdPrestamo.getText().trim());
            int idLibro    = Integer.parseInt(txtIdLibro.getText().trim());
            servicio.agregarLibro(idPrestamo, idLibro);
            JOptionPane.showMessageDialog(this, "Book added to loan successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding book: " + e.getMessage());
        }
    }

    private void devolverLibro() {
        try {
            int idPrestamo = Integer.parseInt(txtIdPrestamo.getText().trim());
            int idLibro    = Integer.parseInt(txtIdLibro.getText().trim());
            servicio.devolverLibro(idPrestamo, idLibro);
            JOptionPane.showMessageDialog(this, "Book returned successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error returning book: " + e.getMessage());
        }
    }

    /**
     * Handles button click events for the loan management window.
     * Delegates to registerLoan, addBook, returnBook or back depending on the button clicked.
     * @param e Action event generated by the user
     */
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar)     registrarPrestamo();
        if (e.getSource() == btnAgregarLibro)  agregarLibro();
        if (e.getSource() == btnDevolverLibro) devolverLibro();
        if (e.getSource() == btnVolver)        dispose();
    }
}