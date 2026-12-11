import java.util.Scanner;

public class CalculadoraMenu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;
        String continuar;

        do {
            System.out.println("\n--- CALCULADORA ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.print("Elige una opcion: ");
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Ingresa el primer numero: ");
                double a = entrada.nextDouble();
                System.out.print("Ingresa el segundo numero: ");
                double b = entrada.nextDouble();

                switch (opcion) {
                    case 1:
                        System.out.printf("Resultado: %.2f%n", a + b);
                        break;
                    case 2:
                        System.out.printf("Resultado: %.2f%n", a - b);
                        break;
                    case 3:
                        System.out.printf("Resultado: %.2f%n", a * b);
                        break;
                    case 4:
                        if (b == 0) {
                            System.out.println("Error: no se puede dividir entre cero.");
                        } else {
                            System.out.printf("Resultado: %.2f%n", a / b);
                        }
                        break;
                    default:
                        break;
                }
            } else {
                System.out.println("Opcion no valida.");
            }

            System.out.print("Deseas realizar otra operacion? (s/n): ");
            continuar = entrada.next();
        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("Gracias por usar la calculadora.");
        entrada.close();
    }
}
