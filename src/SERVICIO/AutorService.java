package SERVICIO;

import DB.Conexion;
import MODELO.Autor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorService {
    
    public int obtenerIdPorNombre(String nombre) throws Exception {
        for (Autor a : listarTodos()) {
            if (a.getNombre().equals(nombre)) return a.getId();
        }
        return -1; // Retorna -1 si no se encuentra
    }

    // Método para guardar un nuevo autor
    public void guardarNuevo(String nombre, String nacionalidad) throws Exception {
        String sql = "INSERT INTO autores(nombre, nacionalidad) VALUES(?, ?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, nacionalidad);
            ps.executeUpdate();
        }
    }

    // Método para actualizar un autor existente
    public void actualizarAutor(int id, String nombre, String nacionalidad) throws Exception {
        String sql = "UPDATE autores SET nombre = ?, nacionalidad = ? WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, nacionalidad);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    // Método para eliminar un autor por ID
    public void eliminarAutor(int id) throws Exception {
        String sql = "DELETE FROM autores WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Método para listar todos los autores
    public List<Autor> listarTodos() throws Exception {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Autor a = new Autor();
                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setNacionalidad(rs.getString("nacionalidad"));
                lista.add(a);
            }
        }
        return lista;
    }
}
