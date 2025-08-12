package tpunoprogramaciondos;

import java.util.Scanner;

public class EjercicioOcho {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int num1 = Integer.parseInt(input.nextLine());
        System.out.print("Ingrese otro numero: ");
        int num2 = Integer.parseInt(input.nextLine());
        System.out.println(num1 + " / " + num2 + " = " + num1/num2);
        
        /*
        Mismo codigo utilizando double
        
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        double num1 = Integer.parseDouble(input.nextLine());
        System.out.print("Ingrese otro numero: ");
        double num2 = Integer.parseDouble(input.nextLine());
        System.out.println(num1 + " / " + num2 + " = " + num1/num2);
        
        */
    }
}
