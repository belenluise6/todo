package abc;

import java.util.Scanner;

public class NombreYedad {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.println("Ingresa las 6 letras del nombre:");
	        System.out.print("Letra 1: ");
	        char a = teclado.next().toUpperCase().charAt(0);
	        System.out.print("Letra 2: ");
	        char b = teclado.next().toUpperCase().charAt(0);
	        System.out.print("Letra 3: ");
	        char c = teclado.next().toUpperCase().charAt(0);
	        System.out.print("Letra 4: ");
	        char d = teclado.next().toUpperCase().charAt(0);
	        System.out.print("Letra 5: ");
	        char e = teclado.next().toUpperCase().charAt(0);
	        System.out.print("Letra 6: ");
	        char f = teclado.next().toUpperCase().charAt(0);

	        String nombre = "" + a + b + c + d + e + f;

	        System.out.print("Ingresa tu edad: ");
	        int edad = teclado.nextInt();

	        System.out.println("Hola " + nombre + ", tienes " + edad + " años y te quedan " + (65 - edad) + " para jubilarte");
	    }
	}
