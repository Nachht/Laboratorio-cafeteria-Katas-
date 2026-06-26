import java.util.Scanner;

public class kata2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Kata 2: Clasificador de Bebidas

        System.out.println("Ingrese la bebida que desea: ");
        String bebida = sc.nextLine();

        System.out.println("Ingrese la Temperatura que desea: ");
        int temperatura = sc.nextInt();

        if (temperatura > 60) {
            System.out.println(bebida + " : Bebida caliente ");
        } else if (temperatura > 30 && temperatura < 60) {
            System.out.println(bebida + " : Bebida Templada ");
        } else {
            System.out.println(bebida + " : Bebida Fria ");
        }

        sc.close();
    }
}