package vista;

import controlador.ClienteController;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel para la gestión de Clientes.
 * Interfaz gráfica con Swing, JTable y DefaultTableModel.
 */
public class PanelClientes extends JPanel {

    // Componentes de la interfaz
    private JTextField txtId, txtNombre, txtApellido, txtTelefono, txtCorreo, txtAlergias;
    private JComboBox<String> cbGenero;
    private JButton btnRegistrar, btnActualizar, btnEliminar, btnLimpiar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Controlador
    private final ClienteController controller;

    public PanelClientes() {
        this.controller = new ClienteController();
        initComponentes();
        initLayout();
        cargarTabla();
    }

    private void initComponentes() {
        // Formulario
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtTelefono = new JTextField(12);
        txtCorreo = new JTextField(20);
        txtAlergias = new JTextField(20);

        // ComboBox para el género
        String[] generos = {"MASCULINO", "FEMENINO", "OTRO"};
        cbGenero = new JComboBox<>(generos);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        // Tabla
        String[] columnas = {"ID", "Nombre", "Apellido", "Teléfono", "Correo", "Género", "Alergias"};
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

        // --- PANEL SUPERIOR (Formulario) ---
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: ID y Nombre
        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelFormulario.add(txtId, gbc);
        gbc.gridx = 2; gbc.gridy = 0; panelFormulario.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; panelFormulario.add(txtNombre, gbc);

        // Fila 2: Apellido y Teléfono
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(new JLabel("Apellido:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelFormulario.add(txtApellido, gbc);
        gbc.gridx = 2; gbc.gridy = 1; panelFormulario.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; panelFormulario.add(txtTelefono, gbc);

        // Fila 3: Correo y Género
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelFormulario.add(txtCorreo, gbc);
        gbc.gridx = 2; gbc.gridy = 2; panelFormulario.add(new JLabel("Género:"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; panelFormulario.add(cbGenero, gbc);

        // Fila 4: Alergias
        gbc.gridx = 0; gbc.gridy = 3; panelFormulario.add(new JLabel("Alergias:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 3;
        panelFormulario.add(txtAlergias, gbc);
        gbc.gridwidth = 1; // Restaurar el gridwidth

        // --- PANEL DE BOTONES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        panelFormulario.add(panelBotones, gbc);

        // --- PANEL CENTRAL (Tabla) ---
        JScrollPane scrollPane = new JScrollPane(tabla);

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS ---
        btnRegistrar.addActionListener(e -> registrarCliente());
        btnActualizar.addActionListener(e -> actualizarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });
    }

    // ============================================================
    // LÓGICA DE LOS BOTONES
    // ============================================================

    private void registrarCliente() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String genero = cbGenero.getSelectedItem().toString();
        String alergias = txtAlergias.getText().trim();

        if (controller.registrarCliente(nombre, apellido, telefono, correo, genero, alergias)) {
            JOptionPane.showMessageDialog(this, "Cliente registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar. Nombre y apellido son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarCliente() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = Integer.parseInt(txtId.getText());
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String genero = cbGenero.getSelectedItem().toString();
        String alergias = txtAlergias.getText().trim();

        if (controller.actualizarCliente(id, nombre, apellido, telefono, correo, genero, alergias)) {
            JOptionPane.showMessageDialog(this, "Cliente actualizado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarCliente() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (controller.eliminarCliente(id)) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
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
        txtApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        cbGenero.setSelectedIndex(0);
        txtAlergias.setText("");
        tabla.clearSelection();
    }

    private void cargarDatosDesdeTabla() {
        int fila = tabla.getSelectedRow();
        txtId.setText(tabla.getValueAt(fila, 0).toString());
        txtNombre.setText(tabla.getValueAt(fila, 1).toString());
        txtApellido.setText(tabla.getValueAt(fila, 2).toString());
        txtTelefono.setText(tabla.getValueAt(fila, 3).toString());
        txtCorreo.setText(tabla.getValueAt(fila, 4).toString());

        // Seleccionar el género en el ComboBox
        String genero = tabla.getValueAt(fila, 5).toString();
        for (int i = 0; i < cbGenero.getItemCount(); i++) {
            if (cbGenero.getItemAt(i).equals(genero)) {
                cbGenero.setSelectedIndex(i);
                break;
            }
        }

        txtAlergias.setText(tabla.getValueAt(fila, 6).toString());
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Cliente> lista = controller.listarClientes();
        for (Cliente c : lista) {
            Object[] fila = {
                    c.getId(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getTelefono(),
                    c.getCorreo(),
                    c.getGenero(),
                    c.getAlergias()
            };
            modeloTabla.addRow(fila);
        }
    }
}