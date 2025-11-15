package java_mysql;

import MODELO.AcercaDe;
import SERVICIO.AcercaDeService;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;

public class frmAcercaDe extends JFrame {

    private JTextField txtCarne, txtNombre, txtNumeroCarne, txtProyecto, txtVersion, txtFecha;
    private JLabel lblFoto;
    private JButton btnCargarFoto, btnGuardar;

    private byte[] imagenBytes = null;

    private AcercaDeService service = new AcercaDeService();
    private AcercaDe data;

    public frmAcercaDe() {
        setTitle("Acerca de");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        setLayout(null);

        JLabel lbl1 = new JLabel("Carné:");
        lbl1.setBounds(20, 20, 120, 25);
        add(lbl1);

        txtCarne = new JTextField();
        txtCarne.setBounds(150, 20, 200, 25);
        add(txtCarne);

        JLabel lbl2 = new JLabel("Nombre:");
        lbl2.setBounds(20, 60, 120, 25);
        add(lbl2);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 60, 200, 25);
        add(txtNombre);

        JLabel lbl3 = new JLabel("Número de Carné:");
        lbl3.setBounds(20, 100, 120, 25);
        add(lbl3);

        txtNumeroCarne = new JTextField();
        txtNumeroCarne.setBounds(150, 100, 200, 25);
        add(txtNumeroCarne);

        JLabel lbl4 = new JLabel("Proyecto:");
        lbl4.setBounds(20, 140, 120, 25);
        add(lbl4);

        txtProyecto = new JTextField();
        txtProyecto.setBounds(150, 140, 200, 25);
        add(txtProyecto);

        JLabel lbl5 = new JLabel("Versión:");
        lbl5.setBounds(20, 180, 120, 25);
        add(lbl5);

        txtVersion = new JTextField();
        txtVersion.setBounds(150, 180, 200, 25);
        add(txtVersion);

        JLabel lbl6 = new JLabel("Fecha:");
        lbl6.setBounds(20, 220, 120, 25);
        add(lbl6);

        txtFecha = new JTextField();
        txtFecha.setBounds(150, 220, 200, 25);
        add(txtFecha);

        // Foto
        lblFoto = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblFoto.setBounds(150, 260, 150, 150);
        lblFoto.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(lblFoto);

        btnCargarFoto = new JButton("Cargar Foto");
        btnCargarFoto.setBounds(150, 420, 150, 30);
        btnCargarFoto.addActionListener(e -> cargarFoto());
        add(btnCargarFoto);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150, 470, 150, 30);
        btnGuardar.addActionListener(e -> guardar());
        add(btnGuardar);
    }

    private void cargarDatos() {
        try {
            data = service.obtenerInfo();

            txtCarne.setText(data.getCarne());
            txtNombre.setText(data.getNombre());
            txtNumeroCarne.setText(data.getNumeroCarne());
            txtProyecto.setText(data.getProyecto());
            txtVersion.setText(data.getVersion());
            txtFecha.setText(data.getFecha());

            if (data.getFoto() != null) {
                imagenBytes = data.getFoto();
                mostrarImagen(imagenBytes);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando datos: " + ex.getMessage());
        }
    }

    private void cargarFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar imagen");

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File imgFile = chooser.getSelectedFile();
                imagenBytes = Files.readAllBytes(imgFile.toPath());
                mostrarImagen(imagenBytes);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error cargando imagen");
            }
        }
    }

    private void mostrarImagen(byte[] bytes) {
        ImageIcon icon = new ImageIcon(bytes);
        Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        lblFoto.setIcon(new ImageIcon(img));
        lblFoto.setText("");
    }

    private void guardar() {
        try {
            data.setCarne(txtCarne.getText());
            data.setNombre(txtNombre.getText());
            data.setNumeroCarne(txtNumeroCarne.getText());
            data.setProyecto(txtProyecto.getText());
            data.setVersion(txtVersion.getText());
            data.setFecha(txtFecha.getText());
            data.setFoto(imagenBytes);

            service.actualizar(data);

            JOptionPane.showMessageDialog(this, "Datos actualizados correctamente");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new frmAcercaDe().setVisible(true);
    }
}
