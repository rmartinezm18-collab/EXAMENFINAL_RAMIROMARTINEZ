package java_mysql;

import javax.swing.*;
import java.awt.*;

public class frmMenu extends JFrame {

    private Image backgroundImage;

    public frmMenu() {
        setTitle("Menú Principal");
        setSize(800, 600); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Cargar imagen de fondo con protección
        try {
            backgroundImage = new ImageIcon(getClass().getResource("../recursos/fondo_menu.jpg")).getImage();
        } catch (Exception e) {
            backgroundImage = null;
            System.out.println("⚠ No se encontró la imagen de fondo.");
        }

        setContentPane(new PanelFondo());
        initComponents();
    }

    private void initComponents() {
        JMenuBar menuBar = new JMenuBar();

        // Sesión
        JMenu menuArchivo = new JMenu("Sesión");
        JMenuItem salir = new JMenuItem("Cerrar Sesión");
        salir.addActionListener(e -> {
            dispose();
            new frmLogin().setVisible(true);
        });
        menuArchivo.add(salir);

        // CRUDs
        JMenu menuCRUD = new JMenu("CRUDs");
        JMenuItem alumnos = new JMenuItem("Alumnos");
        alumnos.addActionListener(e -> abrirAlumnos());
        JMenuItem autores = new JMenuItem("Autores");
        autores.addActionListener(e -> abrirAutores());
        JMenuItem categorias = new JMenuItem("Categorías");
        categorias.addActionListener(e -> abrirCategorias());
        JMenuItem libros = new JMenuItem("Libros");
        libros.addActionListener(e -> abrirLibros());

        // NUEVO: Mis Libros Destacados
        JMenuItem favoritos = new JMenuItem("Mis Libros Destacados");
        favoritos.addActionListener(e -> abrirFavoritos());

        menuCRUD.add(alumnos);
        menuCRUD.add(autores);
        menuCRUD.add(categorias);
        menuCRUD.add(libros);
        menuCRUD.add(favoritos); // agregado

        // Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem acercaDe = new JMenuItem("Acerca de");
        acercaDe.addActionListener(e -> new frmAcercaDe().setVisible(true));
        menuAyuda.add(acercaDe);

        menuBar.add(menuArchivo);
        menuBar.add(menuCRUD);
        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);
    }

    private void abrirAlumnos() { new frmAlumnos().setVisible(true); }
    private void abrirAutores() { new frmAutores(); }
    private void abrirCategorias() { new frmCategorias().setVisible(true); }
    private void abrirLibros() { new frmLibros(); }
    private void abrirFavoritos() { new frmFavoritos(); } // NUEVO

    class PanelFondo extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("Bienvenido a Proyecto Final Programación II", 40, 100);
        }
    }
}
