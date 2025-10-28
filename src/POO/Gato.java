package POO;

public class Gato {

    // Atributos

    private String nombre;
    private int edad;
    private String color;
    private String raza;


    // Constructor vacío
    public Gato (){};

    
    public Gato (String nombre, int edad, String color,String raza){
        this.nombre = nombre;
        this.edad = edad;
        this.color = color;
        this.raza = raza;
    }

    public String getNombre (){
        return this.nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getColor() {
        return color;
    }

    public String getRaza() {
        return raza;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    // Métodos

    public void maullar (){System.out.println("Miau!");}
    public void comer(){System.out.println("Grm!");}
    public void dormir(){System.out.println("ZZZ!");}
    public String recolectar(){
        System.out.println("Tu gatuno te ha traido un regalo!");
        String regalo = "¡Una cucaracha!";
        return regalo;
    }

    


}
