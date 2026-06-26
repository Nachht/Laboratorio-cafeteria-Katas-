import java.util.Scanner;

public class kata8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int empleados;
        String nombre;
        int horas;
        int totalHoras = 0;
        int mayores40 = 0;
        int menores20 = 0;

        String listaMayores40 = "";
        double promedio;
        double sueldoTotal;

        //Depende del numero de empleados, se le asigna el valor a empleados para iniciar el bucle for
        System.out.print("Ingrese el número de empleados: ");
        empleados = scanner.nextInt();
        scanner.nextLine();

        //El bucle termina si el valor de empleados es menor a i
        for (int i = 1; i <= empleados; i++) {
            System.out.print("Empleado " + i + ": ");
            nombre = scanner.nextLine();

            //El usuario ingresa las horas trabajadas del empleado y se asigna a la variable horas
            System.out.print("Horas trabajadas: ");
            horas = scanner.nextInt();
            scanner.nextLine();

            totalHoras = totalHoras + horas;

            //Si horas es mayor a 40 se autoincrementa en 1 la variable mayores40
            if (horas > 40){
                mayores40++;

                if (listaMayores40.equals("")){
                    listaMayores40 = nombre;
                } else {
                    listaMayores40 = listaMayores40 + ", " + nombre;
                }
            }

            //Si horas es menor a 20 se autoincrementa en 1 la variable menores20
            if (horas < 20){
                menores20++;
            }
        }

        promedio = (double) totalHoras / empleados;

        sueldoTotal = totalHoras * 12000;

        System.out.println();
        System.out.println("--- Reporte de Turnos ---");
        System.out.println("Total de horas: " + totalHoras);
        System.out.printf("Promedio de horas: %.1f%n", promedio);
        System.out.println("Empleados con mas de 40 horas: " + mayores40 + " (" + listaMayores40 + ")");
        System.out.println("Empleados con menos de 20 horas: " + menores20);
        System.out.printf("Sueldo total: $%.0f%n", sueldoTotal);

        scanner.close();
    }
}
