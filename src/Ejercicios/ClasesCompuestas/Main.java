package Ejercicios.ClasesCompuestas;

public class Main {
    public static void main(String[] args) {


    Camara camara = new Camara("Samsung", "4x", "40MPX");
    Pantalla pantalla = new Pantalla("Sony", "1080p", "4.5in");
    Precio precio = new Precio("10,0000", "543.50", "3,873.49"); // Modificar a dejarlos fijos
    Existencias existencias = new Existencias("Gdl", "12"); // Modificar a dejarlos fijos

    Celular galaxy = new Celular(camara, pantalla, precio, existencias);
    
    System.out.println(pantalla.getFabricante());

    System.out.println("El fabricante de la pantalla de los galaxy de este año es: " + galaxy.getPantalla().getFabricante());






    }

}
