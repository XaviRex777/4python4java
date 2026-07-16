import java.util.Scanner;

public class CalculadoraInteres{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double monto, interes, total;
        int meses;

        System.out.print("Ingrese el monto del préstamo: ");
        monto = sc.nextDouble();

        System.out.print("Ingrese el número de meses: ");
        meses = sc.nextInt();

        System.out.print("Ingrese el interés mensual (%): ");
        interes = sc.nextDouble();

        // Convertir porcentaje a decimal
        interes = interes / 100;

        total = monto + (monto * interes * meses);

        System.out.println("El valor total a pagar es: " + total);

        sc.close();
    }
}