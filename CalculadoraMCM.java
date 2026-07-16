import java.util.Scanner;

public class CalculadoraMCM{

    // Función para calcular el MCD-algoritmo de Euclides
    public static int calcularMCD(int a, int b) {
        while (b != 0) {
            int residuo = a % b;
            a = b;
            b = residuo;
        }
        return a;
    }

    // Función para calcular el MCM
    public static int calcularMCM(int a, int b) {
        return (a * b) / calcularMCD(a, b);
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

        int mcm = numero;

        while (true) {

            System.out.print("Ingrese otro número (negativo para terminar): ");
            numero = sc.nextInt();

            if (numero < 0) {
                break;
            }

            mcm = calcularMCM(mcm, numero);
        }

        System.out.println("El MCM de todos los números ingresados es: " + mcm);

        sc.close();
    }
}