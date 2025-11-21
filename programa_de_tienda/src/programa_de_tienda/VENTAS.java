package programa_de_tienda;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VENTAS extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
    private JTextField textFieldFecha, textFieldCantidad, textFieldPago;
    private JLabel labelPrecio, labelTotal, labelCambio;
    private JComboBox<String> comboEmpleados, comboClientes, comboProductos;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VENTAS frame = new VENTAS();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VENTAS() {
    	setIconImage(Toolkit.getDefaultToolkit().getImage(VENTAS.class.getResource("/imagenes/pan definitivo.png")));
        setTitle("VENTAS");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 550);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setForeground(new Color(55, 71, 79));
        panel.setBackground(new Color(240, 237, 229));
        panel.setBounds(0, 0, 484, 511);
        contentPane.add(panel);
        panel.setLayout(null);

        JLabel lblVentas = new JLabel("VENTAS");
        lblVentas.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblVentas.setBounds(187, 11, 113, 30);
        panel.add(lblVentas);

        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblFecha.setForeground(new Color(55, 71, 79));
        lblFecha.setBounds(10, 50, 100, 14);
        panel.add(lblFecha);

        textFieldFecha = new JTextField(LocalDate.now().toString());
        textFieldFecha.setBackground(new Color(220, 210, 195));
        textFieldFecha.setEditable(false);
        textFieldFecha.setBounds(10, 70, 200, 20);
        panel.add(textFieldFecha);
        Color colorBase2 = new Color(220, 210, 195);     
		Color colorHover2 = new Color(240, 230, 213);
		textFieldFecha.setBackground(colorBase2);
		textFieldFecha.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textFieldFecha.setBackground(colorHover2);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textFieldFecha.setBackground(colorBase2);
		    }
		});

        JLabel lblEmpleado = new JLabel("Empleado:");
        lblEmpleado.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblEmpleado.setForeground(new Color(55, 71, 79));
        lblEmpleado.setBounds(10, 100, 100, 14);
        panel.add(lblEmpleado);

        comboEmpleados = new JComboBox<>();
        comboEmpleados.setBackground(new Color(220, 210, 195));
        comboEmpleados.setBounds(10, 120, 200, 20);
        panel.add(comboEmpleados);
        Color colorBase3 = new Color(220, 210, 195);     
		Color colorHover3 = new Color(240, 230, 213);
		comboEmpleados.setBackground(colorBase3);
		comboEmpleados.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	comboEmpleados.setBackground(colorHover3);
		    }
		    public void mouseExited(MouseEvent e) {
		    	comboEmpleados.setBackground(colorBase3);
		    }
		});
        

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblCliente.setForeground(new Color(55, 71, 79));
        lblCliente.setBounds(10, 150, 100, 14);
        panel.add(lblCliente);

        comboClientes = new JComboBox<>();
        comboClientes.setBackground(new Color(220, 210, 195));
        comboClientes.setBounds(10, 170, 200, 20);
        panel.add(comboClientes);
        Color colorBase4 = new Color(220, 210, 195);     
		Color colorHover4 = new Color(240, 230, 213);
		comboClientes.setBackground(colorBase4);
		comboClientes.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	comboClientes.setBackground(colorHover4);
		    }
		    public void mouseExited(MouseEvent e) {
		    	comboClientes.setBackground(colorBase4);
		    }
		});

        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblProducto.setForeground(new Color(55, 71, 79));
        lblProducto.setBounds(10, 200, 100, 14);
        panel.add(lblProducto);

        comboProductos = new JComboBox<>();
        comboProductos.setBackground(new Color(220, 210, 195));
        comboProductos.setBounds(10, 220, 200, 20);
        panel.add(comboProductos);
        Color colorBase5 = new Color(220, 210, 195);     
		Color colorHover5 = new Color(240, 230, 213);
		comboProductos.setBackground(colorBase5);
		comboProductos.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	comboProductos.setBackground(colorHover5);
		    }
		    public void mouseExited(MouseEvent e) {
		    	comboProductos.setBackground(colorBase5);
		    }
		});

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblPrecio.setForeground(new Color(55, 71, 79));
        lblPrecio.setBounds(10, 250, 100, 14);
        panel.add(lblPrecio);

        labelPrecio = new JLabel("$0.00");
        labelPrecio.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        labelPrecio.setForeground(new Color(55, 71, 79));
        labelPrecio.setBounds(120, 250, 100, 14);
        panel.add(labelPrecio);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblCantidad.setForeground(new Color(55, 71, 79));
        lblCantidad.setBounds(10, 280, 100, 14);
        panel.add(lblCantidad);

        textFieldCantidad = new JTextField("1");
        textFieldCantidad.setBackground(new Color(220, 210, 195));
        textFieldCantidad.setBounds(10, 300, 200, 20);
        panel.add(textFieldCantidad);
        Color colorBase6 = new Color(220, 210, 195);     
		Color colorHover6 = new Color(240, 230, 213);
		textFieldCantidad.setBackground(colorBase6);
		textFieldCantidad.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textFieldCantidad.setBackground(colorHover6);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textFieldCantidad.setBackground(colorBase6);
		    }
		});

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblTotal.setForeground(new Color(55, 71, 79));
        lblTotal.setBounds(10, 330, 100, 14);
        panel.add(lblTotal);

        labelTotal = new JLabel("$0.00");
        labelTotal.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        labelTotal.setForeground(new Color(55, 71, 79));
        labelTotal.setBounds(120, 330, 100, 14);
        panel.add(labelTotal);

        JLabel lblPago = new JLabel("Pago del cliente:");
        lblPago.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblPago.setForeground(new Color(55, 71, 79));
        lblPago.setBounds(10, 360, 150, 14);
        panel.add(lblPago);

        textFieldPago = new JTextField();
        textFieldPago.setBackground(new Color(220, 210, 195));
        textFieldPago.setBounds(10, 380, 200, 20);
        panel.add(textFieldPago);
        Color colorBase7 = new Color(220, 210, 195);     
		Color colorHover7 = new Color(240, 230, 213);
		textFieldPago.setBackground(colorBase7);
		textFieldPago.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	textFieldPago.setBackground(colorHover7);
		    }
		    public void mouseExited(MouseEvent e) {
		    	textFieldPago.setBackground(colorBase7);
		    }
		});
        

        JLabel lblCambio = new JLabel("Cambio:");
        lblCambio.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblCambio.setForeground(new Color(55, 71, 79));
        lblCambio.setBounds(10, 410, 100, 14);
        panel.add(lblCambio);

        labelCambio = new JLabel("$0.00");
        labelCambio.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        labelCambio.setForeground(new Color(55, 71, 79));
        labelCambio.setBounds(120, 410, 100, 14);
        panel.add(labelCambio);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btnGuardar.setBackground(new Color(55, 71, 79));
        btnGuardar.setForeground(new Color(255, 255, 255));
        btnGuardar.setBounds(300, 380, 160, 45);
        panel.add(btnGuardar);
        Color colorBase = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover = new Color(96, 125, 139);
		btnGuardar.setBackground(colorBase);
		btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnGuardar.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnGuardar.setBackground(colorHover);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnGuardar.setBackground(colorBase);
		    }
		});
        
        JButton btnVerGuardados = new JButton("Ver Guardados");
        btnVerGuardados.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btnVerGuardados.setBackground(new Color(55, 71, 79));
        btnVerGuardados.setForeground(new Color(255, 255, 255));
        btnVerGuardados.setBounds(300, 326, 160, 45);
        panel.add(btnVerGuardados);
        Color colorBase1 = new Color(55, 71, 79);     // gris azulado profundo
		Color colorHover1 = new Color(96, 125, 139);
		btnVerGuardados.setBackground(colorBase1);
		btnVerGuardados.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btnVerGuardados.addMouseListener(new MouseAdapter() {
		    public void mouseEntered(MouseEvent e) {
		    	btnVerGuardados.setBackground(colorHover1);
		    }
		    public void mouseExited(MouseEvent e) {
		    	btnVerGuardados.setBackground(colorBase1);
		    }
		});
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(VENTAS.class.getResource("/imagenes/pan definitivo.png")));
        lblNewLabel.setBounds(300, 123, 150, 141);
        panel.add(lblNewLabel);
        btnVerGuardados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VENTAS_GUARDADAS ventaFrame=new VENTAS_GUARDADAS();
				ventaFrame.setVisible(true);;
				((JFrame) SwingUtilities.getWindowAncestor(btnVerGuardados)).dispose();
			}
		});

        btnGuardar.addActionListener(e -> guardarVenta());

        comboProductos.addActionListener(e -> actualizarPrecioYTotal());

        textFieldCantidad.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                actualizarPrecioYTotal();
            }
        });

        cargarCombos();
    }
    private void cargarCombos() {
        try (Connection conn = ConexionBD.conectar()) {
            PreparedStatement psClientes = conn.prepareStatement("SELECT id_cliente, nombre_apellido FROM clientes");
            ResultSet rsClientes = psClientes.executeQuery();
            while (rsClientes.next()) {
                comboClientes.addItem(rsClientes.getInt("id_cliente") + " - " + rsClientes.getString("nombre_apellido"));
                Color colorBase7 = new Color(220, 210, 195);     
        		Color colorHover7 = new Color(240, 230, 213);
                comboClientes.setBackground(colorBase7);
                comboClientes.addMouseListener(new MouseAdapter() {
        		    public void mouseEntered(MouseEvent e) {
                        comboClientes.setBackground(colorHover7);
        		    }
        		    public void mouseExited(MouseEvent e) {
                        comboClientes.setBackground(colorBase7);
        		    }
        		});
            }

            PreparedStatement psEmpleados = conn.prepareStatement("SELECT id_empleado, nombre_apellido FROM empleados");
            ResultSet rsEmpleados = psEmpleados.executeQuery();
            while (rsEmpleados.next()) {
                comboEmpleados.addItem(rsEmpleados.getInt("id_empleado") + " - " + rsEmpleados.getString("nombre_apellido"));
            }

            PreparedStatement psProductos = conn.prepareStatement("SELECT id_producto, nombre FROM producto");
            ResultSet rsProductos = psProductos.executeQuery();
            while (rsProductos.next()) {
                comboProductos.addItem(rsProductos.getInt("id_producto") + " - " + rsProductos.getString("nombre"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al cargar datos.");
        }
    }

    private void actualizarPrecioYTotal() {
        try (Connection conn = ConexionBD.conectar()) {
            if (comboProductos.getSelectedItem() == null) return;

            int idProducto = Integer.parseInt(comboProductos.getSelectedItem().toString().split(" - ")[0]);
            PreparedStatement ps = conn.prepareStatement("SELECT precio FROM producto WHERE id_producto = ?");
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double precio = rs.getDouble("precio");
                labelPrecio.setText("$" + precio);

                int cantidad = Integer.parseInt(textFieldCantidad.getText());
                double total = precio * cantidad;
                labelTotal.setText("$" + total);
            }
        } catch (Exception e) {
            labelPrecio.setText("$0.00");
            labelTotal.setText("$0.00");
        }
    }

    private void guardarVenta() {
        try (Connection conn = ConexionBD.conectar()) {
            conn.setAutoCommit(false);

            String fecha = textFieldFecha.getText();
            int idEmpleado = Integer.parseInt(comboEmpleados.getSelectedItem().toString().split(" - ")[0]);
            int idCliente = Integer.parseInt(comboClientes.getSelectedItem().toString().split(" - ")[0]);
            int idProducto = Integer.parseInt(comboProductos.getSelectedItem().toString().split(" - ")[0]);
            int cantidad = Integer.parseInt(textFieldCantidad.getText());
            double pagoCliente = Double.parseDouble(textFieldPago.getText());

            // Obtener precio
            PreparedStatement psPrecio = conn.prepareStatement("SELECT precio, stock FROM producto WHERE id_producto = ?");
            psPrecio.setInt(1, idProducto);
            ResultSet rsPrecio = psPrecio.executeQuery();
            double precio = 0;
            int stockActual = 0;
            if (rsPrecio.next()) {
                precio = rsPrecio.getDouble("precio");
                stockActual = rsPrecio.getInt("stock");
            }

            double total = precio * cantidad;
            double cambio = pagoCliente - total;

            if (cantidad > stockActual) {
                JOptionPane.showMessageDialog(null, "No hay suficiente stock disponible.");
                return;
            }

            // Insertar venta
            String sqlVenta = "INSERT INTO ventas (fecha, total, id_empleado, id_cliente) VALUES (?, ?, ?, ?)";
            PreparedStatement psVenta = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS);
            psVenta.setString(1, fecha);
            psVenta.setDouble(2, total);
            psVenta.setInt(3, idEmpleado);
            psVenta.setInt(4, idCliente);
            psVenta.executeUpdate();

            ResultSet rsVenta = psVenta.getGeneratedKeys();
            int idVentaGenerada = -1;
            if (rsVenta.next()) {
                idVentaGenerada = rsVenta.getInt(1);
            }

            // Insertar detalle
            String sqlDetalle = "INSERT INTO detalle_venta (id_ventas, id_producto, cantidad) VALUES (?, ?, ?)";
            PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle);
            psDetalle.setInt(1, idVentaGenerada);
            psDetalle.setInt(2, idProducto);
            psDetalle.setInt(3, cantidad);
            psDetalle.executeUpdate();

            // Actualizar stock
            String sqlStock = "UPDATE producto SET stock = stock - ? WHERE id_producto = ?";
            PreparedStatement psStock = conn.prepareStatement(sqlStock);
            psStock.setInt(1, cantidad);
            psStock.setInt(2, idProducto);
            psStock.executeUpdate();

            conn.commit();

            labelCambio.setText("$" + cambio);
            JOptionPane.showMessageDialog(null, "Venta guardada correctamente.\nCambio: $" + cambio);
            VENTAS_GUARDADAS siguiente = new VENTAS_GUARDADAS();
            siguiente.setVisible(true);
            this.dispose();


        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar la venta.");
        }
    }
}