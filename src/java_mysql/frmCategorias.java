package java_mysql;

import MODELO.Categoria;
import SERVICIO.CategoriaService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class frmCategorias extends JFrame {

    private final CategoriaService service = new CategoriaService();
    private DefaultTableModel modelo;

    private JTable tblCategorias;
    private JTextField txtId, txtNombre;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnRegresar;

    public frmCategorias() {
        setTitle("Gestión de Categorías");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        configurarTabla();
        cargarTabla();

        // Evitar que cerrar X cierre todo el menú
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    private void initComponents() {
        setLayout(null);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 50, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(80, 20, 100, 25);
        txtId.setEditable(false);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(20, 60, 50, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(80, 60, 200, 25);
        add(txtNombre);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 100, 100, 25);
        btnGuardar.addActionListener(e -> guardarCategoria());
        add(btnGuardar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(130, 100, 120, 25);
        btnActualizar.addActionListener(e -> actualizarCategoria());
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(260, 100, 100, 25);
        btnEliminar.addActionListener(e -> eliminarCategoria());
        add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(370, 100, 100, 25);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        add(btnLimpiar);

        btnRegresar = new JButton("Regresar al Menú");
        btnRegresar.setBounds(480, 100, 180, 25);
        btnRegresar.addActionListener(e -> dispose());
        add(btnRegresar);

        tblCategorias = new JTable();
        JScrollPane scroll = new JScrollPane(tblCategorias);
        scroll.setBounds(20, 140, 650, 200);
        add(scroll);
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tblCategorias.setModel(modelo);
        tblCategorias.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblCategorias.getSelectedRow() != -1) {
                int fila = tblCategorias.getSelectedRow();
                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                btnGuardar.setEnabled(false);
            }
        });
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            for (Categoria c : service.listarTodos()) {
                modelo.addRow(new Object[]{c.getId(), c.getNombre()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void guardarCategoria() {
        try {
            service.guardarNuevo(txtNombre.getText().trim());
            cargarTabla();
            limpiarFormulario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void actualizarCategoria() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            service.actualizarCategoria(id, txtNombre.getText().trim());
            cargarTabla();
            limpiarFormulario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void eliminarCategoria() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            service.eliminarCategoria(id);
            cargarTabla();
            limpiarFormulario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        btnGuardar.setEnabled(true);
        tblCategorias.clearSelection();
    }

    public static void main(String[] args) {
        new frmCategorias().setVisible(true);
    }
}
