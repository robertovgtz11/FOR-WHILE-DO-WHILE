import java.util.Scanner;

public class CuadradosHastaN {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa un numero entero positivo: ");
        int limite = entrada.nextInt();

        if (limite < 1) {
            System.out.println("El numero debe ser positivo.");
        } else {
            long numero = 1;
            System.out.println("Cuadrados desde 1 hasta " + limite + ":");
            do {
                long cuadrado = numero * numero;
                System.out.println(numero + "^2 = " + cuadrado);
                numero++;
            } while (numero <= limite);
        }
        entrada.close();
    }
}
