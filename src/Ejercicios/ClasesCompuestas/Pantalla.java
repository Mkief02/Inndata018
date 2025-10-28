package Ejercicios.ClasesCompuestas;

public class Pantalla {

    private String fabricante;
    private String definicion;
    private String tamaño;


    public Pantalla(String fabricante, String definicion, String tamaño) {
        this.fabricante = fabricante;
        this.definicion = definicion;
        this.tamaño = tamaño;
    }


    public String getFabricante() {
        return fabricante;
    }


    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }


    public String getDefinicion() {
        return definicion;
    }


    public void setDefinicion(String definicion) {
        this.definicion = definicion;
    }


    public String getTamaño() {
        return tamaño;
    }


    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }



}
