package vista;

import controlador.ClienteController;
import controlador.GalletaController;
import controlador.PedidoController;
import modelo.Cliente;
import modelo.Galleta;
import modelo.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel para el Punto de Venta (POS) y gestión de Pedidos.
 * Incluye cálculo en vivo de subtotal, descuento y delivery.
 */
public class PanelPedidos extends JPanel {

    // Componentes
    private JComboBox<Cliente> cbClientes;
    private JComboBox<Galleta> cbGalletas;
    private JSpinner spCantidad;
    private JComboBox<String> cbTipoEntrega;
    private JTextField txtDireccion, txtCostoDelivery;

    // Labels para el cálculo en vivo
    private JLabel lblSubtotal, lblDescuento, lblTotal;

    // Botones y Tabla
    private JButton btnRegistrar, btnAnular, btnLimpiar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Controladores
    private final PedidoController pedidoController;
    private final ClienteController clienteController;
    private final GalletaController galletaController;

    public PanelPedidos() {
        // Inicializar controladores
        this.pedidoController = new PedidoController();
        this.clienteController = new ClienteController();
        this.galletaController = new GalletaController();

        initComponentes();
        initLayout();
        cargarCombos();
        cargarTabla();
    }

    private void initComponentes() {
        // Combos
        cbClientes = new JComboBox<>();
        cbGalletas = new JComboBox<>();

        // Spinner para cantidad (mínimo 1, máximo 100, paso 1)
        spCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));

        // Tipo de entrega
        String[] tipos = {"TIENDA", "DELIVERY"};
        cbTipoEntrega = new JComboBox<>(tipos);

        txtDireccion = new JTextField(20);
        txtDireccion.setEnabled(false); // Deshabilitado por defecto (es TIENDA)
        txtCostoDelivery = new JTextField("0.0", 10);
        txtCostoDelivery.setEnabled(false);

        // Labels de cálculo
        lblSubtotal = new JLabel("S/ 0.00");
        lblDescuento = new JLabel("S/ 0.00");
        lblTotal = new JLabel("S/ 0.00");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotal.setForeground(new Color(0, 128, 0)); // Verde

        // Botones
        btnRegistrar = new JButton("Registrar Pedido");
        btnAnular = new JButton("Anular Pedido");
        btnLimpiar = new JButton("Limpiar");

        // Tabla
        String[] columnas = {"ID", "ID Cliente", "ID Galleta", "Cantidad", "Subtotal", "Descuento", "Delivery", "Total", "Entrega", "Estado", "Fecha"};
        modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void initLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- PANEL SUPERIOR (Formulario POS) ---
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Nuevo Pedido (POS)"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: Cliente y Galleta
        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelFormulario.add(cbClientes, gbc);
        gbc.gridx = 2; gbc.gridy = 0; panelFormulario.add(new JLabel("Galleta:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; panelFormulario.add(cbGalletas, gbc);

        // Fila 2: Cantidad y Tipo Entrega
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(new JLabel("Cantidad:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelFormulario.add(spCantidad, gbc);
        gbc.gridx = 2; gbc.gridy = 1; panelFormulario.add(new JLabel("Tipo Entrega:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; panelFormulario.add(cbTipoEntrega, gbc);

        // Fila 3: Dirección y Costo Delivery
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelFormulario.add(txtDireccion, gbc);
        gbc.gridx = 2; gbc.gridy = 2; panelFormulario.add(new JLabel("Costo Delivery (S/):"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; panelFormulario.add(txtCostoDelivery, gbc);

        // Fila 4: Resumen de Totales (Subtotal, Descuento, Total)
        JPanel panelTotales = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        panelTotales.add(new JLabel("Subtotal:"));
        panelTotales.add(lblSubtotal);
        panelTotales.add(new JLabel("Descuento:"));
        panelTotales.add(lblDescuento);
        panelTotales.add(new JLabel("TOTAL:"));
        panelTotales.add(lblTotal);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        panelFormulario.add(panelTotales, gbc);

        // Fila 5: Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnAnular);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        panelFormulario.add(panelBotones, gbc);

        // --- PANEL CENTRAL (Tabla) ---
        JScrollPane scrollPane = new JScrollPane(tabla);

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS ---
        // Actualizar cálculo cuando cambia la galleta o la cantidad
        cbGalletas.addActionListener(e -> calcularTotalesEnVivo());
        spCantidad.addChangeListener(e -> calcularTotalesEnVivo());

        // Habilitar/Deshabilitar campos según tipo de entrega
        cbTipoEntrega.addActionListener(e -> {
            boolean esDelivery = cbTipoEntrega.getSelectedItem().toString().equals("DELIVERY");
            txtDireccion.setEnabled(esDelivery);
            txtCostoDelivery.setEnabled(esDelivery);
            if (!esDelivery) {
                txtDireccion.setText("");
                txtCostoDelivery.setText("0.0");
            }
            calcularTotalesEnVivo();
        });

        // Actualizar cálculo si el usuario cambia el costo de delivery a mano
        txtCostoDelivery.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                calcularTotalesEnVivo();
            }
        });

        btnRegistrar.addActionListener(e -> registrarPedido());
        btnAnular.addActionListener(e -> anularPedido());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                // Aquí solo seleccionamos la fila para habilitar el botón Anular
            }
        });
    }

    // ============================================================
    // LÓGICA
    // ============================================================

    private void cargarCombos() {
        // Cargar Clientes
        cbClientes.removeAllItems();
        List<Cliente> clientes = clienteController.listarClientes();
        for (Cliente c : clientes) {
            cbClientes.addItem(c); // Usa el toString() de Cliente
        }

        // Cargar Galletas
        cbGalletas.removeAllItems();
        List<Galleta> galletas = galletaController.listarGalletas();
        for (Galleta g : galletas) {
            cbGalletas.addItem(g); // Usa el toString() de Galleta
        }

        calcularTotalesEnVivo();
    }

    private void calcularTotalesEnVivo() {
        // Si los combos están vacíos, no calculamos nada
        if (cbGalletas.getSelectedItem() == null) return;

        Galleta galleta = (Galleta) cbGalletas.getSelectedItem();
        int cantidad = (int) spCantidad.getValue();
        double costoDelivery = 0.0;

        try {
            costoDelivery = Double.parseDouble(txtCostoDelivery.getText().trim());
        } catch (NumberFormatException e) {
            costoDelivery = 0.0; // Si escribe letras, asumimos 0
        }

        // Lógica de cálculo (simula lo que hace el PedidoController)
        double subtotal = galleta.getPrecio() * cantidad;
        double descuento = (cantidad >= Pedido.CANTIDAD_MINIMA) ? (subtotal * Pedido.DESCUENTO) : 0.0;
        double total = (subtotal - descuento) + costoDelivery;

        // Actualizar Labels
        lblSubtotal.setText(String.format("S/ %.2f", subtotal));
        lblDescuento.setText(String.format("S/ %.2f", descuento));
        lblTotal.setText(String.format("S/ %.2f", total));
    }

    private void registrarPedido() {
        if (cbClientes.getSelectedItem() == null || cbGalletas.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente y una galleta.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = (Cliente) cbClientes.getSelectedItem();
        Galleta galleta = (Galleta) cbGalletas.getSelectedItem();
        int cantidad = (int) spCantidad.getValue();
        String tipoEntrega = cbTipoEntrega.getSelectedItem().toString();
        String direccion = txtDireccion.getText().trim();
        double costoDelivery = 0.0;

        try {
            costoDelivery = Double.parseDouble(txtCostoDelivery.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El costo de delivery debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (tipoEntrega.equals("DELIVERY") && direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar una dirección para el delivery.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Llamar al controlador
        if (pedidoController.registrarPedido(cliente.getId(), galleta.getIdGalleta(), cantidad, tipoEntrega, direccion, costoDelivery)) {
            JOptionPane.showMessageDialog(this, "Pedido registrado y stock descontado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarCombos(); // Recargar para ver el nuevo stock
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el pedido. Verifique el stock.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void anularPedido() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un pedido de la tabla para anular.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idPedido = (int) tabla.getValueAt(fila, 0);
        String estado = tabla.getValueAt(fila, 9).toString();

        if (estado.equals("ANULADO")) {
            JOptionPane.showMessageDialog(this, "Este pedido ya está anulado.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de anular este pedido? El stock será devuelto.", "Confirmar Anulación", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (pedidoController.anularPedido(idPedido)) {
                JOptionPane.showMessageDialog(this, "Pedido anulado y stock devuelto.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarCombos(); // Recargar stock en los combos
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al anular el pedido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        spCantidad.setValue(1);
        cbTipoEntrega.setSelectedIndex(0);
        txtDireccion.setText("");
        txtCostoDelivery.setText("0.0");
        tabla.clearSelection();
        calcularTotalesEnVivo();
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Pedido> lista = pedidoController.listarPedidos();
        for (Pedido p : lista) {
            Object[] fila = {
                    p.getIdPedido(),
                    p.getIdCliente(),
                    p.getIdGalleta(),
                    p.getCantidad(),
                    String.format("%.2f", p.getSubtotal()),
                    String.format("%.2f", p.getDescuento()),
                    String.format("%.2f", p.getCostoDelivery()),
                    String.format("%.2f", p.getTotal()),
                    p.getTipoEntrega(),
                    p.getEstado(),
                    p.getFecha() != null ? p.getFecha().toString() : ""
            };
            modeloTabla.addRow(fila);
        }
    }
}