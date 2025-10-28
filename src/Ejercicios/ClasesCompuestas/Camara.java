package Ejercicios.ClasesCompuestas;

public class Camara {

    private String fabricante;
    private String zoom;
    private String resolucion;

    public Camara(String fabricante, String zoom, String resolucion) {
        this.fabricante = fabricante;
        this.zoom = zoom;
        this.resolucion = resolucion;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getZoom() {
        return zoom;
    }

    public void setZoom(String zoom) {
        this.zoom = zoom;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }




}
