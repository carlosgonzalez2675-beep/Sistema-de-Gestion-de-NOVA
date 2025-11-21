package programa_de_tienda;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

public class PROVEEDORES_GUARDADOS extends JFrame {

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
			 ResultSet rs = stmt.executeQuery("SELECT * FROM proveedores")) {
			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getInt("idproveedores"),
					rs.getString("nombre"),
					rs.getString("telefono"),
					rs.getString("direccion"),
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}
	}
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PROVEEDORES_GUARDADOS frame = new PROVEEDORES_GUARDADOS();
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
	public PROVEEDORES_GUARDADOS() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 730, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());
		
		JPanel panelSuperior = new JPanel();
		panelSuperior.setBackground(new Color(240, 237, 229));
		panelSuperior.setLayout(new FlowLayout(FlowLayout.CENTER));
		JLabel lblTitulo = new JLabel("Proveedores Guardados");
		lblTitulo.setBackground(new Color(255, 255, 255));
		lblTitulo.setForeground(new Color(38, 50, 56));
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		panelSuperior.add(lblTitulo);
		contentPane.add(panelSuperior, BorderLayout.NORTH);

		model = new DefaultTableModel(new Object[] {
				"ID", "Nombre", "Teléfono", "Dirección"
		}, 0);
		table = new JTable(model);
		table.setForeground(new Color(55, 71, 79));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);			
		contentPane.add(scrollPane, BorderLayout.CENTER);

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
			btnEditar.addActionListener(e -> editarProveedor());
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
			btnBorrar.addActionListener(e -> borrarProveedor());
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
	private void editarProveedor() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un proveedor para editar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		String nombre = JOptionPane.showInputDialog(this, "Nuevo nombre:", model.getValueAt(fila, 1));
		String telefono = JOptionPane.showInputDialog(this, "Nuevo teléfono:", model.getValueAt(fila, 2));
		String direccion = JOptionPane.showInputDialog(this, "Nueva dirección:", model.getValueAt(fila, 3));
		
		if (nombre == null || telefono == null || direccion == null) {
			JOptionPane.showMessageDialog(this, "Edición cancelada.");
			return;
		}

		try (Connection conn = conectar();
			 PreparedStatement ps = conn.prepareStatement(
				"UPDATE proveedores SET nombre=?, telefono=?, direccion=? WHERE idproveedores=?")) {
			ps.setString(1, nombre);
			ps.setString(2, telefono);
			ps.setString(3, direccion);
			ps.setInt(4, id);
			ps.executeUpdate();
			cargarDatos();
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
		}
	}
	private void borrarProveedor() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona un proveedor para borrar.");
			return;
		}
		int id = (int) model.getValueAt(fila, 0);
		int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres borrar este proveedor?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			try (Connection conn = conectar();
				 PreparedStatement ps = conn.prepareStatement("DELETE FROM proveedores WHERE idproveedores=?")) {
				ps.setInt(1, id);
				ps.executeUpdate();
				cargarDatos();
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(this, "Error al borrar: " + e.getMessage());
			}
		}
	}

}


