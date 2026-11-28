package vista;

import controlador.GalletaController;
import modelo.Galleta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel para la gestión de Galletas.
 * Interfaz gráfica con Swing, JTable y DefaultTableModel.
 */
public class PanelGalletas extends JPanel {

    // Componentes de la interfaz
    private JTextField txtId, txtNombre, txtSabor, txtPrecio, txtStock;
    private JButton btnRegistrar, btnActualizar, btnEliminar, btnLimpiar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Controlador (Inyección de dependencia)
    private final GalletaController controller;

    public PanelGalletas() {
        this.controller = new GalletaController();
        initComponentes();
        initLayout();
        cargarTabla();
    }

    private void initComponentes() {
        // Formulario
        txtId = new JTextField(5);
        txtId.setEditable(false); // El ID no se ingresa a mano, lo genera la BD
        txtNombre = new JTextField(15);
        txtSabor = new JTextField(15);
        txtPrecio = new JTextField(10);
        txtStock = new JTextField(10);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        // Tabla
        String[] columnas = {"ID", "Nombre", "Sabor", "Precio", "Stock"};
        modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // La tabla no se edita directamente
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void initLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- PANEL SUPERIOR (Formulario) ---
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos de la Galleta"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: ID y Nombre
        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelFormulario.add(txtId, gbc);
        gbc.gridx = 2; gbc.gridy = 0; panelFormulario.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; panelFormulario.add(txtNombre, gbc);

        // Fila 2: Sabor y Precio
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(new JLabel("Sabor:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelFormulario.add(txtSabor, gbc);
        gbc.gridx = 2; gbc.gridy = 1; panelFormulario.add(new JLabel("Precio (S/):"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; panelFormulario.add(txtPrecio, gbc);

        // Fila 3: Stock
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelFormulario.add(txtStock, gbc);

        // --- PANEL DE BOTONES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        // Agregar el panel de botones al formulario (fila 4)
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        panelFormulario.add(panelBotones, gbc);

        // --- PANEL CENTRAL (Tabla) ---
        JScrollPane scrollPane = new JScrollPane(tabla);

        // Agregar todo al panel principal
        add(panelFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS DE LOS BOTONES ---
        btnRegistrar.addActionListener(e -> registrarGalleta());
        btnActualizar.addActionListener(e -> actualizarGalleta());
        btnEliminar.addActionListener(e -> eliminarGalleta());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        // Evento al seleccionar una fila de la tabla
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });
    }

    // ============================================================
    // LÓGICA DE LOS BOTONES
    // ============================================================

    private void registrarGalleta() {
        try {
            String nombre = txtNombre.getText().trim();
            String sabor = txtSabor.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());

            if (controller.registrarGalleta(nombre, sabor, precio, stock)) {
                JOptionPane.showMessageDialog(this, "Galleta registrada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar. Verifica los datos (precio > 0, stock >= 0).", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarGalleta() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona una galleta de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText().trim();
            String sabor = txtSabor.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());

            if (controller.actualizarGalleta(id, nombre, sabor, precio, stock)) {
                JOptionPane.showMessageDialog(this, "Galleta actualizada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarGalleta() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona una galleta de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar esta galleta?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (controller.eliminarGalleta(id)) {
                JOptionPane.showMessageDialog(this, "Galleta eliminada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar (puede tener pedidos asociados).", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtSabor.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        tabla.clearSelection();
    }

    private void cargarDatosDesdeTabla() {
        int fila = tabla.getSelectedRow();
        txtId.setText(tabla.getValueAt(fila, 0).toString());
        txtNombre.setText(tabla.getValueAt(fila, 1).toString());
        txtSabor.setText(tabla.getValueAt(fila, 2).toString());
        txtPrecio.setText(tabla.getValueAt(fila, 3).toString());
        txtStock.setText(tabla.getValueAt(fila, 4).toString());
    }

    private void cargarTabla() {
        // Limpiamos la tabla
        modeloTabla.setRowCount(0);

        // Traemos los datos del controlador
        List<Galleta> lista = controller.listarGalletas();
        for (Galleta g : lista) {
            Object[] fila = {
                    g.getIdGalleta(),
                    g.getNombre(),
                    g.getSabor(),
                    g.getPrecio(),
                    g.getStock()
            };
            modeloTabla.addRow(fila);
        }
    }
}