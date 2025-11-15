package SERVICIO;

import DB.Conexion;
import MODELO.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriaService {
    
    public int obtenerIdPorNombre(String nombre) throws Exception {
        for (Categoria c : listarTodos()) {
            if (c.getNombre().equals(nombre)) return c.getId();
        }
        return -1; // Retorna -1 si no se encuentra
    }

    public void guardarNuevo(String nombre) throws Exception {
        try (Connection cn = Conexion.getConnection()) {
            String sql = "INSERT INTO categorias(nombre) VALUES(?)";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.executeUpdate();
            }
        }
    }

    public void actualizarCategoria(int id, String nombre) throws Exception {
        try (Connection cn = Conexion.getConnection()) {
            String sql = "UPDATE categorias SET nombre = ? WHERE id = ?";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        }
    }

    public void eliminarCategoria(int id) throws Exception {
        try (Connection cn = Conexion.getConnection()) {
            String sql = "DELETE FROM categorias WHERE id = ?";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }

    public List<Categoria> listarTodos() throws Exception {
        List<Categoria> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConnection()) {
            String sql = "SELECT * FROM categorias";
            try (PreparedStatement ps = cn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Categoria c = new Categoria();
                    c.setId(rs.getInt("id"));
                    c.setNombre(rs.getString("nombre"));
                    lista.add(c);
                }
            }
        }
        return lista;
    }
}
