package programa_de_tienda;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Toolkit;

public class PROVEEDORES extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PROVEEDORES frame = new PROVEEDORES();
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
	public PROVEEDORES() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(PROVEEDORES.class.getResource("/imagenes/pan definitivo.png")));
		setTitle("PROVEEDORES");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 237, 226));
		panel.setBounds(0, 0, 434, 401);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblProveedores = new JLabel("PROVEEDORES");
		lblProveedores.setForeground(new Color(38, 50, 56));
		lblProveedores.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblProveedores.setBounds(118, 11, 196, 49);
		panel.add(lblProveedores);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setForeground(new Color(55, 71, 79));
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(10, 84, 118, 14);
		panel.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField.setColumns(10);
		textField.setBackground(new Color(220, 210, 195));
		textField.setBounds(10, 103, 183, 20);
		panel.add(textField);
		Color colorBase2 = new Color(220, 210, 195);     
		Color colorHover2 = new Color(240, 230, 213);
		textField.setBackground(colorBase2);
		panel.add(textField);
		textField.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField.setBackground(colorHover2);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField.setBackground(colorBase2);
		    }
		});
		
		JLabel lblNewLabel_2 = new JLabel("Telefono:");
		lblNewLabel_2.setForeground(new Color(55, 71, 79));
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(10, 134, 67, 14);
		panel.add(lblNewLabel_2);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_1.setColumns(10);
		textField_1.setBackground(new Color(220, 210, 195));
		textField_1.setBounds(10, 153, 183, 20);
		panel.add(textField_1);
		Color colorBase3 = new Color(220, 210, 195);     
		Color colorHover3 = new Color(240, 230, 213);
		textField_1.setBackground(colorBase3);
		textField_1.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_1.setBackground(colorHover3);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_1.setBackground(colorBase3);
		    }
		});
		
		JLabel lblNewLabel_3 = new JLabel("Dirreccion:");
		lblNewLabel_3.setForeground(new Color(55, 71, 79));
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(10, 184, 120, 14);
		panel.add(lblNewLabel_3);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_2.setColumns(10);
		textField_2.setBackground(new Color(220, 210, 195));
		textField_2.setBounds(10, 203, 183, 20);
		panel.add(textField_2);
		Color colorBase4 = new Color(220, 210, 195);     
		Color colorHover4 = new Color(240, 230, 213);
		textField_2.setBackground(colorBase4);
		textField_2.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_2.setBackground(colorHover4);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_2.setBackground(colorBase4);
		    }
		});
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(PROVEEDORES.class.getResource("/imagenes/pan definitivo.png")));
		lblNewLabel_5.setBounds(261, 97, 144, 142);
		panel.add(lblNewLabel_5);
		
		JButton btnContinuar = new JButton("Guardar");
		btnContinuar.setForeground(new Color(255, 255, 255));
		btnContinuar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnContinuar.setBackground(new Color(55, 71, 79));
		btnContinuar.setBounds(245, 300, 160, 45);
		panel.add(btnContinuar);
		Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);
		btnContinuar.setBackground(colorBase);
		btnContinuar.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnContinuar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnContinuar.setBackground(colorHover);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnContinuar.setBackground(colorBase);
		    }
		});
		btnContinuar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = textField.getText();
				String telefono = textField_1.getText();
				String direccion = textField_2.getText();

				if (nombre.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
				} else {
					guardarProveedorEnBD(nombre, telefono, direccion);
					PROVEEDORES_GUARDADOS siguiente = new PROVEEDORES_GUARDADOS();
					siguiente.setVisible(true);
					((JFrame) SwingUtilities.getWindowAncestor(btnContinuar)).dispose();
				}
			}
		});
		
		
		JButton btnGuardados = new JButton("Ver Guardados");
		btnGuardados.setForeground(new Color(255, 255, 255));
		btnGuardados.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnGuardados.setBackground(new Color(55, 71, 79));
		btnGuardados.setBounds(30, 300, 160, 45);
		panel.add(btnGuardados);
		Color colorBase1 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover1 = new Color(96, 125, 139);
		btnGuardados.setBackground(colorBase1);
		btnGuardados.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnGuardados.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnGuardados.setBackground(colorHover1);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnGuardados.setBackground(colorBase1);
		    }
		});
		btnGuardados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				PROVEEDORES_GUARDADOS guardadosFrame=new PROVEEDORES_GUARDADOS();
				guardadosFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnGuardados)).dispose();
			}
		});
		
	}
	private void guardarProveedorEnBD(String nombre, String telefono, String direccion) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO proveedores (nombre, telefono, direccion) VALUES (?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, nombre);
			ps.setString(2, telefono);
			ps.setString(3, direccion);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(this, "Proveedor guardado correctamente");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
		}
	}

}
