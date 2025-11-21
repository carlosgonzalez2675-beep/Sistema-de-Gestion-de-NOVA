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
import javax.swing.SwingConstants;

public class EMPLEADOS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EMPLEADOS frame = new EMPLEADOS();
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
	public EMPLEADOS() {
		setTitle("EMPLEADOS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 237, 229));
		panel.setBounds(0, 0, 434, 401);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblEmpleados = new JLabel("EMPLEADOS");
		lblEmpleados.setForeground(new Color(38, 50, 56));
		lblEmpleados.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblEmpleados.setBounds(135, 11, 166, 49);
		panel.add(lblEmpleados);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre y Apellido:");
		lblNewLabel_1.setForeground(new Color(55, 71, 79));
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(10, 68, 130, 20);
		panel.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField.setColumns(10);
		textField.setBackground(new Color(220, 210, 195));
		textField.setBounds(10, 90, 183, 20);
		panel.add(textField);
		Color colorBase2 = new Color(220, 210, 195);     
		Color colorHover2 = new Color(240, 230, 213);
		textField.setBackground(colorBase2);
		textField.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField.setBackground(colorHover2);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField.setBackground(colorBase2);
		    }
		});
		
		JLabel lblNewLabel_2 = new JLabel("Usuario:");
		lblNewLabel_2.setForeground(new Color(55, 71, 79));
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(10, 121, 59, 14);
		panel.add(lblNewLabel_2);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_1.setColumns(10);
		textField_1.setBackground(new Color(220, 210, 195));
		textField_1.setBounds(10, 140, 183, 20);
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
		
		JLabel lblNewLabel_3 = new JLabel("Contraseña:");
		lblNewLabel_3.setForeground(new Color(55, 71, 79));
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(10, 171, 120, 14);
		panel.add(lblNewLabel_3);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_2.setColumns(10);
		textField_2.setBackground(new Color(220, 210, 195));
		textField_2.setBounds(10, 190, 183, 20);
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
		
		JLabel lblNewLabel_4 = new JLabel("Cargo:");
		lblNewLabel_4.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel_4.setForeground(new Color(55, 71, 79));
		lblNewLabel_4.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(10, 221, 66, 18);
		panel.add(lblNewLabel_4);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_3.setColumns(10);
		textField_3.setBackground(new Color(220, 210, 195));
		textField_3.setBounds(10, 243, 183, 20);
		panel.add(textField_3);
		Color colorBase5 = new Color(220, 210, 195);     
		Color colorHover5 = new Color(240, 230, 213);
		textField_3.setBackground(colorBase5);
		textField_3.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_3.setBackground(colorHover5);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_3.setBackground(colorBase5);
		    }
		});
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(EMPLEADOS.class.getResource("/imagenes/pan definitivo.png")));
		lblNewLabel_5.setBounds(261, 97, 144, 142);
		panel.add(lblNewLabel_5);
		
		JButton btnContinuar = new JButton("Guardar");
		btnContinuar.setForeground(new Color(255, 255, 255));
		btnContinuar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnContinuar.setBackground(new Color(55, 71, 79));
		btnContinuar.setBounds(245, 300, 160, 45);
		panel.add(btnContinuar);
		Color colorBase1 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover1 = new Color(96, 125, 139);
		btnContinuar.setBackground(colorBase1);
		btnContinuar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnContinuar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnContinuar.setBackground(colorHover1);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnContinuar.setBackground(colorBase1);
		    }
		});
		btnContinuar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = textField.getText();
				String usuarios = textField_1.getText();
				String contraseñas = textField_2.getText();
				String cargo = textField_3.getText();

				if (nombre.isEmpty() || usuarios.isEmpty() || contraseñas.isEmpty() || cargo.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
				} else {
					guardarEmpleadoEnBD(nombre, usuarios, contraseñas, cargo);
					CLIENTES_GUARDADOS siguiente = new CLIENTES_GUARDADOS();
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
		Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);
		btnGuardados.setBackground(colorBase);
		btnGuardados.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnGuardados.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnGuardados.setBackground(colorHover);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnGuardados.setBackground(colorBase);
		    }
		});
		btnGuardados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				EMPLEADOS_GUARDADOS guardadosFrame=new EMPLEADOS_GUARDADOS();
				guardadosFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnGuardados)).dispose();
			}
		});
	}
	private void guardarEmpleadoEnBD(String nombreApellido, String usuarios, String contraseñas, String cargo) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO empleados (nombre_apellido, usuarios, contraseñas, cargo) VALUES (?, ?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, nombreApellido);
			ps.setString(2, usuarios);
			ps.setString(3, contraseñas);
			ps.setString(4, cargo);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(this, "Empleado guardado correctamente");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
		}
	}
}
