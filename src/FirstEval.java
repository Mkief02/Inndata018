import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FirstEval {

    public static class ListaVaciaException extends Exception {
        public ListaVaciaException(String mensaje) {
            super(mensaje);
        }
    }

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            List<Integer> numeros = new ArrayList<>();
            int counter = 10;

            System.out.println("Ingresa diez números enteros: ");

            for (int i = 0; i < 10; ) {
                System.out.println((counter > 1) ? counter + " números restantes: " : counter + " número restante: ");
                String token = s.next();
                try {
                    int num = Integer.parseInt(token); 
                    numeros.add(num);
                    counter--;
                    i++;
                } catch (NumberFormatException e) {
                    System.out.println("🚨 Error: '" + token + "' no es un entero válido dentro del rango de números enteros permitido en Java. Inténtalo de nuevo.");
                }
            }

            System.out.println("La lista inicial de números es: " + numeros);

            List<Integer> primerFiltro = numeros.stream().filter(num -> num > 10).collect(Collectors.toList());

            try {
                if (primerFiltro.isEmpty()) {
                    throw new ListaVaciaException("¡Ningún número ingresado fue mayor a 10!");
                }
            } catch (ListaVaciaException e) {
                System.out.println("AVISO: " + e.getMessage());
                System.out.println("No hay elementos sobre los cuales continuar el procesamiento. Finalizando el programa.");
                return;
            }

            System.out.println("Los números de tu lista mayores a diez son: " + primerFiltro);

            List<Integer> segundoFiltro;
            try {
                segundoFiltro = primerFiltro.stream().map(n -> Math.multiplyExact(n, 2)).collect(Collectors.toList());
            } catch (ArithmeticException e) {
                System.out.println("ERROR: Overflow al duplicar un valor dentro del stream. Un número es demasiado grande para multiplicarse por 2 como int.");
                System.out.println("Valor problemático en la lista original: revisa los datos de entrada. Finalizando programa.");
                return;
            }

            System.out.println("El doble de cada número en tu lista filtrada es: " + segundoFiltro);

            try {
                Optional<Integer> tercerFiltro = segundoFiltro.stream().reduce((a, b) -> Math.addExact(a, b));
                System.out.println("La suma de todos los elementos de la última lista mostrada es: " + tercerFiltro);
            } catch (ArithmeticException e) {
                System.out.println("ERROR: Overflow al sumar los elementos dentro del stream. La suma excede el rango de int.");
                System.out.println("No es posible representar el resultado como un int. Finalizando programa.");
                return;
            }
        }
    }
}
