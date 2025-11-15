import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {

        // Prueba de esPar()
        int numero1 = 8;
        int numero2 = 7;
        System.out.println("¿" + numero1 + " es par? " + Algoritmos.esPar(numero1));
        System.out.println("¿" + numero2 + " es par? " + Algoritmos.esPar(numero2));
        System.out.println();

        // Prueba de esPrimo()
        int numero3 = 11;
        int numero4 = 12;
        System.out.println("¿" + numero3 + " es primo? " + Algoritmos.esPrimo(numero3));
        System.out.println("¿" + numero4 + " es primo? " + Algoritmos.esPrimo(numero4));
        System.out.println();

        // Prueba de stringEnReversa()
        String texto = "Hola Mundo";
        System.out.println("Texto original: " + texto);
        System.out.println("Texto en reversa: " + Algoritmos.stringEnReversa(texto));
        System.out.println();

        // Prueba de esPalindromo()
        String palabra1 = "reconocer";
        String palabra2 = "Java";
        System.out.println("¿\"" + palabra1 + "\" es palíndromo? " + Algoritmos.esPalindromo(palabra1));
        System.out.println("¿\"" + palabra2 + "\" es palíndromo? " + Algoritmos.esPalindromo(palabra2));
        System.out.println();

        // Prueba de secuenciaFizzBuzz()
        System.out.println("Secuencia FizzBuzz hasta 15:");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
