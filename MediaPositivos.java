import java.util.Scanner;

public class MediaPositivos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double suma = 0;
        int cantidad = 0;
        double numero;

        System.out.println("Ingresa numeros positivos. Un numero negativo termina el programa.");
        do {
            System.out.print("Numero: ");
            numero = entrada.nextDouble();

            if (numero > 0) {
                suma += numero;
                cantidad++;
            } else if (numero == 0) {
                System.out.println("El cero no se cuenta como numero positivo.");
            }
        } while (numero >= 0);

        if (cantidad > 0) {
            System.out.printf("La media de los %d numeros positivos es: %.2f%n", cantidad, suma / cantidad);
        } else {
            System.out.println("No se ingresaron numeros positivos; no se puede calcular la media.");
        }

        entrada.close();
    }
}
