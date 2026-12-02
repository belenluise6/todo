package abc;

import java.util.Scanner;

public class Familia {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        int anioActual = 2026;

	        System.out.println("Primer padre:");
	        System.out.print("Primer nombre: ");
	        String p1Nom1 = teclado.next();
	        System.out.print("Segundo nombre: ");
	        String p1Nom2 = teclado.next();
	        System.out.print("Primer apellido: ");
	        String p1Apellido = teclado.next();
	        System.out.print("Año de nacimiento: ");
	        int p1Anio = teclado.nextInt();

	        System.out.println("\nSegundo padre:");
	        System.out.print("Primer nombre: ");
	        String p2Nom1 = teclado.next();
	        System.out.print("Segundo nombre: ");
	        String p2Nom2 = teclado.next();
	        System.out.print("Primer apellido: ");
	        String p2Apellido = teclado.next();
	        System.out.print("Año de nacimiento: ");
	        int p2Anio = teclado.nextInt();

	        // PRIMER HIJO
	        System.out.println("\nPrimer hijo:");
	        System.out.print("Primer nombre: ");
	        String h1Nom1 = teclado.next();
	        System.out.print("Segundo nombre: ");
	        String h1Nom2 = teclado.next();
	        System.out.print("Primer apellido: ");
	        String h1Apellido = teclado.next();
	        System.out.print("Año de nacimiento: ");
	        int h1Anio = teclado.nextInt();

	     
	        System.out.println("\nSegundo hijo:");
	        System.out.print("Primer nombre: ");
	        String h2Nom1 = teclado.next();
	        System.out.print("Segundo nombre: ");
	        String h2Nom2 = teclado.next();
	        System.out.print("Primer apellido: ");
	        String h2Apellido = teclado.next();
	        System.out.print("Año de nacimiento: ");
	        int h2Anio = teclado.nextInt();

	        
	        System.out.println("\nEl nombre completo del primer padre es " + p1Nom1 + " " + p1Nom2 + " " + p1Apellido + " y tiene " + (anioActual - p1Anio) + " años");
	        System.out.println("El nombre completo del segundo padre es " + p2Nom1 + " " + p2Nom2 + " " + p2Apellido + " y tiene " + (anioActual - p2Anio) + " años");
	        System.out.println("El nombre completo del primer hijo es " + h1Nom1 + " " + h1Nom2 + " " + h1Apellido + " y tiene " + (anioActual - h1Anio) + " años");
	        System.out.println("El nombre completo del segundo hijo es " + h2Nom1 + " " + h2Nom2 + " " + h2Apellido + " y tiene " + (anioActual - h2Anio) + " años");

	        teclado.close();
	    }
	}
