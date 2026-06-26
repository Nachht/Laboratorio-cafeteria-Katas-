
import java.util.Scanner;

public class kata4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el día 1-Lunes, 7-Domingo: ");
        int dia = scanner.nextInt();

        System.out.println("Ingresa la hora (0-23): ");
        int hora = scanner.nextInt();

        switch (dia) {
            case 1:
            case 2:
            case 3:
            case 4: // lunes a viernes
                if (hora >= 6 && hora < 20) {
                    System.out.println("La cafetería está abierta.");
                } else {
                    System.out.println("Cerrada (Horario L-V: 6:00 AM - 8:00 PM)");
                }
                break;
            case 6: // sabado
                if (hora >= 7 && hora < 14) {
                    System.out.println("La cafetería está abierta.");
                    System.out.println("Horario de sábado: 7:00 AM - 2:00 PM");
                } else {
                    System.out.println("Cerrada (Horario de sábado: 7:00 AM - 2:00 PM)");
                }
                break;
            case 7: // domingo
                System.out.println("Cerrada (Domingos cerrado)");

            default:
                System.out.println("Día no válido.");
                break;
        }
        scanner.close();

    }
}
