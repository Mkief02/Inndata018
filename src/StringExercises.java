public class StringExercises {
    public static void main(String[] args) {
        // 1. Concatena dos cadenas de texto.
        var str1 = "Mi nombre es";
        var str2 = "Alfredo de la Cruz Jiménez.";
        System.out.println(str1 + " " + str2);

        // 2. Muestra la longitud de una cadena de texto.
        System.out.println("Longitud de Alfredo de la Cruz Jiménez.: " + str2.length());

        // 3. Muestra el primer y último caracter de un String.
        System.out.println("Primer y último caracter de Alfredo de la Cruz Jiménez.: " + str2.charAt(0) + ", " + str2.charAt(str2.length() - 1));

        // 4. Convierte a mayúsculas y minúsculas un String.
        System.out.println("Mayúsculas: " + str2.toUpperCase());
        System.out.println("Minúsculas: " + str2.toLowerCase());

        // 5. Comprueba si una cadena de texto contiene una palabra concreta.
        System.out.println("Comprobar si en el nombre de Alfredo se encuentra la Cruz: " + str2.contains("Cruz"));

        // 6. Formatea un String con un entero.
        var nombre = "Alfredo";
        var edad = 35;
        System.out.println(String.format("Soy %s de la cruz Jiménez y tengo %d años", nombre, edad) );

        // 7. Elimina los espacios en blanco al principio y al final de un String.
        var str3 = "    No tengo el más mínimo cuidado por dejar espacios    en   blanco              .                      ";
        System.out.println(str3.trim());

        // 8. Sustituye todos los espacios en blanco de un String por un guión (-).
        System.out.println(str3.replace(" ", "-"));

        // 9. Comprueba si dos Strings son iguales.
        System.out.println("Comprobación de si el String de Alfredo es igual al de la persona que no tiene el más mínimo cuidado por los espacios: " + str2.equals(str3));

        // 10. Comprueba si dos Strings tienen la misma longitud.
        System.out.println("Comprobación de si el String de Alfredo tiene la misma longitud al de la persona que no tiene el más mínimo cuidado por los espacios: " + (str2.length() == str3.length()));
    }
    
}
