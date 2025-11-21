package programa_de_tienda;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CLIENTES extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CLIENTES frame = new CLIENTES();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public CLIENTES() {
		setResizable(false);
		setIconImage(Toolkit.getDefaultToolkit().getImage(CLIENTES.class.getResource("/imagenes/pan.png")));
		setTitle("CLIENTES");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setForeground(new Color(72, 183, 183));
		panel.setBackground(new Color(240, 237, 229));
		panel.setBounds(0, 0, 434, 401);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblNewLabel = new JLabel("CLIENTES");
		lblNewLabel.setForeground(new Color(38, 50, 56));
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblNewLabel.setBounds(155, 11, 124, 49);
		panel.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Nombre y Apellido:");
		lblNewLabel_1.setBackground(new Color(55, 71, 79));
		lblNewLabel_1.setForeground(new Color(55, 71, 79));
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(10, 58, 140, 20);
		panel.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Telefono:");
		lblNewLabel_2.setForeground(new Color(55, 71, 79));
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(10, 110, 80, 14);
		panel.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Correo Electronico:");
		lblNewLabel_3.setForeground(new Color(55, 71, 79));
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(10, 160, 140, 14);
		panel.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Direccion:");
		lblNewLabel_4.setForeground(new Color(55, 71, 79));
		lblNewLabel_4.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(10, 210, 80, 14);
		panel.add(lblNewLabel_4);

		textField = new JTextField();
		textField.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField.setBackground(new Color(220, 210, 195));
		textField.setBounds(10, 79, 183, 20);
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
		textField.setColumns(10);

		textField_1 = new JTextField();
		textField_1.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_1.setColumns(10);
		textField_1.setBackground(new Color(220, 210, 195));
		textField_1.setBounds(10, 129, 183, 20);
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
		

		textField_2 = new JTextField();
		textField_2.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_2.setColumns(10);
		textField_2.setBackground(new Color(220, 210, 195));
		textField_2.setBounds(10, 179, 183, 20);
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

		textField_3 = new JTextField();
		textField_3.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_3.setColumns(10);
		textField_3.setBackground(new Color(220, 210, 195));
		textField_3.setBounds(10, 232, 183, 20);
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

		JButton btnGuardar = new JButton("Ver Guardados");
		btnGuardar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnGuardar.setBackground(new Color(55, 71, 79));
		btnGuardar.setForeground(new Color(255, 255, 255));
		btnGuardar.setBounds(30, 300, 160, 45);
		Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);
		btnGuardar.setBackground(colorBase);
		btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panel.add(btnGuardar);

		btnGuardar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnGuardar.setBackground(colorHover);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnGuardar.setBackground(colorBase);
		    }
		});
		panel.add(btnGuardar);
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CLIENTES_GUARDADOS guardadosFrame=new CLIENTES_GUARDADOS();
				guardadosFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnGuardar)).dispose();
			}
		});

		JButton btnContinuar = new JButton("Guardar");
		btnContinuar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		btnContinuar.setBackground(new Color(55, 71, 79));
		btnContinuar.setForeground(new Color(255, 255, 255));
		btnContinuar.setBounds(245, 300, 160, 45);
		Color colorBase1 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover1 = new Color(96, 125, 139);
		btnContinuar.setBackground(colorBase1);
		btnContinuar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		panel.add(btnContinuar);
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
				String telefono = textField_1.getText();
				String correo = textField_2.getText();
				String direccion = textField_3.getText();

				if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty() || direccion.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
				} else {
					guardarClienteEnBD(nombre, telefono, correo, direccion);
					CLIENTES_GUARDADOS siguiente = new CLIENTES_GUARDADOS();
					siguiente.setVisible(true);
					((JFrame) SwingUtilities.getWindowAncestor(btnContinuar)).dispose();
				}
			}
		});

		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(CLIENTES.class.getResource("/imagenes/pan definitivo.png")));
		lblNewLabel_5.setBounds(261, 97, 144, 142);
		panel.add(lblNewLabel_5);
	}

	private void guardarClienteEnBD(String nombreApellido, String telefono, String correo, String direccion) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO clientes (nombre_apellido, telefono, correo, direccion) VALUES (?, ?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, nombreApellido);
			ps.setString(2, telefono);
			ps.setString(3, correo);
			ps.setString(4, direccion);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(this, "Cliente guardado correctamente");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
		}
	}
}