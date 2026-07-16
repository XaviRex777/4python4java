import java.util.Scanner;

public class CalculadoraNumeroPrimo{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        boolean esPrimo = true;

        if (numero <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i < numero; i=i+1) {

                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }

            }

        }

        if (esPrimo) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }

        sc.close();
    }
}