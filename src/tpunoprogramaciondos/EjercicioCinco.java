package tpunoprogramaciondos;

import java.util.Scanner;

public class EjercicioCinco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2, suma, resta, multi, division;
        System.out.print("Hola, ingresa un numero entero: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.print("Ahora, ingresa otro numero entero: ");
        num2 = Integer.parseInt(input.nextLine());
        
        suma = num1 + num2;
        resta = num1 - num2;
        multi = num1 * num2;
        division = num1 / num2;
        
        System.out.println("La suma entre " + num1 + " y " + num2 + " es: " + suma);
        System.out.println("La resta entre " + num1 + " y " + num2 + " es: " + resta);
        System.out.println("La multiplicacion entre " + num1 + " y " + num2 + " es: " + multi);
        System.out.println("La division entera entre " + num1 + " y " + num2 + " es: " + division);
    }
}
