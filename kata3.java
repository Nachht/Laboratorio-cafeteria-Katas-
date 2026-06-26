import java.util.Scanner;

public class kata3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double precio = 0;
        double subtotal = 0;
        double iva;
        double descuento = 0;
        double total;

        while(true){
        
            System.out.println("Ingrese el precio del productos (Ingrese 0 para terminar): ");
            precio = scanner.nextDouble();

            //Usuario ingresa 0 para finalizar el while
            if (precio == 0) {
                break;
            }

            subtotal = subtotal + precio;
        }

        // Sacamos el IVA y lo sumamos al total
        iva = subtotal * 0.19;
        total = subtotal + iva;

        //Depende del total se aplica descuento
        if (total > 50000) {
            descuento = total * 0.10;
            total = total - descuento;
        }

        System.out.println();
        System.out.println("Subtotal: $" + (int) subtotal);
        System.out.println("IVA (19%): $" + (int) iva);

        if (descuento > 0){
            System.out.println("Descuento: $" + (int) descuento);
        }

        System.out.println("Total $" + (int) total);

        scanner.close();
    }
}
