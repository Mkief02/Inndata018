package POO;

public class Principal {
    public static void main(String[] args) {

        /* 
        //Instanciar una clase o crear un objeto
        Perro miPerro=new Perro("Polvoron",3,"blanco","mestizo");
        System.out.println(miPerro.getNombre());
        miPerro.comer();

        Gato miGatoVacío = new Gato();
        Gato miGatoGordo = new Gato("PhatCat", 4, "naranjoso", "persa");

        String primerRegalo = miGatoVacío.recolectar();
        String segundoRegalo = miGatoGordo.recolectar();
        System.out.println("Regalo de Gato Vacío: " + primerRegalo + "\nRegalo de Gato Gordo: " + segundoRegalo);



        Jefe raul = new Jefe();
        raul.setNombre("Raúl");
        raul.setApellidos("Hernández Escobedo");
        raul.setEdad(35);
        raul.setDepartamento("Ventas");
        raul.setAsegurado(true);
        System.err.println("Nombre: " + raul.getNombre() + "--");
        System.err.println("Apellidos: " + raul.getApellidos() + "--");
        System.err.println("Edad: " + raul.getEdad() + "--");
        System.err.println("Departamento: " + raul.getDepartamento() + "--");

        */
        

        GenericClass<Juguete> cajaDeJuguetes = new GenericClass<>();
        Juguete juguete= new Juguete("ana", "muñeca");

        cajaDeJuguetes.addElement(juguete);
        cajaDeJuguetes.addElement(new Juguete("soldado","muñeco"));
        
        System.out.println(cajaDeJuguetes.getElements().stream().map(
                x-> "Nombre: "+x.getNombre() +" \n Tipo: "+ x.getTipo()
        ).toList());

        System.out.println(cajaDeJuguetes.getElements());



        
    }
}
