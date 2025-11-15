package java_mysql;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;

/**
 * Login editable para PROYECTO_FINAL_FERNANDO
 */
public class frmLogin extends JFrame {

    private JLabel lblUsuario;
    private JLabel lblPassword;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JButton btnSalir;

    public frmLogin() {
        setTitle("Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        lblUsuario = new JLabel("USUARIO:");
        lblPassword = new JLabel("CONTRASEÑA:");
        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();
        btnIngresar = new JButton("INGRESAR");
        btnSalir = new JButton("SALIR");

        setLayout(null);

        lblUsuario.setBounds(30, 30, 100, 25);
        txtUsuario.setBounds(150, 30, 180, 25);
        lblPassword.setBounds(30, 70, 100, 25);
        txtPassword.setBounds(150, 70, 180, 25);
        btnIngresar.setBounds(50, 130, 120, 30);
        btnSalir.setBounds(200, 130, 120, 30);

        add(lblUsuario);
        add(txtUsuario);
        add(lblPassword);
        add(txtPassword);
        add(btnIngresar);
        add(btnSalir);

        // Eventos
        btnIngresar.addActionListener(e -> login());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void login() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese usuario y contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection cn = DB.Conexion.getConnection()) {
            String sql = "SELECT password_hash, rol, estado FROM usuarios WHERE username = ?";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, usuario);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String passwordHash = rs.getString("password_hash");

                        if (sha256(clave).equals(passwordHash)) {
                            JOptionPane.showMessageDialog(this, "Bienvenido " + usuario);

                            // Abrir menú principal
                            frmMenu menu = new frmMenu(); // Este JFrame debes crearlo
                            menu.setVisible(true);

                            // Cerrar login
                            this.dispose();
                        } else {
                            JOptionPane.showMessageDialog(this, "Contraseña incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Usuario no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al conectar con la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String sha256(String base) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(base.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new frmLogin().setVisible(true));
    }
}
