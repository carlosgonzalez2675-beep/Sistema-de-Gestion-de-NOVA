package programa_de_tienda;

import java.awt.*;
import java.awt.event.*;
import java.io.FileOutputStream;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.Document;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class VENTAS_GUARDADAS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTable table2;
	private DefaultTableModel model;
	private DefaultTableModel model2;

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
			 ResultSet rs = stmt.executeQuery("SELECT * FROM ventas")) {
			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getInt("id_ventas"),
					rs.getString("fecha"),
					rs.getString("total"),
					rs.getString("id_empleado"),
					rs.getString("id_cliente")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}
	}

	private void cargarDetalleVenta() {
		model2.setRowCount(0);
		try (Connection conn = conectar();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery("SELECT * FROM detalle_venta")) {
			while (rs.next()) {
				model2.addRow(new Object[] {
					rs.getInt("id_detalle"),
					rs.getInt("id_ventas"),
					rs.getInt("id_producto"),
					rs.getString("cantidad")
				});
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error al cargar detalle_venta: " + e.getMessage());
		}
	}

	private void generarFacturaPDF(int rowIndex) {
	    String idVenta = model.getValueAt(rowIndex, 0).toString();
	    String fecha = model.getValueAt(rowIndex, 1).toString();
	    String total = model.getValueAt(rowIndex, 2).toString();
	    String empleado = model.getValueAt(rowIndex, 3).toString();
	    String cliente = model.getValueAt(rowIndex, 4).toString();

	    JFileChooser fileChooser = new JFileChooser();
	    fileChooser.setDialogTitle("Guardar factura como PDF");
	    fileChooser.setSelectedFile(new java.io.File("Factura_" + idVenta + ".pdf"));

	    int userSelection = fileChooser.showSaveDialog(this);
	    if (userSelection != JFileChooser.APPROVE_OPTION) {
	        return;
	    }

	    java.io.File fileToSave = fileChooser.getSelectedFile();

	    Document documento = new Document();
	    try {
	        PdfWriter.getInstance(documento, new FileOutputStream(fileToSave));
	        documento.open();

	        // Encabezado con logo y nombre NOVA
	        try {
	            Image logo = Image.getInstance("logo.png");
	            logo.scaleToFit(80, 80);
	            logo.setAlignment(Image.ALIGN_LEFT);
	            documento.add(logo);
	        } catch (Exception e) {}

	        Paragraph nombreTienda = new Paragraph("NOVA");
	        nombreTienda.setAlignment(Paragraph.ALIGN_CENTER);
	        documento.add(nombreTienda);

	        documento.add(new Paragraph("Dirección: Calle Ejemplo #123, Tlaquepaque, Jalisco"));
	        documento.add(new Paragraph("Tel: 33-1234-5678"));
	        documento.add(new Paragraph(" "));
	        documento.add(new Paragraph("Factura de Venta"));
	        documento.add(new Paragraph("ID Venta: " + idVenta));
	        documento.add(new Paragraph("Fecha: " + fecha));
	        documento.add(new Paragraph("Total: $" + total));
	        documento.add(new Paragraph("Empleado: " + empleado));
	        documento.add(new Paragraph("Cliente: " + cliente));
	        documento.add(new Paragraph(" "));
	        documento.add(new Paragraph("Productos Vendidos:"));
	        documento.add(new Paragraph(" ")); // Espacio adicional antes de la tabla

	        PdfPTable tablaProductos = new PdfPTable(4);
	        tablaProductos.setWidthPercentage(100);
	        tablaProductos.addCell("Producto");
	        tablaProductos.addCell("Cantidad");
	        tablaProductos.addCell("Precio Unitario");
	        tablaProductos.addCell("Subtotal (con IVA)");

	        double totalCalculado = 0.0;

	        try (Connection conn = conectar();
	             PreparedStatement stmt = conn.prepareStatement(
	                 "SELECT p.nombre, dv.cantidad, p.precio " +
	                 "FROM detalle_venta dv " +
	                 "JOIN producto p ON dv.id_producto = p.id_producto " +
	                 "WHERE dv.id_ventas = ?")) {
	            stmt.setInt(1, Integer.parseInt(idVenta));
	            ResultSet rs = stmt.executeQuery();
	            while (rs.next()) {
	                String nombre = rs.getString("nombre");
	                String cantidadStr = rs.getString("cantidad");
	                String precioStr = rs.getString("precio");

	                double cantidad = Double.parseDouble(cantidadStr);
	                double precio = Double.parseDouble(precioStr);
	                double subtotal = cantidad * precio;
	                double iva = subtotal * 0.16;
	                double subtotalConIVA = subtotal + iva;
	                totalCalculado += subtotalConIVA;

	                tablaProductos.addCell(nombre);
	                tablaProductos.addCell(cantidadStr);
	                tablaProductos.addCell("$" + String.format("%.2f", precio));
	                tablaProductos.addCell("$" + String.format("%.2f", subtotalConIVA));
	            }
	        } catch (SQLException e) {
	            documento.add(new Paragraph("Error al cargar productos: " + e.getMessage()));
	        }

	        documento.add(tablaProductos);
	        documento.add(new Paragraph(" "));
	        documento.add(new Paragraph("Total Calculado (con IVA): $" + String.format("%.2f", totalCalculado)));

	        documento.close();

	        if (Desktop.isDesktopSupported()) {
	            Desktop.getDesktop().open(fileToSave);
	        }

	        JOptionPane.showMessageDialog(this, "Factura PDF generada correctamente.");
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(this, "Error al generar PDF: " + ex.getMessage());
	    }
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				VENTAS_GUARDADAS frame = new VENTAS_GUARDADAS();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public VENTAS_GUARDADAS() {
		setBackground(new Color(192, 192, 192));
		setTitle("VENTAS GUARDADAS");
		setIconImage(Toolkit.getDefaultToolkit().getImage(VENTAS_GUARDADAS.class.getResource("/imagenes/pan.png")));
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
		JLabel lblTitulo = new JLabel("Ventas Guardadas");
		lblTitulo.setForeground(new Color(38, 50, 56));
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		panelSuperior.add(lblTitulo);
		contentPane.add(panelSuperior, BorderLayout.NORTH);

		model = new DefaultTableModel(new Object[] {
			"ID", "Fecha", "Total", "id_Empleado", "id_Cliente"
		}, 0);
		table = new JTable(model);
		table.setForeground(new Color(55, 71, 79));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		model2 = new DefaultTableModel(new Object[] {
			"ID Detalle", "ID Venta", "ID Producto", "Cantidad"
		}, 0);
		table2 = new JTable(model2);
		table2.setForeground(new Color(55, 71, 79));
		table2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JPanel panelTablas = new JPanel();
		panelTablas.setLayout(new BoxLayout(panelTablas, BoxLayout.Y_AXIS));
		panelTablas.setBounds(0, 33, 714, 436);

		JScrollPane scrollPane1 = new JScrollPane(table);
		scrollPane1.setPreferredSize(new Dimension(714, 200));
		scrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

		JScrollPane scrollPane2 = new JScrollPane(table2);
		scrollPane2.setPreferredSize(new Dimension(714, 200));
		scrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

		panelTablas.add(scrollPane1);
		panelTablas.add(scrollPane2);
		contentPane.add(panelTablas);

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

		JButton btnFactura = new JButton("FACTURA");
		btnFactura.setForeground(Color.WHITE);
		btnFactura.setBackground(colorBase);
		btnFactura.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		btnFactura.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnFactura.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnFactura.setBackground(colorHover);
			}
			public void mouseExited(MouseEvent e) {
				btnFactura.setBackground(colorBase);
			}
		});
		btnFactura.addActionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(this, "Selecciona una venta primero.");
				return;
			}

			Object[] options = {"Impresa", "PDF"};
			int choice = JOptionPane.showOptionDialog(
				this,
				"¿Cómo deseas la factura?",
				"Generar Factura",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				options,
				options[1]
			);

			if (choice == 1) {
				generarFacturaPDF(selectedRow);
			} else if (choice == 0) {
				JOptionPane.showMessageDialog(this, "Función de impresión aún no implementada.");
			}
		});
		panelBotones.add(btnFactura);

		contentPane.add(panelBotones, BorderLayout.SOUTH);

		// Cargar datos en ambas tablas
		cargarDatos();
		cargarDetalleVenta();
	}
}