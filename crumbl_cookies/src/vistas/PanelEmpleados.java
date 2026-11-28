package vista;

import controlador.EmpleadoController;
import modelo.Empleado;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Panel para la gestión de Empleados.
 */
public class PanelEmpleados extends JPanel {

    // Componentes
    private JTextField txtId, txtNombre, txtApellido, txtDni, txtTelefono, txtCorreo, txtDireccion, txtCargo, txtSueldo;
    private JButton btnRegistrar, btnActualizar, btnEliminar, btnLimpiar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Controlador
    private final EmpleadoController controller;

    public PanelEmpleados() {
        this.controller = new EmpleadoController();
        initComponentes();
        initLayout();
        cargarTabla();
    }

    private void initComponentes() {
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtDni = new JTextField(10);
        txtTelefono = new JTextField(12);
        txtCorreo = new JTextField(20);
        txtDireccion = new JTextField(20);
        txtCargo = new JTextField(15);
        txtSueldo = new JTextField(10);

        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        String[] columnas = {"ID", "Nombre", "Apellido", "DNI", "Teléfono", "Correo", "Dirección", "Cargo", "Sueldo"};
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

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: ID, Nombre, Apellido
        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelFormulario.add(txtId, gbc);
        gbc.gridx = 2; gbc.gridy = 0; panelFormulario.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; panelFormulario.add(txtNombre, gbc);
        gbc.gridx = 4; gbc.gridy = 0; panelFormulario.add(new JLabel("Apellido:"), gbc);
        gbc.gridx = 5; gbc.gridy = 0; panelFormulario.add(txtApellido, gbc);

        // Fila 2: DNI, Teléfono, Correo
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(new JLabel("DNI:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelFormulario.add(txtDni, gbc);
        gbc.gridx = 2; gbc.gridy = 1; panelFormulario.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; panelFormulario.add(txtTelefono, gbc);
        gbc.gridx = 4; gbc.gridy = 1; panelFormulario.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 5; gbc.gridy = 1; panelFormulario.add(txtCorreo, gbc);

        // Fila 3: Dirección, Cargo, Sueldo
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelFormulario.add(txtDireccion, gbc);
        gbc.gridx = 2; gbc.gridy = 2; panelFormulario.add(new JLabel("Cargo:"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; panelFormulario.add(txtCargo, gbc);
        gbc.gridx = 4; gbc.gridy = 2; panelFormulario.add(new JLabel("Sueldo (S/):"), gbc);
        gbc.gridx = 5; gbc.gridy = 2; panelFormulario.add(txtSueldo, gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 6;
        panelFormulario.add(panelBotones, gbc);

        JScrollPane scrollPane = new JScrollPane(tabla);
        add(panelFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Eventos
        btnRegistrar.addActionListener(e -> registrarEmpleado());
        btnActualizar.addActionListener(e -> actualizarEmpleado());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarDatosDesdeTabla();
            }
        });
    }

    private void registrarEmpleado() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String dni = txtDni.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String cargo = txtCargo.getText().trim();
            double sueldo = Double.parseDouble(txtSueldo.getText().trim());

            if (controller.registrarEmpleado(nombre, apellido, dni, telefono, correo, direccion, cargo, sueldo)) {
                JOptionPane.showMessageDialog(this, "Empleado registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error. Verifica que el DNI no esté duplicado y el sueldo sea > 0.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El sueldo debe ser un número válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarEmpleado() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String dni = txtDni.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String cargo = txtCargo.getText().trim();
            double sueldo = Double.parseDouble(txtSueldo.getText().trim());

            if (controller.actualizarEmpleado(id, nombre, apellido, dni, telefono, correo, direccion, cargo, sueldo)) {
                JOptionPane.showMessageDialog(this, "Empleado actualizado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El sueldo debe ser un número válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEmpleado() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este empleado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtId.getText());
            if (controller.eliminarEmpleado(id)) {
                JOptionPane.showMessageDialog(this, "Empleado eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtCargo.setText("");
        txtSueldo.setText("");
        tabla.clearSelection();
    }

    private void cargarDatosDesdeTabla() {
        int fila = tabla.getSelectedRow();
        txtId.setText(tabla.getValueAt(fila, 0).toString());
        txtNombre.setText(tabla.getValueAt(fila, 1).toString());
        txtApellido.setText(tabla.getValueAt(fila, 2).toString());
        txtDni.setText(tabla.getValueAt(fila, 3).toString());
        txtTelefono.setText(tabla.getValueAt(fila, 4).toString());
        txtCorreo.setText(tabla.getValueAt(fila, 5).toString());
        txtDireccion.setText(tabla.getValueAt(fila, 6).toString());
        txtCargo.setText(tabla.getValueAt(fila, 7).toString());
        txtSueldo.setText(tabla.getValueAt(fila, 8).toString());
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Empleado> lista = controller.listarEmpleados();
        for (Empleado emp : lista) {
            Object[] fila = {
                    emp.getId(),
                    emp.getNombre(),
                    emp.getApellido(),
                    emp.getDni(),
                    emp.getTelefono(),
                    emp.getCorreo(),
                    emp.getDireccion(),
                    emp.getCargo(),
                    emp.getSueldo()
            };
            modeloTabla.addRow(fila);
        }
    }
}