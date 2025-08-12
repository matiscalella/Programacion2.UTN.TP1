package tpunoprogramaciondos;

import java.util.Scanner;

public class EjercicioCuatro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Hola, ingresa tu nombre: ");
        String nombre = input.nextLine();
        System.out.print("Ingresa tu edad (solo numeros): ");
        int edad = Integer.parseInt(input.nextLine());
        System.out.println("Tu nombre es: " + nombre);
        System.out.println("Y tenes " + edad + " años.");
    }
}
