import java.util.Scanner;

public class ConteoNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Cuantos numeros deseas ingresar? ");
        int cantidad = entrada.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
        } else {
            int positivos = 0;
            int negativos = 0;
            int ceros = 0;

            for (int i = 1; i <= cantidad; i++) {
                System.out.print("Ingresa el numero " + i + ": ");
                double numero = entrada.nextDouble();

                if (numero > 0) {
                    positivos++;
                } else if (numero < 0) {
                    negativos++;
                } else {
                    ceros++;
                }
            }

            System.out.println("Numeros mayores que 0: " + positivos);
            System.out.println("Numeros menores que 0: " + negativos);
            System.out.println("Numeros iguales a 0: " + ceros);
        }

        entrada.close();
    }
}
