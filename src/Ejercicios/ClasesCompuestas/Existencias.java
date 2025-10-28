package Ejercicios.ClasesCompuestas;

public class Existencias {

    private String sucursal;
    private String cantidad;

    public Existencias(String sucursal, String cantidad) {
        this.sucursal = sucursal;
        this.cantidad = cantidad;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

}
