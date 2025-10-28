package POO;

public class Gerente extends Trabajador{

    private String proyectoActivo;
    private int empleadosSubordinados;
    
    public Gerente(String nombre, String apellidos, int edad, boolean asegurado, int horasTrabajadas,
        String departamento, boolean activo, String proyectoActivo, int empleadosSubordinados) {
        super(nombre, apellidos, edad, asegurado, horasTrabajadas, departamento, activo);
        this.proyectoActivo = proyectoActivo;
        this.empleadosSubordinados = empleadosSubordinados;
    }
    public Gerente (){}

    public String getProyectoActivo() {
        return proyectoActivo;
    }

    public void setProyectoActivo(String proyectoActivo) {
        this.proyectoActivo = proyectoActivo;
    }

    public int getEmpleadosSubordinados() {
        return empleadosSubordinados;
    }

    public void setEmpleadosSubordinados(int empleadosSubordinados) {
        this.empleadosSubordinados = empleadosSubordinados;
    }



}
