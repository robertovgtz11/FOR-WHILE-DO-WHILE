import java.util.Random;
import java.util.Scanner;

public class AdivinarNumero {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();
        int secreto = aleatorio.nextInt(100) + 1;
        int intento;
        int intentos = 0;

        System.out.println("Adivina el numero entre 1 y 100.");
        do {
            System.out.println("Ingresa tu intento:");
            intento = entrada.nextInt();
            intentos++;

            if (intento < 1 || intento > 100) {
                System.out.println("El numero debe estar entre 1 y 100.");
            } else if (intento < secreto) {
                System.out.println("Demasiado bajo. Intenta otra vez.");
            } else if (intento > secreto) {
                System.out.println("Demasiado alto. Intenta otra vez.");
            } else {
                System.out.println("Correcto! Adivinaste en " + intentos + " intento(s).");
            }
        } while (intento != secreto);

        entrada.close();
    }
}
