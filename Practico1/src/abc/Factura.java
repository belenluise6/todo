package abc;

import java.util.Scanner;

public class Factura {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.println("Ingresa el precio de los 7 artículos:");

	        System.out.print("Artículo 1: ");
	        double a1 = teclado.nextDouble();
	        System.out.print("Artículo 2: ");
	        double a2 = teclado.nextDouble();
	        System.out.print("Artículo 3: ");
	        double a3 = teclado.nextDouble();
	        System.out.print("Artículo 4: ");
	        double a4 = teclado.nextDouble();
	        System.out.print("Artículo 5: ");
	        double a5 = teclado.nextDouble();
	        System.out.print("Artículo 6: ");
	        double a6 = teclado.nextDouble();
	        System.out.print("Artículo 7: ");
	        double a7 = teclado.nextDouble();

	        double totalSinIVA = a1 + a2 + a3 + a4 + a5 + a6 + a7;
	        double totalConIVA = totalSinIVA * 1.21;

	        System.out.println("El precio final con IVA es: " + totalConIVA);
	    }
	}



