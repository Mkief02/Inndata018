package POO;

public class Persona {

    private String nombre;
    private String apellidos;
    private int edad;
    private boolean asegurado;

    public Persona (String nombre, String apellidos, int edad, boolean asegurado){
        
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.asegurado = asegurado;
    }
    public Persona (){}

    public String getNombre (){
        return nombre;
    }

    public void setNombre (String nombre){
        this.nombre = nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public boolean asegurado() {
        return asegurado;
    }
    public void setAsegurado(boolean asegurado) {
        this.asegurado = asegurado;
    }




}
