package SERVICIO;

import MODELO.Libro;
import DB.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroService {

    // Guardar un nuevo libro
    public void guardarNuevo(String titulo, int autorId, int categoriaId) throws Exception {
        String sql = "INSERT INTO libros(titulo, autor_id, categoria_id, favorito) VALUES (?, ?, ?, false)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setInt(2, autorId);
            ps.setInt(3, categoriaId);
            ps.executeUpdate();
        }
    }

    // Actualizar libro existente
    public void actualizarLibro(int id, String titulo, int autorId, int categoriaId) throws Exception {
        String sql = "UPDATE libros SET titulo = ?, autor_id = ?, categoria_id = ? WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setInt(2, autorId);
            ps.setInt(3, categoriaId);
            ps.setInt(4, id);
            ps.executeUpdate();
        }
    }

    // Eliminar libro
    public void eliminarLibro(int id) throws Exception {
        String sql = "DELETE FROM libros WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Listar todos los libros
    public List<Libro> listarTodos() throws Exception {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Libro l = new Libro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutorId(rs.getInt("autor_id"));
                l.setCategoriaId(rs.getInt("categoria_id"));
                l.setFavorito(rs.getBoolean("favorito")); // <-- agregar
                libros.add(l);
            }
        }
        return libros;
    }

    // Obtener nombre del autor
    public String getNombreAutor(int autorId) throws Exception {
        String sql = "SELECT nombre FROM autores WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, autorId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("nombre");
            }
        }
        return "";
    }

    // Obtener nombre de la categoría
    public String getNombreCategoria(int categoriaId) throws Exception {
        String sql = "SELECT nombre FROM categorias WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("nombre");
            }
        }
        return "";
    }

    // Marcar o desmarcar libro como favorito
    public void marcarDesmarcarFavorito(int id) throws Exception {
        // Obtener estado actual
        boolean actualFavorito = false;
        String sqlSelect = "SELECT favorito FROM libros WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sqlSelect)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    actualFavorito = rs.getBoolean("favorito");
                }
            }
        }

        // Cambiar estado al contrario
        String sqlUpdate = "UPDATE libros SET favorito = ? WHERE id = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sqlUpdate)) {
            ps.setBoolean(1, !actualFavorito);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    // Listar solo los libros favoritos
    public List<Libro> listarFavoritos() throws Exception {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE favorito = true";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Libro l = new Libro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutorId(rs.getInt("autor_id"));
                l.setCategoriaId(rs.getInt("categoria_id"));
                l.setFavorito(rs.getBoolean("favorito"));
                libros.add(l);
            }
        }
        return libros;
    }
}
