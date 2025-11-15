package java_mysql;

import SERVICIO.AlumnoService;
import MODELO.Alumno;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class frmAlumnos extends JFrame {

    private final AlumnoService service = new AlumnoService();
    private DefaultTableModel modelo;

    // Componentes
    private JTable tblAlumnos;
    private JTextField txtId, txtNombre, txtEmail, txtEdad;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnVerListado, btnRegresar;

    public frmAlumnos() {
        setTitle("Gestión de Alumnos");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // solo se cierra esta ventana
        setLayout(null); // layout manual

        initComponentes();
        configurarTabla();
        agregarListenerTabla();
    }

    private void initComponentes() {
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 150, 25);
        txtId.setEditable(false);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 60, 150, 25);
        add(txtNombre);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 100, 80, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(120, 100, 150, 25);
        add(txtEmail);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 140, 80, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(120, 140, 150, 25);
        add(txtEdad);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 180, 120, 30);
        btnGuardar.addActionListener(e -> guardarAlumno());
        add(btnGuardar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(150, 180, 120, 30);
        btnActualizar.addActionListener(e -> actualizarAlumno());
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(280, 180, 120, 30);
        btnEliminar.addActionListener(e -> eliminarAlumno());
        add(btnEliminar);

        btnLimpiar = new JButton("Limpiar Campos");
        btnLimpiar.setBounds(410, 180, 150, 30);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        add(btnLimpiar);

        btnVerListado = new JButton("Ver Listado");
        btnVerListado.setBounds(570, 180, 150, 30);
        btnVerListado.addActionListener(e -> cargarTabla());
        add(btnVerListado);

        btnRegresar = new JButton("Regresar al Menú Principal");
        btnRegresar.setBounds(20, 420, 220, 30);
        btnRegresar.addActionListener(e -> this.dispose());
        add(btnRegresar);

        tblAlumnos = new JTable();
        JScrollPane scroll = new JScrollPane(tblAlumnos);
        scroll.setBounds(20, 220, 740, 180);
        add(scroll);
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre", "Email", "Edad"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tblAlumnos.setModel(modelo);
    }

    private void agregarListenerTabla() {
        tblAlumnos.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && tblAlumnos.getSelectedRow() != -1) {
                int fila = tblAlumnos.getSelectedRow();
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtEmail.setText(modelo.getValueAt(fila, 2).toString());
                txtEdad.setText(modelo.getValueAt(fila, 3).toString());
                btnGuardar.setEnabled(false);
            }
        });
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            List<Alumno> lista = service.listarTodos();
            for (Alumno a : lista) {
                modelo.addRow(new Object[]{a.getId(), a.getNombre(), a.getEmail(), a.getEdad()});
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtEdad.setText("");
        txtNombre.requestFocus();
        tblAlumnos.clearSelection();
        btnGuardar.setEnabled(true);
    }

    private void guardarAlumno() {
        try {
            String nombre = txtNombre.getText().trim();
            String email = txtEmail.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            service.guardarNuevo(nombre, email, edad);
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Alumno guardado.");
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void actualizarAlumno() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String email = txtEmail.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            service.actualizarAlumno(id, nombre, email, edad);
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Alumno actualizado.");
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void eliminarAlumno() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            service.eliminarAlumno(id);
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Alumno eliminado.");
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void mostrarError(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmAlumnos().setVisible(true));
    }
}
