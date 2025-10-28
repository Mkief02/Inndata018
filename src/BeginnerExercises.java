class BeginnerExercises {
    public static void main(String[] args) {
        // 1. Declara una variable de tipo String y asígnale tu nombre.
        String nombre = "Kerry Copito";
        System.out.println("nombre: " + nombre);
        // 2. Crea una variable de tipo int y asígnale tu edad.
        int edad = 87;
        System.out.println("edad: " + edad);
        // 3. Crea una variable double con tu altura el metros.
        double altura = 1.75;
        System.out.println("estatura: " + altura);
        // 4. Declara una variable de tipo boolean que indique si te gusta programar.
        boolean likeProgramming = true;
        // 5. Declara una constante con tu email.
        final String email = "asgr@hotmail.colm";
        System.out.println("email: " + email);
        // 6. Crea una variable de tipo char y guárdale tu inicial.
        char inicial = 'K';
        // 7. Declara una variable de tipo String con tu localidad , y a continuación, cámbiale su valor y vuelve a imprimirla.
        String localidad = "Boston";
        System.out.println("Localidad1: " + localidad);
        localidad = "London";
        System.out.println("Localidad2: " + localidad);
        // 8. Crea una variable int llamada "a", otra "b", e imprime la suma de ambas.
        int a = 7;
        int b = 7;
        System.out.println("suma de variables a + b: " + (a+b));
        // 9. Imprime el tipo de dos variables creadas anteriormente.
        System.out.println(localidad.getClass().getSimpleName());
        System.out.println(email.getClass().getSimpleName());
        // 10. Intenta declarar una variable sin inicializarla y luego asígnale un valor antes de imprimirla.
        /* var variableSinInicializar;   ERROR. NO SE PUEDE DECLARAR UNA VARIABLE CON VAR SIN INICIALIZARLA.
        variableSinInicializar = 17;
        System.out.println(variableSinInicializar);
        */


        
    }
}