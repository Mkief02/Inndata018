package POO;

public class Trabajador extends Persona {

    private int horasTrabajadas;
    private String departamento;
    private boolean activo;

    public Trabajador (String nombre, String apellidos, int edad, boolean asegurado, int horasTrabajadas, String departamento, boolean activo){
        super(nombre, apellidos, edad, asegurado);
        this.horasTrabajadas = horasTrabajadas;
        this.departamento = departamento;
        this.activo = activo;
    }
    public Trabajador (){}
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }




}
