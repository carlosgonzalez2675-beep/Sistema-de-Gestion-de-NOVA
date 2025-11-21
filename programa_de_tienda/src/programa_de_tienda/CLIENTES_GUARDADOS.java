package programa_de_tienda;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class CLIENTES_GUARDADOS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel model;

	// Conexión a la base de datos
	private Connection conectar() {
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/tarea", "root", "1258"); 
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
			return null;
		}
	}

	// Cargar datos en la tabla
	private void cargarDatos() {
		model.setRowCount(0);
		try (Connection conn = conectar();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery("SELECT * FROM clientes")) {
			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getInt("id_cliente"),
					rs.getString("nombre_apellido"),
					rs.getString("telefono"),
					rs.getString("direccion"),
					rs.getString("correo")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}
	}

	// Constructor
	public CLIENTES_GUARDADOS() {
		setBackground(new Color(192, 192, 192));
		setTitle("CLIENTES GUARDADOS");
		setIconImage(Toolkit.getDefaultToolkit().getImage(CLIENTES_GUARDADOS.class.getResource("/imagenes/pan.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 730, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());

		// Panel superior
		JPanel panelSuperior = new JPanel();
		panelSuperior.setBackground(new Color(240, 237, 229));
		panelSuperior.setLayout(new FlowLayout(FlowLayout.CENTER));
		JLabel lblTitulo = new JLabel("Clientes Guardados");
		lblTitulo.setBackground(new Color(255, 255, 255));
		lblTitulo.setForeground(new Color(38, 50, 56));
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		panelSuperior.add(lblTitulo);
		contentPane.add(panelSuperior, BorderLayout.NORTH);

		// Tabla
		model = new DefaultTableModel(new Object[] {
			"ID", "Nombre", "Teléfono", "Dirección", "Correo"
		}, 0);
		table = new JTable(model);
		table.setForeground(new Color(55, 71, 79));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		contentPane.add(scrollPane, BorderLayout.CENTER);

		// Panel de botones
		JPanel panelBotones = new JPanel();
		panelBotones.setBackground(new Color(240, 237, 229));
		panelBotones.setLayout(new FlowLayout());

		JButton btnInicio = new JButton("INICIO");
		btnInicio.setForeground(new Color(255, 255, 255));
		btnInicio.setBackground(new Color(55, 71, 79));
		btnInicio.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		panelBotones.add(btnInicio);
		Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);
		btnInicio.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnInicio.setBackground(colorBase);
		btnInicio.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnInicio.setBackground(colorHover);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnInicio.setBackground(colorBase);
		    }
		});
		btnInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Principal guardadosFrame=new Principal();
				guardadosFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnInicio)).dispose();
			}
		});

		JButton btnEditar = new JButton("EDITAR");
		btnEditar.setBackground(new Color(55, 71, 79));
		btnEditar.setForeground(new Color(255, 255, 255));
		btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnEditar.addActionListener(e -> editarCliente());
		panelBotones.add(btnEditar);
		Color colorBase1 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover1 = new Color(96, 125, 139);
		btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnEditar.setBackground(colorBase1);
		btnEditar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnEditar.setBackground(colorHover1);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnEditar.setBackground(colorBase1);
		    }
		});

		JButton btnBorrar = new JButton("BORRAR");
		btnBorrar.setBackground(new Color(55, 71, 79));
		btnBorrar.setForeground(new Color(255, 255, 255));
		btnBorrar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnBorrar.addActionListener(e -> borrarCliente());
		panelBotones.add(btnBorrar);
		Color colorBase11 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover11 = new Color(96, 125, 139);
		btnBorrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnBorrar.setBackground(colorBase11);
		btnBorrar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnBorrar.setBackground(colorHover11);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnBorrar.setBackground(colorBase11);
		    }
		});

		contentPane.add(panelBotones, BorderLayout.SOUTH);

		cargarDatos();
	}

	// Editar cliente
	private void editarCliente() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un cliente para editar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		String nombre = JOptionPane.showInputDialog(this, "Nuevo nombre:", model.getValueAt(fila, 1));
		String telefono = JOptionPane.showInputDialog(this, "Nuevo teléfono:", model.getValueAt(fila, 2));
		String direccion = JOptionPane.showInputDialog(this, "Nueva dirección:", model.getValueAt(fila, 3));
		String correo = JOptionPane.showInputDialog(this, "Nuevo correo:", model.getValueAt(fila, 4));

		if (nombre == null || telefono == null || direccion == null || correo == null) {
			JOptionPane.showMessageDialog(this, "Edición cancelada.");
			return;
		}

		try (Connection conn = conectar();
			 PreparedStatement ps = conn.prepareStatement(
				"UPDATE clientes SET nombre_apellido=?, telefono=?, direccion=?, correo=? WHERE id_cliente=?")) {
			ps.setString(1, nombre);
			ps.setString(2, telefono);
			ps.setString(3, direccion);
			ps.setString(4, correo);
			ps.setInt(5, id);
			ps.executeUpdate();
			cargarDatos();
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
		}
	}

	// Borrar cliente
	private void borrarCliente() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un cliente para borrar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres borrar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			try (Connection conn = conectar();
				 PreparedStatement ps = conn.prepareStatement("DELETE FROM clientes WHERE id_cliente=?")) {
				ps.setInt(1, id);
				ps.executeUpdate();
				cargarDatos();
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Error al borrar: " + e.getMessage());
			}
		}
	}

	// Main
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				CLIENTES_GUARDADOS frame = new CLIENTES_GUARDADOS();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}