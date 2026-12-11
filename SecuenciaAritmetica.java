import java.util.Scanner;

public class SecuenciaAritmetica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa el primer numero: ");
        int primero = entrada.nextInt();
        System.out.print("Ingresa la diferencia (mayor que 0): ");
        int diferencia = entrada.nextInt();
        System.out.print("Ingresa el numero maximo: ");
        int maximo = entrada.nextInt();

        if (diferencia <= 0) {
            System.out.println("La diferencia debe ser mayor que cero.");
        } else if (primero > maximo) {
            System.out.println("El primer numero supera el maximo; no hay terminos que mostrar.");
        } else {
            int termino = primero;
            System.out.println("Secuencia aritmetica:");
            do {
                System.out.print(termino + " ");
                if (termino > Integer.MAX_VALUE - diferencia) {
                    break;
                }
                termino += diferencia;
            } while (termino <= maximo);
            System.out.println();
        }

        entrada.close();
    }
}
