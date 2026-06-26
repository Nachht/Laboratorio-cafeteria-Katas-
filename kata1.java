import java.util.Scanner;

public class kata1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el total de la cuenta:");
        double totalCuenta = scanner.nextDouble();

        System.out.print("Ingrese le porcentaje de propina:");
        double porcentaje = scanner.nextDouble();

        // calcular montos
        double propina = totalCuenta * (porcentaje / 100);
        double totalPagar = totalCuenta + propina;

        System.out.println("propina: $" + (int) propina);
        System.out.println("total a pagar: $" + (int) totalPagar);

        // validar alertas de propina
        if (porcentaje > 30) {
            System.out.println("¡Propina generosa!");
        } else if (porcentaje < 5) {
            System.out.println("¡Propina muy baja!");
        }

        scanner.close();

    }
}
