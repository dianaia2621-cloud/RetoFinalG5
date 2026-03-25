package ventanas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import es.biblioteca.servicio.CategoriaServicio;
import modelo.Categoria;

import java.awt.*;
import java.awt.event.*;

public class VentanaCategorias extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JTextField txtId, txtTipo, txtDescripcion;
	private JButton btnAgregar, btnEliminar, btnExportarXML, btnVolver;
	private JTable tabla;
	private DefaultTableModel modelo;
	private CategoriaServicio servicio = new CategoriaServicio();

	public VentanaCategorias() {

		setTitle("Gestión de Categorías");
		setSize(800, 600);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		// Fondo principal
		JPanel fondo = new JPanel(new BorderLayout(0, 0));
		fondo.setBackground(new Color(244, 239, 230));
		setContentPane(fondo);

		// Panel central con margen
		JPanel centro = new JPanel(new BorderLayout(0, 20));
		centro.setBackground(new Color(244, 239, 230));
		centro.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
		fondo.add(centro, BorderLayout.CENTER);

		// ── Cabecera ──
		JPanel cabecera = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		cabecera.setBackground(new Color(244, 239, 230));

		JLabel icono = new JLabel("🏷️  ");
		icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));

		JLabel titulo = new JLabel("Gestión de Categorías");
		titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
		titulo.setForeground(new Color(80, 60, 40));

		cabecera.add(icono);
		cabecera.add(titulo);
		centro.add(cabecera, BorderLayout.NORTH);

		// ── Card principal ──
		JPanel card = new JPanel(new BorderLayout(0, 20));
		card.setBackground(Color.WHITE);
		card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(200, 183, 156), 1),
				BorderFactory.createEmptyBorder(25, 30, 25, 30)));
		centro.add(card, BorderLayout.CENTER);

		// ── Panel de formulario ──
		JPanel formulario = new JPanel(new GridBagLayout());
		formulario.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
		Font fieldFont = new Font("Segoe UI", Font.PLAIN, 13);

		// Fila 1: ID y Tipo
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0;
		formulario.add(crearLabel("ID", labelFont), gbc);

		gbc.gridx = 1;
		gbc.weightx = 0.3;
		txtId = crearCampo(fieldFont);
		formulario.add(txtId, gbc);

		gbc.gridx = 2;
		gbc.weightx = 0;
		formulario.add(crearLabel("Tipo", labelFont), gbc);

		gbc.gridx = 3;
		gbc.weightx = 0.7;
		txtTipo = crearCampo(fieldFont);
		formulario.add(txtTipo, gbc);

		// Fila 2: Descripción
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0;
		formulario.add(crearLabel("Descripción", labelFont), gbc);

		gbc.gridx = 1;
		gbc.gridwidth = 3;
		gbc.weightx = 1.0;
		txtDescripcion = crearCampo(fieldFont);
		formulario.add(txtDescripcion, gbc);
		gbc.gridwidth = 1;

		card.add(formulario, BorderLayout.NORTH);

		// ── Panel de botones ──
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
		panelBotones.setBackground(Color.WHITE);

		btnAgregar = crearBoton("Agregar");
		btnEliminar = crearBoton("Eliminar");
		btnExportarXML = crearBoton("Exportar XML");
		btnVolver = crearBoton("Volver");

		panelBotones.add(btnAgregar);
		panelBotones.add(btnEliminar);
		panelBotones.add(btnExportarXML);
		panelBotones.add(btnVolver);

		card.add(panelBotones, BorderLayout.CENTER);

		// ── Tabla ──
		modelo = new DefaultTableModel(new String[] { "ID", "Tipo", "Descripción" }, 0) {
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		tabla = new JTable(modelo);
		tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		tabla.setRowHeight(28);
		tabla.setShowGrid(false);
		tabla.setIntercellSpacing(new Dimension(0, 0));
		tabla.setSelectionBackground(new Color(200, 183, 156));
		tabla.setSelectionForeground(Color.BLACK);

		// Alternar colores de fila
		tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int row,
					int col) {
				super.getTableCellRendererComponent(t, v, sel, foc, row, col);
				if (!sel)
					setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 247, 242));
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

		cargarCategorias();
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
		tf.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(200, 183, 156)),
				BorderFactory.createEmptyBorder(4, 8, 4, 8)));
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

	private void cargarCategorias() {
		try {
			modelo.setRowCount(0);
			for (Categoria c : servicio.obtenerCategorias()) {
				modelo.addRow(new Object[] { c.getIdCategoria(), c.getTipoCategoria(), c.getDescripcion() });
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error cargando categorías");
		}
	}

	private void agregarCategoria() {
		try {
			int id = Integer.parseInt(txtId.getText().trim());
			String tipo = txtTipo.getText().toUpperCase().replace(" ", "_").trim();
			String descripcion = txtDescripcion.getText().trim();

			servicio.agregarCategoria(id, tipo, descripcion);
			cargarCategorias();
			txtId.setText("");
			txtTipo.setText("");
			txtDescripcion.setText("");
			JOptionPane.showMessageDialog(this, "Categoría agregada correctamente");

		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(this, "El tipo no coincide con ninguna categoría del Enum");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
		}
	}

	private void eliminarCategoria() {
		try {
			int fila = tabla.getSelectedRow();
			if (fila == -1) {
				JOptionPane.showMessageDialog(this, "Debes seleccionar una categoría");
				return;
			}
			int id = (int) tabla.getValueAt(fila, 0);
			servicio.eliminarCategoria(id);
			cargarCategorias();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error eliminando categoría");
		}
	}

	private void exportarXML() {
		try {
			servicio.generarXML();
			JOptionPane.showMessageDialog(this, "XML generado correctamente como 'categorias.xml'");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al generar XML: " + e.getMessage());
		}
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAgregar)
			agregarCategoria();
		if (e.getSource() == btnEliminar)
			eliminarCategoria();
		if (e.getSource() == btnExportarXML)
			exportarXML();
		if (e.getSource() == btnVolver)
			dispose();
	}
}