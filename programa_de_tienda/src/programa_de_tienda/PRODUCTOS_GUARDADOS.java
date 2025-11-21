package programa_de_tienda;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PRODUCTOS_GUARDADOS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel model;
	
	private Connection conectar() {
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/tarea", "root", "1258");
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
			return null;
		}
	}
	private void cargarDatos() {
		model.setRowCount(0);
		try (Connection conn = conectar();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery("SELECT * FROM producto")) {
			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getInt("id_producto"),
					rs.getString("nombre"),
					rs.getString("precio"),
					rs.getString("categoria"),
					rs.getString("stock")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PRODUCTOS_GUARDADOS frame = new PRODUCTOS_GUARDADOS();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public PRODUCTOS_GUARDADOS() {
		setBackground(new Color(192, 192, 192));
		setIconImage(Toolkit.getDefaultToolkit().getImage(PRODUCTOS_GUARDADOS.class.getResource("/imagenes/pan.png")));
		setTitle("PRODUCTOS GUARDADOS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 730, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JPanel panelSuperior = new JPanel();
		panelSuperior.setBounds(0, 0, 714, 33);
		panelSuperior.setBackground(new Color(240, 237, 229));
		panelSuperior.setLayout(new FlowLayout(FlowLayout.CENTER));
		JLabel lblTitulo = new JLabel("Productos Guardados");
		lblTitulo.setForeground(new Color(38, 50, 56));
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		panelSuperior.add(lblTitulo);
		contentPane.add(panelSuperior, BorderLayout.NORTH);

		model = new DefaultTableModel(new Object[] {
			"ID", "Nombre", "Precio", "Categoria", "Stock"
		}, 0);
		table = new JTable(model);
		table.setForeground(new Color(55, 71, 79));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(0, 33, 714, 436);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		contentPane.add(scrollPane, BorderLayout.CENTER);
		JPanel panelBotones = new JPanel();
		panelBotones.setBounds(0, 469, 714, 33);
		panelBotones.setBackground(new Color(240, 237, 229));
		panelBotones.setLayout(new FlowLayout());

		Color colorBase = new Color(55, 71, 79);
		Color colorHover = new Color(96, 125, 139);

		JButton btnInicio = new JButton("INICIO");
		btnInicio.setForeground(Color.WHITE);
		btnInicio.setBackground(colorBase);
		btnInicio.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnInicio.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnInicio.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnInicio.setBackground(colorHover);
			}
			public void mouseExited(MouseEvent e) {
				btnInicio.setBackground(colorBase);
			}
		});
		btnInicio.addActionListener(e -> {
			Principal guardadosFrame = new Principal();
			guardadosFrame.setVisible(true);
			((JFrame) SwingUtilities.getWindowAncestor(btnInicio)).dispose();
		});
		panelBotones.add(btnInicio);
		
		JButton btnEditar = new JButton("EDITAR");
		btnEditar.setForeground(Color.WHITE);
		btnEditar.setBackground(colorBase);
		btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnEditar.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnEditar.setBackground(colorHover);
			}
			public void mouseExited(MouseEvent e) {
				btnEditar.setBackground(colorBase);
			}
		});
		btnEditar.addActionListener(e -> editarProducto());
		panelBotones.add(btnEditar);
		JButton btnBorrar = new JButton("BORRAR");
		btnBorrar.setForeground(Color.WHITE);
		btnBorrar.setBackground(colorBase);
		btnBorrar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnBorrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnBorrar.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnBorrar.setBackground(colorHover);
			}
			public void mouseExited(MouseEvent e) {
				btnBorrar.setBackground(colorBase);
			}
		});
		btnBorrar.addActionListener(e -> borrarProducto());
		panelBotones.add(btnBorrar);

		contentPane.add(panelBotones, BorderLayout.SOUTH);
		cargarDatos();
	}
	
	private void editarProducto() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un producto para editar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		String nombre = JOptionPane.showInputDialog(this, "Nuevo nombre:", model.getValueAt(fila, 1));
		String precio = JOptionPane.showInputDialog(this, "Nuevo precio:", model.getValueAt(fila, 2));
		String categoria = JOptionPane.showInputDialog(this, "Nueva categoria:", model.getValueAt(fila, 3));
		String stock = JOptionPane.showInputDialog(this, "Nuevo stock:", model.getValueAt(fila, 4));

		if (nombre == null || precio == null || categoria == null || stock == null) {
			JOptionPane.showMessageDialog(this, "Edición cancelada.");
			return;
		}
		try (Connection conn = conectar();
				 PreparedStatement ps = conn.prepareStatement(
					"UPDATE producto SET nombre=?, precio=?, categoria=?, stock=? WHERE id_producto=?")) {
				ps.setString(1, nombre);
				ps.setString(2, precio);
				ps.setString(3, categoria);
				ps.setString(4, stock);
				ps.setInt(5, id);
				ps.executeUpdate();
				cargarDatos();
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
			}
		}
	
	private void borrarProducto() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un producto para borrar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres borrar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			try (Connection conn = conectar();
				 PreparedStatement ps = conn.prepareStatement("DELETE FROM producto WHERE id_producto=?")) {
				ps.setInt(1, id);
				ps.executeUpdate();
				cargarDatos();
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Error al borrar: " + e.getMessage());
			}
		}
	}

}
