import java.util.Scanner;

public class FactorialNumero {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa un numero entero entre 0 y 20: ");
        int numero = entrada.nextInt();

        if (numero < 0 || numero > 20) {
            System.out.println("Error: el numero debe estar entre 0 y 20.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= numero; i++) {
                factorial *= i;
            }
            System.out.println("El factorial de " + numero + " es: " + factorial);
        }

        entrada.close();
    }
}
