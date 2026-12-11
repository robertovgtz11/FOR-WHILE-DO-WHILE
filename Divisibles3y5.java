public class Divisibles3y5 {
    public static void main(String[] args) {
        System.out.println("Numeros entre 1 y 100 divisibles entre 3 y 5:");
        for (int numero = 1; numero <= 100; numero++) {
            if (numero % 3 == 0 && numero % 5 == 0) {
                System.out.print(numero + " ");
            }
        }
        System.out.println();
    }
}
