package java_mysql;

import MODELO.Libro;
import SERVICIO.LibroService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class frmFavoritos {

    private JFrame frame;
    private JTable tblFavoritos;
    private JButton btnQuitarFavorito;

    private LibroService libroService = new LibroService();
    private DefaultTableModel modelo;

    public frmFavoritos() {
        frame = new JFrame("Mis Libros Destacados");
        frame.setSize(700, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        configurarTabla();
        cargarTabla();

        frame.setVisible(true);
    }

    private void initComponents() {
        frame.setLayout(null);

        tblFavoritos = new JTable();
        JScrollPane scroll = new JScrollPane(tblFavoritos);
        scroll.setBounds(20, 20, 640, 350);
        frame.add(scroll);

        btnQuitarFavorito = new JButton("Quitar de Favoritos");
        btnQuitarFavorito.setBounds(20, 390, 200, 30);
        btnQuitarFavorito.addActionListener(e -> quitarFavorito());
        frame.add(btnQuitarFavorito);

        tblFavoritos.getSelectionModel().addListSelectionListener(event -> {
            btnQuitarFavorito.setEnabled(tblFavoritos.getSelectedRow() != -1);
        });
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Título", "Autor", "Categoría"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblFavoritos.setModel(modelo);
    }

    private void cargarTabla() {
        try {
            modelo.setRowCount(0);
            List<Libro> libros = libroService.listarFavoritos(); // solo favoritos
            for (Libro l : libros) {
                String autorNombre = libroService.getNombreAutor(l.getAutorId());
                String categoriaNombre = libroService.getNombreCategoria(l.getCategoriaId());
                modelo.addRow(new Object[]{
                        l.getId(),
                        l.getTitulo(),
                        autorNombre,
                        categoriaNombre
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void quitarFavorito() {
        int fila = tblFavoritos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(frame, "Seleccione un libro.");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);

        try {
            // Usamos el método existente para desmarcar favorito
            libroService.marcarDesmarcarFavorito(id);

            JOptionPane.showMessageDialog(frame, "Libro quitado de favoritos.");
            cargarTabla();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new frmFavoritos();
    }
}
