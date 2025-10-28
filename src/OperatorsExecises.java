public class OperatorsExecises {
    public static void main(String[] args) {
        // 1. Crea una variable con el resultado de cada operación aritmética.
        var suma = 7 + 4;
        System.out.println("suma: " + suma);

        var resta = 7 - 4;
        System.out.println("resta: " + resta);

        var mult = 7 * 4;
        System.out.println("multiplicación: " + mult);

        var div = 7 / 4;
        System.out.println("división: " + div);

        var potencia = Math.pow(7, 2);
        System.out.println("potencia: " + potencia);

        var modulo = 7 % 4;
        System.out.println("módulo: " + modulo);

        // 2. Crea una variable para cada tipo de operación de asignación.
        System.out.println("Opeadores de asignación (number = 1)");
        var number = 1;
        number += 1;
        System.out.println("number += 1: " + number);

        number -= 1;
        System.out.println("number -= 1: " + number);

        number *= 2;
        System.out.println("number *= 2: " + number);

        number /= 2;
        System.out.println("number /= 2: " + number);

        number %= 1;
        System.out.println("number %= 1: " + number);

        // 3. Imprime 3 comparaciones verdaderas con diferentes operadores de comparación.
        int num = 14;
        System.out.println("Comparaciones verdaderas");
        System.out.println(num == 14);
        System.out.println(7 != 6);
        System.out.println(num > 2);

        // 4. Imprime 3 comparaciones falsas con diferentes operadores de comparación.
        System.out.println("Comparaciones falsas");
        System.out.println(num < 12);
        System.out.println(num <= 6);
        System.out.println(num >= 15);

        // 5. Utiliza el operador lógico AND. (All true)
        System.out.println("Operador lógico AND");
        System.out.println(num == 14 & num > 2);
        System.out.println(num >= 14 & num < 99 & num >= 14.0);
        System.out.println(num <= 18 & num != 2);

        // 6. Utiliza el operador lógico OR. (All false)
        System.out.println("Operador lógico OR");
        System.out.println(num != 14 || num > 18);
        System.out.println(num < 14 || num != 14 || num >= 22);
        System.out.println(num == 12 || num >= 15);

        // 7. Combina ambos operadores lógicos.
        System.out.println("Operadores lógicos combinados");
        System.out.println(num != 14 || num > 18 & num > 2 || num != 14);
        System.out.println(num < 14 || num != 14 || num >= 22 & num == 14 || num <= 2);
        System.out.println(num == 12 || num >= 14 & num <= 18 || num != 12);
        System.out.println(num <= 48 & num != 15 & num > 2 || num < 14);
        System.out.println(num == 14 & num != 15 & num < 4 || num <= 10);

        // 8. Añade alguna negación.
        System.out.println("Negaciones");
        System.out.println(!(num == 14) || num != 14 || num >= 22 & num == 14 || num <= 2);
        System.out.println(!(num < 14) || num != 14 || num >= 22 & num == 14 || num <= 2);
        System.out.println(num == 14 & num != 15 & num < 4 || !(num <= 10));
        System.out.println(num <= 48 & !(num != 15) & num > 2 || num < 14);

        // 9. Imprimer 3 ejemplos de uso de operadores unarios.
        System.out.println("Operadores unarios (num = 14)");
        System.out.println("num++:   (14)");
        System.out.println(num++);
        System.out.println("++num:   (16)");
        System.out.println(++num);
        System.out.println("num--:    (16 )");
        System.out.println(num--);
        System.out.println("--num      (14)");
        System.out.println(--num);

        // 10. Combina operadores aritméticos, de comparación y lógicos.
        System.out.println("Comparadores aritméticos, de comparación y lógicos combinados");
        System.out.println((15 + 15) == 30 & !(num >= 14) || !(num != 12));
        System.out.println((20 * 2 / 4) != 12 || num > 2 & (15 != 2));
        System.out.println((22 / 2 + 18) > 20 & num != 22 || (18 * 2 / 5) >= (num +  14));
    }
}
