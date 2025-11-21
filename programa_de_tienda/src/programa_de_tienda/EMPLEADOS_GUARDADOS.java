package programa_de_tienda;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class EMPLEADOS_GUARDADOS extends JFrame {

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
			 ResultSet rs = stmt.executeQuery("SELECT * FROM empleados")) {
			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getInt("id_empleado"),
					rs.getString("nombre_apellido"),
					rs.getString("cargo"),
					rs.getString("usuarios"),
					rs.getString("contraseñas")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}
	}

	public EMPLEADOS_GUARDADOS() {
		setBackground(new Color(192, 192, 192));
		setTitle("EMPLEADOS GUARDADOS");
		setIconImage(Toolkit.getDefaultToolkit().getImage(EMPLEADOS_GUARDADOS.class.getResource("/imagenes/pan.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 730, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelSuperior = new JPanel();
		panelSuperior.setBounds(0, 0, 714, 33);
		panelSuperior.setBackground(new Color(240, 237, 229));
		panelSuperior.setLayout(new FlowLayout(FlowLayout.CENTER));
		JLabel lblTitulo = new JLabel("Clientes Guardados");
		lblTitulo.setForeground(new Color(38, 50, 56));
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		panelSuperior.add(lblTitulo);
		contentPane.add(panelSuperior, BorderLayout.NORTH);

		model = new DefaultTableModel(new Object[] {
			"ID", "Nombre", "Cargo", "Usuario", "Contraseña"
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
		btnEditar.addActionListener(e -> editarEmpleado());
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
		btnBorrar.addActionListener(e -> borrarEmpleado());
		panelBotones.add(btnBorrar);

		contentPane.add(panelBotones, BorderLayout.SOUTH);
		cargarDatos();
	}

	private void editarEmpleado() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un empleado para editar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		String nombre = JOptionPane.showInputDialog(this, "Nuevo nombre:", model.getValueAt(fila, 1));
		String cargo = JOptionPane.showInputDialog(this, "Nuevo cargo:", model.getValueAt(fila, 2));
		String usuarios = JOptionPane.showInputDialog(this, "Nuevo usuario:", model.getValueAt(fila, 3));
		String contraseñas = JOptionPane.showInputDialog(this, "Nueva contraseña:", model.getValueAt(fila, 4));

		if (nombre == null || cargo == null || usuarios == null || contraseñas == null) {
			JOptionPane.showMessageDialog(this, "Edición cancelada.");
			return;
		}

		try (Connection conn = conectar();
			 PreparedStatement ps = conn.prepareStatement(
				"UPDATE empleados SET nombre_apellido=?, cargo=?, usuarios=?, contraseñas=? WHERE id_empleado=?")) {
			ps.setString(1, nombre);
			ps.setString(2, cargo);
			ps.setString(3, usuarios);
			ps.setString(4, contraseñas);
			ps.setInt(5, id);
			ps.executeUpdate();
			cargarDatos();
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
		}
	}

	private void borrarEmpleado() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un empleado para borrar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres borrar este empleado?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			try (Connection conn = conectar();
				 PreparedStatement ps = conn.prepareStatement("DELETE FROM empleados WHERE id_empleado=?")) {
				ps.setInt(1, id);
				ps.executeUpdate();
				cargarDatos();
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Error al borrar: " + e.getMessage());
			}
		}
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				EMPLEADOS_GUARDADOS frame = new EMPLEADOS_GUARDADOS();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}