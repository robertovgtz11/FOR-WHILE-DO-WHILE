import java.util.Scanner;

public class ContadorDigitos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa un numero entero: ");
        long numero = entrada.nextLong();

        long temporal = numero;
        int digitos = 0;
        do {
            digitos++;
            temporal /= 10;
        } while (temporal != 0);

        System.out.println("El numero " + numero + " tiene " + digitos + " digito(s).");
        entrada.close();
    }
}
