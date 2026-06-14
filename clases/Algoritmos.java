package clases;

public class Algoritmos{
    // Numero Par
    public static boolean esPar(int numero){
        return numero % 2 == 0;

    }

    // Metodo para verificar si es un numero primo
    public static boolean esPrimo(int numero){
        if (numero < 2) {
            return false;
        }
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // String invertido

    public static String stringenReversa(String texto){
        String textoReversa = "";
        for(int i = texto.length() - 1; i >= 0; i--) {
            textoReversa += texto.charAt(i);
        }
        return textoReversa;
    }

    // String es palindromo

    public static boolean esPalindromo(String texto){
        String textoenReversa = stringenReversa(texto);
        return texto.equalsIgnoreCase(textoenReversa);
    }
    // Secuenca FizzBuzz
    public static void secuenciaFizzBuzz(int numero){
        for(int i=1; i<= numero; i++){
            if(i % 3 == 0 && i % 5 == 0){
                System.out.print("FizzBuzz ");
            } else if (i % 3 == 0){
                System.out.print("Fizz ");
            } else if(i % 5 == 0){
                System.out.print("Buzz ");
            } else {
                System.out.print(i + " ");
            }
            }
            System.out.println();
            }
        }
    


