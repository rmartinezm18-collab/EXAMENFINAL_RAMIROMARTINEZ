package SERVICIO;

import DB.Conexion;
import MODELO.AcercaDe;
import java.sql.*;

public class AcercaDeService {

    public AcercaDe obtenerInfo() throws Exception {
        String sql = "SELECT * FROM acerca_de LIMIT 1";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                AcercaDe a = new AcercaDe();
                a.setId(rs.getInt("id"));
                a.setCarne(rs.getString("carne"));
                a.setNombre(rs.getString("nombre"));
                a.setNumeroCarne(rs.getString("numero_carne"));
                a.setFoto(rs.getBytes("foto"));
                a.setProyecto(rs.getString("proyecto"));
                a.setVersion(rs.getString("version"));
                a.setFecha(rs.getString("fecha"));
                return a;
            }
        }

        throw new Exception("No existe el registro en acerca_de");
    }

    public void actualizar(AcercaDe a) throws Exception {
        String sql = "UPDATE acerca_de SET carne=?, nombre=?, numero_carne=?, foto=?, proyecto=?, version=?, fecha=? WHERE id=?";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, a.getCarne());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getNumeroCarne());
            ps.setBytes(4, a.getFoto());
            ps.setString(5, a.getProyecto());
            ps.setString(6, a.getVersion());
            ps.setString(7, a.getFecha());
            ps.setInt(8, a.getId());

            ps.executeUpdate();
        }
    }
}
