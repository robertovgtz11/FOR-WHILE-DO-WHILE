import java.util.Scanner;
import java.util.Locale;

public class ContarLetraA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = entrada.nextLine().toLowerCase(Locale.ROOT);

        int contador = 0;
        int posicion = 0;
        while (posicion < palabra.length()) {
            if (palabra.charAt(posicion) == 'a') {
                contador++;
            }
            posicion++;
        }

        System.out.println("La letra 'a' aparece " + contador + " veces.");
        entrada.close();
    }
}
