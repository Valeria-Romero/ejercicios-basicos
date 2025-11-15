package clases;

public class Algoritmos {

    // Método estático que determina si un número es par
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // Método estático que determina si un número es primo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean esPrimo1(int numero) {
        // Los números menores o iguales a 1 no son primos
        if (numero <= 1) {
            return false;
        }

        // Recorremos desde 2 hasta la mitad del número
        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                return false; // Si tiene un divisor, no es primo
            }
        }

        return true; // Si no tuvo divisores, es primo
    }

    // Método estático que devuelve un String en reversa
    public static String stringEnReversa(String texto) {
        String reversa = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            reversa += texto.charAt(i);
        }
        return reversa;
    }

    // Método estático que determina si un String es palíndromo
    public static boolean esPalindromo(String texto) {
        String textoLimpio = texto.replaceAll("\\s+", "").toLowerCase();
        String reverso = stringEnReversa(textoLimpio);
        return textoLimpio.equals(reverso);
    }

    // Método estático que imprime la secuencia FizzBuzz
    public static void secuenciaFizzBuzz(int limite) {
        for (int i = 1; i <= limite; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // salto de línea final
    }
}
