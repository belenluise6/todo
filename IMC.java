package abc;

import java.util.Scanner;

public class IMC {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.print("Ingresa tu peso en kg: ");
	        double peso = teclado.nextDouble();

	        System.out.print("Ingresa tu estatura en metros: ");
	        double altura = teclado.nextDouble();

	        double imc = peso / (altura * altura);

	        System.out.println("Tu IMC es: " + imc);
	    }
	}



