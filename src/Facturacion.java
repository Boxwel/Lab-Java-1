import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args) {

        String producto;
        double precio;
        int cantidad;
        final double impuesto = 0.21;
        double dinero;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa nombre del producto: ");
        producto = scanner.next();
        scanner.nextLine();
        System.out.println("Ingresa precio del producto: ");
        precio = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Ingresa cantidad de productos: ");
        cantidad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingresa cuanto dinero traes: ");
        dinero = scanner.nextDouble();
        scanner.close();
        double subtotal = (precio * cantidad) * (1 + impuesto);
        int totalRedondeado = (int) subtotal;

        boolean puedeComprar = dinero > totalRedondeado;

        System.out.println("\n-----Ticket de Compra-----");
        System.out.println("\nPRODUCTO: "+ producto);
        System.out.println("PRECIO: "+ precio);
        System.out.println("RECIBIDO: "+ dinero);
        System.out.println("TOTAL A PAGAR: "+ totalRedondeado);
        System.out.println("COMPRA APROBADA: "+ puedeComprar);
    }
}
