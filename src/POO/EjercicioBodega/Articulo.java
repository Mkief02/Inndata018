package POO.EjercicioBodega;

public class Articulo {

    private String id;
    private String nombre;
    private String codigoDeBarras;
    private double precio;
    private int existencias;



    public Articulo(String id, String nombre, String codigoDeBarras, double precio, int existencias) {
        this.id = id;
        this.nombre = nombre;
        this.codigoDeBarras = codigoDeBarras;
        this.precio = precio;
        this.existencias = existencias;
        
    }

    public Articulo (){}


    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }
    public void setCodigoDeBarras(String codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getExistencias() {
        return existencias;
    }
    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }

    @Override
    public String toString() {
        return "Articulo [id=" + id 
        + ", nombre=" + nombre 
        + ", codigoDeBarras=" + codigoDeBarras 
        + ", precio=" + precio 
        + ", existencias=" + existencias + "]";
    }
    


}
