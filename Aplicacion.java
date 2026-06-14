import clases.Algoritmos;
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("¿8 es par? " + Algoritmos.esPar(8));
        System.out.println("¿13 es par? " + Algoritmos.esPar(13));

        System.out.println("¿13 es primo? " +  Algoritmos.esPrimo(13));
        System.out.println("¿10 es primo? " + Algoritmos.esPrimo(10));
        

        System.out.println("Reversa de Ivania: " + Algoritmos.stringenReversa("Ivania"));
        System.out.println("¿Ivania es Palindromo? " + Algoritmos.esPalindromo("Ivania"));
        System.out.println("¿Reconocer es Palindromo? " +Algoritmos.esPalindromo("Reconocer"));
        System.out.println("Secuencia FizzBuzz:");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}