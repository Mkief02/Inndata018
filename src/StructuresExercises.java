import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Stream;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;


public class StructuresExercises {
    //Metodo estatico o funcion
    static double suma(double num1, double num2){
        return num1+num2;
    }
    static double resta(double num1, double num2){
        return num1-num2;
    }
    static double mult(double num1, double num2){
        return num1*num2;
    }
    static double div(double num1, double num2){
        return num1/num2;
    }
    /* Metodo
    public double sumar(double n1, double n2){
        return n1+n2;
    }
    */
    public static void main(String[] args) {
        // 1. Crea un array con cinco valores e imprime su longitud.
        String[] arrayString = new String[2];
        System.out.println(arrayString.length);
        var array = new int[5];
        System.out.println("La longitud del arreglo creado es de: " + array.length);
        // 2. Modifica uno de los valores del array e imprime el valor del índice antes y después de modificarlo.
        System.out.println(array[0]);
        array[0] = 8;
        System.out.println(array[0]);
        // Para inicializar el array al declararlo:
        String[] arrayS = {"nombre", "edad", "altura", "peso"};
        System.out.println(arrayS.length);
        // 3. Crea un ArrayList vacío.
        ArrayList<String> hollow = new ArrayList<>();
        /*
         * Otra forma:
         * var hollowNumbers = new ArrayList<Integer>();
         */
        // 4. Añade cuatro valores al ArrayList y elimina uno a continucación.
        hollow.add("Lio");
        hollow.add("Res");
        hollow.add("Nis");
        hollow.add("Tao");
        hollow.remove(0);
        System.out.println(hollow.size());
        System.out.println(hollow);
        hollow.set(0, "Phi");
        System.out.println(hollow.get(0));
        if (hollow.contains("Tao")){
            System.out.println("Sí contiene un Tao");
        } else {
            System.out.println("No contiene un Tao");
        };
        /*
         * Eliminar todos los elementos del ArrayList
         * hollow.clear();
         */
        // 5. Crea un HashSet con dos valores diferentes.
        var hashSetValores = new HashSet<String>();
        hashSetValores.add("Car");
        hashSetValores.add("Rem");

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.
        hashSetValores.add("Car");
        hashSetValores.add("Ter");
        // 7. Elimina uno de los elementos del HashSet.
        hashSetValores.remove("Ter");
        System.out.println(hashSetValores);
        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de teléfono. Añade tres contactos.
        // 9. Modifica uno de los contactos y elimina otro.
        // 10. Dado un Array, transfórmalo en un ArrayList, a continucación en un HashSet y finalmente en un HashMap con clave y valor iguales.
        System.out.println("------------------------ Ejercicio -------------------------------------");
        var num1 = 1+3*5;
        var num2 = (6/3)*5+(6/3);
        var num3 = ((5+6)*7-3)+5;
        var num4 = (Math.pow((3+2), 2)+10/2)/6;
        var num5 = 6.0*5/9+6;
        int num6 = (5+3)-3*(9-8)*4;
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num4);
        System.out.println(num5);
        System.out.println(num6);




        /* 
        System.out.println("------------------Ejercicio Masa Corporal -------------------------------");
        var scan = new Scanner(System.in);
        String nombre;
        double peso, estatura, imc;
        System.out.println("Ingresa tu nombre: ");
        nombre = scan.nextLine();
        System.out.println("Ingresa tu peso en kg: ");
        peso = scan.nextDouble();
        System.out.println("Ingresa tu estatura en m (separando con una \",\" los decimales): ");
        estatura = scan.nextDouble();
        scan.close();
        imc = (peso/Math.pow(estatura, 2));
        System.out.println("Estimado " + nombre + ", tu índice de masa corporal es: " + imc);
        */

        /* 
        System.out.println("------------------Ejercicio Ecuación General -------------------------------");
        var scan = new Scanner(System.in);
        int a, b, c;
        System.out.println("Ingresa el valor del coeficiente \"a\": ");
        a = scan.nextInt();
        System.out.println("Ingresa el valor del coeficiente \"b\": ");
        b = scan.nextInt();
        System.out.println("Ingresa el valor del coeficiente \"c\": ");
        c = scan.nextInt();

        double x1 = (-b-Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);
        double x2 = (-b+Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);

        System.out.println("Para los siguientes valores de los coeficientes de a, b y c, respectivamente: \n" + a + "\n" + b + "\n" + c + "\n" + "Utilizando la fórmula general para ecuaciones de segundo grado. \n" + "El valor de x1 es: " + x1 + "\n" + "El valor de x2 es: " + x2 );
        */

        /* 
        System.out.println("------------------Ejercicio Clasificación de ingreso -------------------------------");
        String nombre;
        int estatura, salario;
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingresa tu nombre: ");
        nombre = scan.nextLine();
        System.out.println("Ingresa tu estatura en cm: ");
        estatura = scan.nextInt();
        System.out.println("Ingresa tus ingresos mensuales: ");
        salario = scan.nextInt();
        scan.close();

        if (estatura < 162){
            if (salario <= 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " e ingresos mensuales de " + salario + " se consideran \"Bajos\".");
            } else if (salario < 20000 & salario > 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Baja\" y tus ingresos mensuales de " + salario + " se consideran \"Promedio\".");
            } else if (salario >= 20000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Baja\" y tus ingresos mensuales de " + salario + " se consideran \"Altos\".");
            }
        } 
        if (estatura >= 162 & estatura <= 172){
            if (salario <= 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Promedio\" y tus ingresos mensuales de " + salario + " se consideran \"Bajos\".");
            } else if (salario < 20000 & salario > 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " e ingresos mensuales de " + salario + " se consideran \"Promedio\".");
            } else if (salario >= 20000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Promedio\" y tus ingresos mensuales de " + salario + " se consideran \"Altos\".");
            } 
        } 
        if (estatura > 172){
            if (salario <= 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Alta\" y tus ingresos mensuales de " + salario + " se consideran \"Bajos\".");
            } else if (salario < 20000 & salario > 8000){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " se considera \"Alta\" y tus ingresos mensuales de " + salario + " se consideran \"Promedio\".");
            } else if (salario >= 20000 ){
                System.out.println("Estimado/a " + nombre + " tu estatura de " + estatura + " e ingresos mensuales de " + salario + " se consideran \"Altos\".");
            }
        }  

        */
        /* 
        System.out.println("------------------Ejercicio Número Par -------------------------------");
        Scanner s = new Scanner(System.in);
        int n = 1;
        while(n != 0){
            System.out.println("Ingresa un número entero o 0 para salir: ");
            n = s.nextInt();
            System.out.println((n == 0) ? "Fin del programa." : (n % 2 == 0) ? "Tu número es par." : "Tu número es impar.");
        }
        */

        /* 
        System.out.println("------------------Ejercicio Vocales -------------------------------");
        String p;
        String vocales = "aeiouAEIOUáéíóúÁÉÍÓÚ";
        // Está mal REVISAR
        // String resultado = new String[10];
        var s = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("Ingresa tu palabra: ");
        p = s.nextLine();


         
        System.out.print("Vocales encontradas: ");
        for (int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);
            if (vocales.indexOf(c) != -1) {
                System.out.print(c);
            }
        }
        s.close();

        */
        
        /*
        System.out.print("Vocales encontradas: ");
        for (char c : p.toCharArray()) {
            if (vocales.indexOf(c) != -1) {
                System.out.print(c);
            }
        }
        s.close();


        */

        /*
        System.out.println("------------------------------- Ejercicio calculadora --------------------------");

        Scanner entrada= new Scanner(System.in);
        System.out.println("""
                1. Suma
                2. Resta
                3. Multiplicación
                4. Division
                5. Salir
                """);
        int opcion;

            System.out.println("¿Que opción deseas? Ingresa 5 para salir");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    //llamando a la funcion
                    System.out.println("Ingresa el primer número a sumar: ");
                    double num = entrada.nextDouble();
                    System.out.println("Ingresa el segundo número a sumar: ");
                    double num0 = entrada.nextDouble();

                    System.out.println("La suma de tus números es: " + num + " + " + num0 + " = " + suma(num, num0));

                    // Utilizando el metodo

                    // Calculadora micalculadora= new Calculadora();
                    // System.out.println(micalculadora.sumar(80,90));
                    
                    break;
                    
                case 2:
                    System.out.println("Ingresa el primer número a restar: ");
                    double n = entrada.nextDouble();
                    System.out.println("Ingresa el segundo número a restar: ");
                    double n0 = entrada.nextDouble();

                    System.out.println("La resta de tus números es: " + n + " - " + n0 + " = " + resta(n, n0));
                    break;
                case 3:
                    System.out.println("Ingresa el primer número a multiplicar: ");
                    double nM = entrada.nextDouble();
                    System.out.println("Ingresa el segundo número a multiplicar: ");
                    double nM0 = entrada.nextDouble();

                    System.out.println("La multiplicación de tus números es: " + nM + " x " + nM0 + " = " + mult(nM, nM0));
                    break;
                case 4:
                    System.out.println("Ingresa el dividendo: ");
                    double nD = entrada.nextDouble();
                    System.out.println("Ingresa el divisor: ");
                    double nD0 = entrada.nextDouble();

                    System.out.println("La división de tus números es: " + nD + " / " + nD0 + " = " + div(nD, nD0));
                    break;
                case 5:
                    System.out.println("Fin del programa.Hasta luego");
                    break;
                default:
                    System.out.println("Esa no es una opción");
                    break;

            }
            entrada.close();
        */



        /*
        System.out.println("------------------------------- Ejercicio Calcular valores --------------------------");
        List<Integer> numeros = new ArrayList<>();
        Scanner s = new Scanner(System.in);
        int suma = 0;
        int max, min;
        double promedio;

        System.out.println("Ingresa la serie de números enteros que requieras. Ingresa cero cuando termines: ");
        
        while(!numeros.contains(0)){
            System.out.println("Ingresa el siguiente número. Ingresa cero cuando termines: ");
            int num = s.nextInt();
            numeros.add(num);
        }
        numeros.remove(numeros.size() - 1);
        s.close();

        for(int n:numeros){
            suma += n;
        }
        promedio = suma/numeros.size();

        max = Collections.max(numeros);
        min = Collections.min(numeros);
        




        System.out.println("La suma de tus números es: " + suma);
        System.out.println("El promedio de tus números es: " + promedio);
        System.out.println("El valor mínimo ingresado es: " + min);
        System.out.println("El valor máximo ingresado es: " + max);

        */








        /* 

        System.out.println("------------------------------- Ejercicio Calcular valores --------------------------");
        Set<String> jugadores = new HashSet<>(); 
        jugadores.add("Pau Cubarsí");
        jugadores.add("Ronald Araujo");
        jugadores.add("Andreas Christensen");
        jugadores.add("Frenkie de Jong");
        jugadores.add("Gavi");
        jugadores.add("Pedri");
        jugadores.add("Ferran Torres");
        jugadores.add("Lamine Yamal");
        jugadores.add("Raphinhas");
        jugadores.add("Messi");
        jugadores.add("Neymar Jr.");

        for (String j: jugadores){
            System.out.println(j);
        }
        if (jugadores.contains("Neymar Jr.")){
            System.out.println("El jugador Neymar se encuentra en la plantilla.");
        }
        
        
        */

        /*
        System.out.println("------------------------------- Ejercicio Banco con LinkedList --------------------------");

        Queue<Integer> usuario = new LinkedList<>();
        Scanner s = new Scanner(System.in);
        String respuesta = "S";



        usuario.add(542545);
        usuario.add(552587);
        usuario.add(547124);



        while (!respuesta.equals("N")){  
            System.out.println("Ingrese su número de cuenta para generar un turno.");
            usuario.add(s.nextInt());
            s.nextLine();
            System.out.println("¿Desea ingresar otro número de cuenta? S/N");
            respuesta = s.nextLine();
        }

        while (!usuario.isEmpty()){
            System.out.println("Atender al usuario: " + usuario.peek());
            usuario.remove();
        }


        s.close();

        */

        /*

        System.out.println("------------------------------- Ejercicio HashMap --------------------------");


        Scanner s = new Scanner(System.in);
        Map<String, String> datos = new HashMap<>();

        System.out.println("Ingresa tu nombre: ");
        datos.put("Nombre", s.nextLine());
        System.out.println("Ingresa tu edad: ");
        datos.put("Edad", s.nextLine());
        System.out.println("Ingresa tu sexo: ");
        datos.put("Sexo", s.nextLine());
        System.out.println("Ingresa tu correo electrónico: ");
        datos.put("Correo electrónico", s.nextLine());
        s.close();
        System.out.println("Nombre: " + datos.get("Nombre") + "\n" + "Edad: " + datos.get("Edad") + "\n" + "Sexo: " + datos.get("Sexo") + "\n" + "Correo electrónico: " + datos.get("Correo electrónico"));
        
        */

        List<String> nombres = new ArrayList<>();
        Scanner s = new Scanner(System.in);
        String respuesta = "S";
        String letra;


        
        while (!respuesta.equals("0")){
            
            System.err.println("Ingresa la lista de nombres que deseas crear. Ingresa cero cuando termines: ");
            respuesta = s.nextLine();
            nombres.add(respuesta);
        }
        


        nombres.remove(nombres.size()-1);
        
        List<String> listaOrdenada = nombres.stream().sorted().toList();
        List<String> listaMayus = listaOrdenada.stream().map(e -> e.toUpperCase()).toList();

        System.out.println("Introduce la letra con la que quieres filtrar la  lista: ");
        letra = s.nextLine().toUpperCase();
        s.close();

        List<String> listaFiltrada = listaMayus.stream().filter(e -> e.startsWith(letra)).toList();
        
        System.out.println("Los nombres en tu lista que empiezan con la letra \"" + letra +"\" son: " + listaFiltrada);


        int[] g = {1, 2, 3};
        var a = new int[] {1,2,58}; // Este es un arreglo unidimensional
        List b = new ArrayList<>(Arrays.asList(1,58,25)); 
        System.out.println(a[2]);
        System.out.println(b.get(2));

        











        






        }

        

        
        


        
        



    





    



        
    }
