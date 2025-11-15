package SERVICIO;

import DB.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servicio para manejar la lógica de login de usuarios.
 */
public class UsuarioService {

    /**
     * Valida si el usuario y contraseña existen en la base de datos.
     * @param username El nombre de usuario
     * @param password La contraseña (en texto plano; luego se recomienda hash)
     * @return true si el usuario es válido, false si no
     * @throws Exception si ocurre un error de base de datos
     */
    public boolean validarLogin(String username, String password) throws Exception {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE username = ? AND password_hash = ?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password); // si más adelante usas hash, aquí debes convertir la contraseña

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int count = rs.getInt(1);
                    return count > 0; // si hay 1 o más coincidencias, login válido
                }
            }
        }
        return false;
    }
}
