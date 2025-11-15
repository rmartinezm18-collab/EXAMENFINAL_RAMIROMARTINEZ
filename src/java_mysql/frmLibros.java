package java_mysql;

import MODELO.Libro;
import MODELO.Autor;
import MODELO.Categoria;
import SERVICIO.LibroService;
import SERVICIO.AutorService;
import SERVICIO.CategoriaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class frmLibros {

    JFrame frame;
    private JTable tblLibros;
    private JTextField txtId, txtTitulo;
    private JComboBox<String> cbAutor, cbCategoria;
    private JButton btnGuardar, btnActualizar, btnEliminar, btnLimpiar, btnVerListado, btnFavorito;

    private LibroService libroService = new LibroService();
    private AutorService autorService = new AutorService();
    private CategoriaService categoriaService = new CategoriaService();

    private DefaultTableModel modelo;

    public frmLibros() {
        frame = new JFrame("CRUD Libros");
        frame.setSize(950, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        configurarTabla();
        cargarCombos();

        frame.setVisible(true);
    }

    private void initComponents() {
        frame.setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 100, 25);
        frame.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 20, 150, 25);
        txtId.setEditable(false);
        frame.add(txtId);

        JLabel lblTitulo = new JLabel("Título:");
        lblTitulo.setBounds(20, 60, 100, 25);
        frame.add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(130, 60, 250, 25);
        frame.add(txtTitulo);

        JLabel lblAutor = new JLabel("Autor:");
        lblAutor.setBounds(20, 100, 100, 25);
        frame.add(lblAutor);

        cbAutor = new JComboBox<>();
        cbAutor.setBounds(130, 100, 200, 25);
        frame.add(cbAutor);

        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(20, 140, 100, 25);
        frame.add(lblCategoria);

        cbCategoria = new JComboBox<>();
        cbCategoria.setBounds(130, 140, 200, 25);
        frame.add(cbCategoria);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 190, 100, 30);
        btnGuardar.addActionListener(e -> guardarLibro());
        frame.add(btnGuardar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(130, 190, 100, 30);
        btnActualizar.addActionListener(e -> actualizarLibro());
        frame.add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(240, 190, 100, 30);
        btnEliminar.addActionListener(e -> eliminarLibro());
        frame.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(350, 190, 100, 30);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        frame.add(btnLimpiar);

        btnVerListado = new JButton("Ver Listado");
        btnVerListado.setBounds(460, 190, 120, 30);
        btnVerListado.addActionListener(e -> cargarTabla());
        frame.add(btnVerListado);

        btnFavorito = new JButton("Marcar/Desmarcar Favorito");
        btnFavorito.setBounds(600, 190, 220, 30);
        btnFavorito.addActionListener(e -> toggleFavorito());
        frame.add(btnFavorito);

        tblLibros = new JTable();
        JScrollPane scroll = new JScrollPane(tblLibros);
        scroll.setBounds(20, 240, 900, 260);
        frame.add(scroll);

        tblLibros.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && tblLibros.getSelectedRow() != -1) {
                int fila = tblLibros.getSelectedRow();

                txtId.setText(modelo.getValueAt(fila, 0).toString());
                txtTitulo.setText(modelo.getValueAt(fila, 1).toString());

                String autorNombre = modelo.getValueAt(fila, 2).toString();
                String categoriaNombre = modelo.getValueAt(fila, 3).toString();

                cbAutor.setSelectedItem(autorNombre);
                if (cbAutor.getSelectedIndex() == -1) cbAutor.setSelectedIndex(0);

                cbCategoria.setSelectedItem(categoriaNombre);
                if (cbCategoria.getSelectedIndex() == -1) cbCategoria.setSelectedIndex(0);

                btnGuardar.setEnabled(false);
            }
        });
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Título", "Autor", "Categoría", "Favorito"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblLibros.setModel(modelo);
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            for (Libro l : libroService.listarTodos()) {
                String nombreAutor = libroService.getNombreAutor(l.getAutorId());
                String nombreCategoria = libroService.getNombreCategoria(l.getCategoriaId());
                String favorito = l.isFavorito() ? "Sí" : "No";
                modelo.addRow(new Object[]{
                        l.getId(),
                        l.getTitulo(),
                        nombreAutor,
                        nombreCategoria,
                        favorito
                });
            }
            limpiarFormulario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void cargarCombos() {
        try {
            cbAutor.removeAllItems();
            cbCategoria.removeAllItems();

            cbAutor.addItem("--Seleccione--");
            cbCategoria.addItem("--Seleccione--");

            autorService.listarTodos().forEach(a -> cbAutor.addItem(a.getNombre()));
            categoriaService.listarTodos().forEach(c -> cbCategoria.addItem(c.getNombre()));

            cbAutor.setSelectedIndex(0);
            cbCategoria.setSelectedIndex(0);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtTitulo.setText("");

        if (cbAutor.getItemCount() > 0) cbAutor.setSelectedIndex(0);
        if (cbCategoria.getItemCount() > 0) cbCategoria.setSelectedIndex(0);

        tblLibros.clearSelection();
        btnGuardar.setEnabled(true);
    }

    private void guardarLibro() {
        try {
            String titulo = txtTitulo.getText().trim();
            if (titulo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Ingrese el título.");
                return;
            }
            if (cbAutor.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(frame, "Seleccione un autor.");
                return;
            }
            if (cbCategoria.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(frame, "Seleccione una categoría.");
                return;
            }

            int autorId = autorService.obtenerIdPorNombre((String) cbAutor.getSelectedItem());
            int categoriaId = categoriaService.obtenerIdPorNombre((String) cbCategoria.getSelectedItem());

            libroService.guardarNuevo(titulo, autorId, categoriaId);

            cargarTabla();
            JOptionPane.showMessageDialog(frame, "Libro guardado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void actualizarLibro() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Seleccione un libro.");
                return;
            }

            int id = Integer.parseInt(txtId.getText().trim());
            String titulo = txtTitulo.getText().trim();

            if (titulo.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Ingrese el título.");
                return;
            }
            if (cbAutor.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(frame, "Seleccione un autor.");
                return;
            }
            if (cbCategoria.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(frame, "Seleccione una categoría.");
                return;
            }

            int autorId = autorService.obtenerIdPorNombre((String) cbAutor.getSelectedItem());
            int categoriaId = categoriaService.obtenerIdPorNombre((String) cbCategoria.getSelectedItem());

            libroService.actualizarLibro(id, titulo, autorId, categoriaId);

            cargarTabla();
            JOptionPane.showMessageDialog(frame, "Libro actualizado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void eliminarLibro() {
        try {
            int id = Integer.parseInt(txtId.getText());
            libroService.eliminarLibro(id);
            cargarTabla();
            JOptionPane.showMessageDialog(frame, "Libro eliminado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void toggleFavorito() {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Seleccione un libro.");
                return;
            }

            int id = Integer.parseInt(txtId.getText().trim());
            libroService.marcarDesmarcarFavorito(id);

            cargarTabla();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new frmLibros();
    }
}
