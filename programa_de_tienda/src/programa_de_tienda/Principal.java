package programa_de_tienda;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Principal frame = new Principal();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Principal() {
		setTitle("NOVA - Gestión Comercial");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 650);
		setResizable(false);
		setLocationRelativeTo(null);
		setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/pan.png")));

		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 237, 229)); // blanco humo
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblTitulo = new JLabel("NOVA");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblTitulo.setForeground(new Color(38, 50, 56)); // gris carbón
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(0, 20, 500, 50);
		contentPane.add(lblTitulo);

		JLabel lblImagen = new JLabel();
		lblImagen.setIcon(new ImageIcon(Principal.class.getResource("/imagenes/pan definitivo.png")));
		lblImagen.setBounds(170, 80, 160, 160);
		contentPane.add(lblImagen);

		Font botonFont = new Font("Segoe UI", Font.PLAIN, 18);
		Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);  // gris azulado claro

		int ancho = 200, alto = 45, x = 150, y = 270, espacio = 60;

		JButton btnClientes = crearBoton("CLIENTES", x, y, ancho, alto, botonFont, colorBase, colorHover);
		btnClientes.addActionListener(e -> abrirVentana(new CLIENTES()));
		contentPane.add(btnClientes);

		JButton btnEmpleados = crearBoton("EMPLEADOS", x, y += espacio, ancho, alto, botonFont, colorBase, colorHover);
		btnEmpleados.addActionListener(e -> {
			JPasswordField passwordField = new JPasswordField();
			int option = JOptionPane.showConfirmDialog(null, passwordField, "Ingrese la contraseña", JOptionPane.OK_CANCEL_OPTION);
			if (option == JOptionPane.OK_OPTION && new String(passwordField.getPassword()).equals("1258")) {
				abrirVentana(new EMPLEADOS());
			} else {
				JOptionPane.showMessageDialog(null, "Contraseña incorrecta", "Error", JOptionPane.ERROR_MESSAGE);
			}
		});
		contentPane.add(btnEmpleados);

		JButton btnProveedores = crearBoton("PROVEEDORES", x, y += espacio, ancho, alto, botonFont, colorBase, colorHover);
		btnProveedores.addActionListener(e -> abrirVentana(new PROVEEDORES()));
		contentPane.add(btnProveedores);

		JButton btnVentas = crearBoton("VENTAS", x, y += espacio, ancho, alto, botonFont, colorBase, colorHover);
		btnVentas.addActionListener(e -> abrirVentana(new VENTAS()));
		contentPane.add(btnVentas);

		JButton btnProductos = crearBoton("PRODUCTOS", x, y += espacio, ancho, alto, botonFont, colorBase, colorHover);
		btnProductos.addActionListener(e -> abrirVentana(new PRODUCTOS()));
		contentPane.add(btnProductos);

		JLabel lblPie = new JLabel("<html><center>Sistema de registro y administración<br>de NOVA</center></html>");
		lblPie.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		lblPie.setForeground(new Color(69, 90, 100)); // gris profundo con verde sutil
		lblPie.setHorizontalAlignment(SwingConstants.CENTER);
		lblPie.setBounds(0, 560, 500, 40);
		contentPane.add(lblPie);
	}

	private JButton crearBoton(String texto, int x, int y, int ancho, int alto, Font fuente, Color fondo, Color hover) {
		JButton boton = new JButton(texto);
		boton.setFont(fuente);
		boton.setBackground(fondo);
		boton.setForeground(Color.WHITE);
		boton.setBounds(x, y, ancho, alto);
		boton.setFocusPainted(false);
		boton.setBorder(BorderFactory.createEmptyBorder());
		boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

		boton.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				boton.setBackground(hover);
			}
			public void mouseExited(MouseEvent e) {
				boton.setBackground(fondo);
			}
		});
		return boton;
	}

	private void abrirVentana(JFrame ventana) {
		ventana.setVisible(true);
		this.dispose();
	}
}