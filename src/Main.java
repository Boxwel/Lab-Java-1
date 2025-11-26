import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- 1. VARIABLES ---");

        //! Declarando la variable
        int edad;

        //! Asignar valor a la variable
        edad = 60;

        //! 2x1 Declarar y asignar al tiempo
        int temperatura = 30;

        temperatura = 40;

        System.out.println("La ead es:" + edad);
        System.out.println("La temp es:" + temperatura);

        int numLearners = 100;

        //! Error
        //int x;
        //System.out.println(x);

        System.out.println("--- 1. TIPOS DE ENTEROS ---");

        byte miByte = 127;
        short miShort = 32000;
        int miNumero = 100000;
        long poblacionMundial = 80000000000L;

        System.out.println("Byte: "+ miByte);
        System.out.println("Short: "+ miShort);
        System.out.println("Int: "+ miNumero);

        System.out.println("--- 1. MAS DATOS PRIMITIVOS ---");

        double numDouble = 0.123456789123345;
        float numFlotante = 0.12345678912334F;

        System.out.println("numDouble = " + numDouble);
        System.out.println("numFlotante = " + numFlotante);

        //! Decimales
        float altura = 1.65f;
        double precio = 9.99;

        //! Booleanos
        boolean esTrue = true;
        boolean esFalse = false;

        //! Caracteres
        char letra = 'A';
        char simbolo = '@';

        System.out.println("--- 1. Casting Conversion de datos ---");

        //! Casting implicito
        int numEntero = 100;
        double nuevoDouble = numEntero;
        System.out.println("Casteo implicito = " + nuevoDouble);

        //! Casting eplicito
        double notaFinal = 3.5;
        int notaEntera = (int) notaFinal;
        System.out.println("Nota entera = " + notaEntera);

        var miNuevoNum = 10;
        var miNombre = "Papito";

        System.out.println("--- 1. OPERADORES ARITMETICOS ---");

        int num1 = 10;
        int num2 = 3;

        System.out.println("Suma = "+ (num1 + num2));
        System.out.println("Resta = "+ (num1 - num2));
        System.out.println("Div = "+ (num1 / num2));
        System.out.println("Div correcta = "+ ((double) num1 / num2));
        System.out.println("Multiplicacion = "+ (num1 * num2));

        num1++;
        System.out.println("Incremento = " + num1);
        num1--;
        System.out.println("Decremento = " + num1);

        System.out.println("--- 1. OPERADORES COMPARACION ---");

        int num3 = 5;
        int num4 = 10;

        boolean esMayor = num3 > num4;
        boolean iguales = num3 == num4;
        boolean diferentes = num3 != num4;

        int num5 = 200;

        System.out.println(num5 += 10);
        System.out.println(num5 -= 10);
        System.out.println(num5 *= 10);
        System.out.println(num5 /= 10);
        System.out.println(num5 %= 10);

        System.out.println("--- 1. INTERACCION ---");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Dime tu edad = ");
        int edad2 = scanner.nextInt();

        //! Limpiar el buffer
        scanner.nextLine();

        System.out.println("Dime tu nombre = ");
        String nombre = scanner.nextLine();

        System.out.println("Hola: " + nombre);

        scanner.close();
    }
}