import java.util.Scanner;

public class kata7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        double totalCompra = 0.0;
        char respuesta;

        do {
            System.out.println("Ingrese el precio del producto : ");
            int precio = sc.nextInt();

            System.out.println("Ingrese la cantidad de productos : ");
            int cantidad = sc.nextInt();

            double descuento = 0.0;

            if (cantidad <= 2) {
                descuento = 0.0;
            } else if (cantidad >= 3 && cantidad <= 5) {
                descuento = 0.5;
            } else if (cantidad >= 6 && cantidad <= 10) {
                descuento = 0.10;
            } else {
                descuento = 0.15;
            }

            double subtotal = precio * cantidad;
            double cantidaDescuento = subtotal * descuento;
            double precioConDescuento = subtotal - cantidaDescuento;
            double iva = precioConDescuento * 0.19;
            double totalPagar = precioConDescuento + iva;

            // Acumular en el total general
            totalCompra += totalPagar;

            System.out.println("______________ticket____________");
            System.out.println(" ");
            System.out.println("Subtotal: " + (int) subtotal);
            System.out.println("Descuento (" + (int) (descuento * 100) + "%): $ " + (int) cantidaDescuento);
            System.out.println(" Iva 19% :" + (int) iva);
            System.out.println(" Total: " + (int) totalPagar);

            System.out.println(" ¿Agregar otro producto? (S/N): ");

            respuesta = sc.next().toUpperCase().charAt(0);
            System.out.println();

        }while(respuesta=='S');System.out.println("Total de la compra: $"+(int)totalCompra);

        sc.close();
    }
}


