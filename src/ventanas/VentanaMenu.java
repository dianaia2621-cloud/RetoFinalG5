package ventanas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaMenu extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JButton btnLibros;
    private JButton btnPrestamos;
    private JButton btnUsuarios;
    private JButton btnCategorias;
    private JButton btnSalir;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    VentanaMenu frame = new VentanaMenu();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public VentanaMenu() {

        setTitle("Library");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel fondo = new JPanel();
        fondo.setBackground(new Color(244, 239, 230));
        fondo.setLayout(null);
        setContentPane(fondo);

        JPanel card = new JPanel();
        card.setBounds(50, 50, 400, 300);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 183, 156)));
        fondo.add(card);
        card.setLayout(null);

        JLabel icono = new JLabel("📚");
        icono.setBounds(169, 10, 50, 50);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        card.add(icono);

        JLabel titulo = new JLabel("Library");
        titulo.setBounds(148, 58, 150, 30);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        card.add(titulo);

        btnLibros = crearBoton("Books", 30, 110);
        btnPrestamos = crearBoton("Loans", 210, 110);
        btnUsuarios = crearBoton("Users", 30, 170);
        btnCategorias = crearBoton("Categories", 210, 170);
        btnSalir = crearBoton("Exit", 118, 240);

        card.add(btnLibros);
        card.add(btnPrestamos);
        card.add(btnUsuarios);
        card.add(btnCategorias);
        card.add(btnSalir);
    }

    private JButton crearBoton(String texto, int x, int y) {
        JButton b = new JButton(texto);
        b.setBounds(x, y, 160, 30);
        b.setBackground(new Color(139, 111, 71));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.addActionListener(this);
        return b;
    }

    private void abrirLibros() {
        VentanaLibros v = new VentanaLibros();
        v.setVisible(true);
    }

    private void abrirPrestamos() {
        VentanaPrestamos v = new VentanaPrestamos();
        v.setVisible(true);
    }

    private void abrirUsuarios() {
        VentanaUsuarios v = new VentanaUsuarios();
        v.setVisible(true);
    }

    private void abrirCategorias() {
        VentanaCategorias v = new VentanaCategorias();
        v.setVisible(true);
    }

    private void cerrar() {
        this.dispose();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLibros)     abrirLibros();
        if (e.getSource() == btnPrestamos)  abrirPrestamos();
        if (e.getSource() == btnUsuarios)   abrirUsuarios();
        if (e.getSource() == btnCategorias) abrirCategorias();
        if (e.getSource() == btnSalir)      cerrar();
    }
}