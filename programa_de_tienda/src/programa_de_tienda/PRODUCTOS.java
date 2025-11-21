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

public class PRODUCTOS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PRODUCTOS frame = new PRODUCTOS();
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
	public PRODUCTOS() {
		setTitle("PRODUCTOS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(240, 237, 229));
		panel.setBounds(0, 0, 434, 401);
		contentPane.add(panel);
		
		JLabel lblVentas = new JLabel("PRODUCTOS");
		lblVentas.setForeground(new Color(38, 50, 56));
		lblVentas.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblVentas.setBounds(134, 11, 167, 49);
		panel.add(lblVentas);
		
		JLabel lblNewLabel_2 = new JLabel("Nombre:");
		lblNewLabel_2.setForeground(new Color(55, 71, 79));
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(10, 63, 59, 14);
		panel.add(lblNewLabel_2);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_1.setColumns(10);
		textField_1.setBackground(new Color(220, 210, 195));
		textField_1.setBounds(10, 82, 183, 20);
		panel.add(textField_1);
		Color colorBase2 = new Color(220, 210, 195);     
		Color colorHover2 = new Color(240, 230, 213);
		textField_1.setBackground(colorBase2);
		panel.add(textField_1);
		textField_1.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_1.setBackground(colorHover2);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_1.setBackground(colorBase2);
		    }
		});
		
		JLabel lblNewLabel_3 = new JLabel("Precio:");
		lblNewLabel_3.setForeground(new Color(55, 71, 79));
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(10, 113, 120, 14);
		panel.add(lblNewLabel_3);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_2.setColumns(10);
		textField_2.setBackground(new Color(220, 210, 195));
		textField_2.setBounds(10, 132, 183, 20);
		panel.add(textField_2);
		Color colorBase3 = new Color(220, 210, 195);     
		Color colorHover3 = new Color(240, 230, 213);
		textField_2.setBackground(colorBase3);
		panel.add(textField_2);
		textField_2.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_2.setBackground(colorHover3);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_2.setBackground(colorBase3);
		    }
		});
		
		JLabel lblNewLabel_4 = new JLabel("Categoria:");
		lblNewLabel_4.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel_4.setForeground(new Color(55, 71, 79));
		lblNewLabel_4.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(10, 163, 85, 20);
		panel.add(lblNewLabel_4);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_3.setColumns(10);
		textField_3.setBackground(new Color(220, 210, 195));
		textField_3.setBounds(10, 185, 183, 20);
		panel.add(textField_3);
		Color colorBase4 = new Color(220, 210, 195);     
		Color colorHover4 = new Color(240, 230, 213);
		textField_3.setBackground(colorBase4);
		panel.add(textField_3);
		textField_3.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_3.setBackground(colorHover4);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_3.setBackground(colorBase4);
		    }
		});
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(PRODUCTOS.class.getResource("/imagenes/pan definitivo.png")));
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
				String nombre = textField_1.getText();
				String categoria = textField_2.getText();
				String precio = textField_3.getText();
				String stock = textField_4.getText();

				if (nombre.isEmpty() || categoria.isEmpty() || precio.isEmpty() || stock.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
				} else {
					guardarProductoEnBD(nombre, categoria, precio, stock);
					PRODUCTOS_GUARDADOS siguiente = new PRODUCTOS_GUARDADOS();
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
				PRODUCTOS_GUARDADOS guardadosFrame=new PRODUCTOS_GUARDADOS();
				guardadosFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnGuardados)).dispose();
			}
		});
		
		JLabel lblNewLabel_4_1 = new JLabel("Stock:");
		lblNewLabel_4_1.setForeground(new Color(55, 71, 79));
		lblNewLabel_4_1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblNewLabel_4_1.setBounds(10, 216, 85, 14);
		panel.add(lblNewLabel_4_1);
		
		textField_4 = new JTextField();
		textField_4.setFont(new Font("Verdana", Font.PLAIN, 11));
		textField_4.setColumns(10);
		textField_4.setBackground(new Color(220, 210, 195));
		textField_4.setBounds(10, 238, 183, 20);
		panel.add(textField_4);
		Color colorBase5 = new Color(220, 210, 195);     
		Color colorHover5 = new Color(240, 230, 213);
		textField_4.setBackground(colorBase5);
		panel.add(textField_4);
		textField_4.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textField_4.setBackground(colorHover5);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textField_4.setBackground(colorBase5);
		    }
		});
	}
	private void guardarProductoEnBD(String nombre, String categoria, String precio, String stock) {
		String url = "jdbc:mysql://localhost:3306/tarea";
		String usuario = "root";
		String contraseña = "1258";

		String sql = "INSERT INTO producto (nombre, categoria, precio, stock) VALUES (?, ?, ?, ?)";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
			PreparedStatement ps = conexion.prepareStatement(sql);
			ps.setString(1, nombre);
			ps.setString(3, categoria);
			ps.setString(2, precio);
			ps.setString(4, stock);

			ps.executeUpdate();
			ps.close();
			conexion.close();

			JOptionPane.showMessageDialog(this, "Producto guardado correctamente");
		} catch (ClassNotFoundException | SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
		}
	}
}
