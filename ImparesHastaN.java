import java.util.Scanner;

public class ImparesHastaN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa un numero entero positivo: ");
        int limite = entrada.nextInt();

        if (limite < 1) {
            System.out.println("El numero debe ser positivo.");
        } else {
            long numero = 1;
            System.out.println("Numeros impares desde 1 hasta " + limite + ":");
            do {
                System.out.print(numero + " ");
                numero += 2;
            } while (numero <= limite);
            System.out.println();
        }
        entrada.close();
    }
}
