package Ejercicios.ClasesCompuestas;

public class Celular {

    private Camara camara;
    private Pantalla pantalla;
    private Precio precio;
    private Existencias existencias;


    public Celular(Camara camara, Pantalla pantalla, Precio precio, Existencias existencias) {
        this.camara = camara;
        this.pantalla = pantalla;
        this.precio = precio;
        this.existencias = existencias;
    }

    public Camara getCamara() {
        return camara;
    }


    public void setCamara(Camara camara) {
        this.camara = camara;
    }


    public Pantalla getPantalla() {
        return pantalla;
    }


    public void setPantalla(Pantalla pantalla) {
        this.pantalla = pantalla;
    }


    public Precio getPrecio() {
        return precio;
    }


    public void setPrecio(Precio precio) {
        this.precio = precio;
    }


    public Existencias getExistencias() {
        return existencias;
    }


    public void setExistencias(Existencias existencias) {
        this.existencias = existencias;
    }

    

    

    

}
