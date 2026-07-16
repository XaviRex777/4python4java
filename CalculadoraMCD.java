import java.util.Scanner;

public class CalculadoraMCD {

    // Función para calcular el MCD de dos números-algoritmo de Euclides
    public static int calcularMCD(int a, int b) {
        while (b != 0) {
            int residuo = a % b;
            a = b;
            b = residuo;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        // Verificar si el primer número es negativo
        if (numero < 0) {
            System.out.println("No se ingresaron números positivos.");
            return;
        }

        int mcd = numero;

        while (true) {

            System.out.print("Ingrese otro número (negativo para terminar): ");
            numero = sc.nextInt();

            if (numero < 0) {
                break;
            }

            mcd = calcularMCD(mcd, numero);
        }

        System.out.println("El MCD de todos los números ingresados es: " + mcd);

        sc.close();
    }
}