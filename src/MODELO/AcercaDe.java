package MODELO;

public class AcercaDe {
    private int id;
    private String carne;
    private String nombre;
    private String numeroCarne;
    private byte[] foto;
    private String proyecto;
    private String version;
    private String fecha;

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCarne() { return carne; }
    public void setCarne(String carne) { this.carne = carne; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNumeroCarne() { return numeroCarne; }
    public void setNumeroCarne(String numeroCarne) { this.numeroCarne = numeroCarne; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }

    public String getProyecto() { return proyecto; }
    public void setProyecto(String proyecto) { this.proyecto = proyecto; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
