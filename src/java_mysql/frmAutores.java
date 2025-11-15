package java_mysql;

import MODELO.Autor;
import SERVICIO.AutorService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class frmAutores extends JFrame {

    private JTable tblAutores;
    private JTextField txtId, txtNombre, txtNacionalidad;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnVerListado;

    private AutorService service = new AutorService();
    private DefaultTableModel modelo;

    public frmAutores() {
        setTitle("CRUD Autores");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        configurarTabla();
        setVisible(true); // ahora la propia clase se hace visible
    }

    private void initComponents() {
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 150, 25);
        txtId.setEditable(false); // ID generado automáticamente
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 60, 150, 25);
        add(txtNombre);

        JLabel lblNacionalidad = new JLabel("Nacionalidad:");
        lblNacionalidad.setBounds(20, 100, 100, 25);
        add(lblNacionalidad);

        txtNacionalidad = new JTextField();
        txtNacionalidad.setBounds(120, 100, 150, 25);
        add(txtNacionalidad);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 150, 100, 30);
        btnGuardar.addActionListener(e -> guardarAutor());
        add(btnGuardar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(130, 150, 100, 30);
        btnActualizar.addActionListener(e -> actualizarAutor());
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(240, 150, 100, 30);
        btnEliminar.addActionListener(e -> eliminarAutor());
        add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(350, 150, 100, 30);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        add(btnLimpiar);

        btnVerListado = new JButton("Ver Listado");
        btnVerListado.setBounds(460, 150, 120, 30);
        btnVerListado.addActionListener(e -> cargarTabla());
        add(btnVerListado);

        tblAutores = new JTable();
        JScrollPane scroll = new JScrollPane(tblAutores);
        scroll.setBounds(20, 200, 740, 250);
        add(scroll);

        tblAutores.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && tblAutores.getSelectedRow() != -1) {
                int fila = tblAutores.getSelectedRow();
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtNacionalidad.setText(modelo.getValueAt(fila, 2).toString());
                btnGuardar.setEnabled(false);
            }
        });
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre", "Nacionalidad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblAutores.setModel(modelo);
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            for (Autor a : service.listarTodos()) {
                modelo.addRow(new Object[]{a.getId(), a.getNombre(), a.getNacionalidad()});
            }
            limpiarFormulario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtNacionalidad.setText("");
        txtNombre.requestFocus();
        tblAutores.clearSelection();
        btnGuardar.setEnabled(true);
    }

    private void guardarAutor() {
        try {
            String nombre = txtNombre.getText().trim();
            String nacionalidad = txtNacionalidad.getText().trim();
            service.guardarNuevo(nombre, nacionalidad);
            cargarTabla();
            JOptionPane.showMessageDialog(this, "Autor guardado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarAutor() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String nacionalidad = txtNacionalidad.getText().trim();
            service.actualizarAutor(id, nombre, nacionalidad);
            cargarTabla();
            JOptionPane.showMessageDialog(this, "Autor actualizado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarAutor() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            service.eliminarAutor(id);
            cargarTabla();
            JOptionPane.showMessageDialog(this, "Autor eliminado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new frmAutores();
    }
}
