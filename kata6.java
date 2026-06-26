import java.util.Scanner;

public class kata6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int hora;
        int totalClientes = 0;
        int contadorHoras = 0;
        int horaConMasClientes = -1;
        int maximoClientes = -1;

        do {
            System.out.print("Ingresa la hora (0-23, -1 para terminar): ");
            hora = scanner.nextInt();

            if (hora != -1) {
                System.out.print("Ingresa el número de clientes en esa hora: ");
                int clientesHora = scanner.nextInt();

                totalClientes += clientesHora;
                contadorHoras++;

                // Verificamos si esta hora tiene el máximo de clientes hasta ahora
                if (clientesHora > maximoClientes) {
                    maximoClientes = clientesHora;
                    horaConMasClientes = hora;
                }
            }
        } while (hora != -1);

        System.out.println("--- Reporte de Clientes ---");
        System.out.println("Total de clientes: " + totalClientes);

        if (contadorHoras > 0) {
            double promedio = (double) totalClientes / contadorHoras;
            System.out.printf("Promedio por hora: %.2f%n", promedio);
            System.out.println("Hora con más clientes: " + horaConMasClientes + " (" + maximoClientes + " clientes)");
        } else {
            System.out.println("No se ingresaron datos de horas.");
        }

        scanner.close();
    }
}

