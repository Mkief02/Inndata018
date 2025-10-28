package POO;

public class Jefe extends Gerente {

    private String estrategia;
    private double capital;

    
    public Jefe(){}
    
    public Jefe(String nombre, String apellidos, int edad, boolean asegurado, int horasTrabajadas, String departamento,
            boolean activo, String proyectoActivo, int empleadosSubordinados, String estrategia, double capital) {
        super(nombre, apellidos, edad, asegurado, horasTrabajadas, departamento, activo, proyectoActivo,
                empleadosSubordinados);
        this.estrategia = estrategia;
        this.capital = capital;
    }


    public String getEstrategia() {
        return estrategia;
    }
    public void setEstrategia(String estrategia) {
        this.estrategia = estrategia;
    }
    public double getCapital() {
        return capital;
    }
    public void setCapital(double capital) {
        this.capital = capital;
    }
    





}
