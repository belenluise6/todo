package abc;

import java.util.Scanner;

public class Cuadrado {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.print("Ingresa el lado del cuadrado: ");
	        double lado = teclado.nextDouble();

	        double area = lado * lado;

	        System.out.println("El área del cuadrado es: " + area);
	    }
}



