package MODELO;

public class Libro {
    private int id;
    private String titulo;
    private int autorId;
    private int categoriaId;
    private boolean favorito; // <-- nuevo

    public Libro() { }

    public Libro(int id, String titulo, int autorId, int categoriaId, boolean favorito) {
        this.id = id;
        this.titulo = titulo;
        this.autorId = autorId;
        this.categoriaId = categoriaId;
        this.favorito = favorito;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAutorId() { return autorId; }
    public void setAutorId(int autorId) { this.autorId = autorId; }

    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    public boolean isFavorito() { return favorito; } // <-- getter
    public void setFavorito(boolean favorito) { this.favorito = favorito; } // <-- setter
}
