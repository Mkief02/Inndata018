public class ConditionalsExercises {
    public static void main(String[] args) {
        // 1. Establece la edad de un usuario y muestra si puede votar (mayor o igual a 18).
        var edad = 14;
        if (edad >= 18){
            System.out.println("Puedes votar");
        } else{
            System.out.println("No puedes votar");
        };
        // 2. Declara dos números y muestra cuál es mayor o si son iguales.
        var num1 = 4;
        var num2 = 4;
        if (num1 < num2){
            System.out.println("El segundo valor es mayor.");
        } else if (num1 > num2) {
            System.out.println("El primer valor es mayor.");
        } else {
            System.out.println("Ambos valores son iguales.");
        };
        // 3. Dado un número, verifica si es positivo, negativo o cero.
        var num0 = 0;
        if (num0 > 0){
            System.out.println("El número es positivo.");
        } else if (num0 < 0) {
            System.out.println("El número es negativo.");
        } else {
            System.out.println("El número es cero.");
        }
        // 4. Crea un programa que diga si un número es par o impar.
        var numeroParImpar = 5;
        if (numeroParImpar % 2 == 0){
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }
        // 5. Verifica si un número está en el rango de 1 a 100.
        int numCeroACien = 25;
        if (numCeroACien > 0 & numCeroACien < 101){
            System.out.println("El número está en el rango de uno a cien.");
        } else {
            System.out.println("El número no está en el rango de uno a cien.");
        }
        // 6. Declara una variable con el día de la semana (1-7) y muestra su nombre con un switch.
        var diaSemana = 5;
        switch (diaSemana){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Día inexistente");
        }
        // 7. Simula un sistema de notas: muestra "Sobresaliente". "Aprobado" o "Suspendido" según la nota de 0 a 100.
        var nota = 91;
        if (nota >= 90 & nota <= 100){
            System.out.println("Sobresaliente");
        } else if ( nota >= 70 & nota <= 100 ) {
            System.out.println("Aprobado");
        } else if (nota >= 0 & nota <= 100){
            System.out.println("Suspendido");
        } else {
            System.out.println("Calificación no válida.");
        }
        // 8. Escribe un programa que determine si puedes entrar al cine: debes tener al menos 15 años o venir acompañado.
        var acompañado = false;
        if (acompañado || edad >= 15){
            System.out.println("Puedes entrar al cine.");
        } else {
            System.out.println("No puedes entrar al cine.");
        }
        // 9. Crea un programa que diga si una letra es vocal o consonante.
        char letra = 'i';
        switch (letra){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("La letra: " + letra + ", es vocal.");
                break;
            default:
                System.out.println("La letra: " + letra + ", es consonante.");
        }
        // 10. Usa tres variables a, b, c y muestra cuál es mayor de las tres.
        var a = 5;
        var b = 7;
        var c = 24;
        if (a > b & a > c){
            System.out.println("La variable 'a' es mayor que 'b' y 'c'.");
        } else if (b > a & b > c){
            System.out.println("La variable 'b' es mayor que 'a' y 'c'.");
        } else {
            System.out.println("La variable 'c' es mayor que 'a' y 'b'.");
        }
    }
}