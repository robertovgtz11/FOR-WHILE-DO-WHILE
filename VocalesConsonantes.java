import java.util.Scanner;
import java.text.Normalizer;
import java.util.Locale;

public class VocalesConsonantes {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String texto;

        System.out.println("Ingresa una letra por vez. Escribe un espacio y Enter para terminar.");
        do {
            System.out.print("Letra: ");
            texto = entrada.nextLine();

            if (texto.equals(" ")) {
                System.out.println("Programa terminado.");
            } else if (texto.length() == 1 && Character.isLetter(texto.charAt(0))) {
                String letra = Normalizer.normalize(texto.toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                        .replaceAll("\\p{M}", "");
                char caracter = letra.charAt(0);
                if ("aeiou".indexOf(caracter) >= 0) {
                    System.out.println("Es una vocal.");
                } else {
                    System.out.println("Es una consonante.");
                }
            } else {
                System.out.println("Entrada no valida. Ingresa una sola letra o un espacio para salir.");
            }
        } while (!texto.equals(" "));

        entrada.close();
    }
}
