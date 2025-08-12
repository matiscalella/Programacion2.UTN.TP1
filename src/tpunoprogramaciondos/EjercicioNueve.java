
package tpunoprogramaciondos;

import java.util.Scanner;

public class EjercicioNueve {
    /*
    El código presentaba un error en la línea donde se llamaba al método “scanner.nextInt()” ya que el programa 
    esperaba el ingreso de un numero entero para asignárselo a una variable declarada de tipo String. 
    Esto daba un error de compatibilidad en los tipos de datos. Para solucionar el codigo, copie el codigo del ejercicio 
    en NetBeans y modifique la línea de codigo para que llame al método “scanner.nextLine()” y que el programa reciba 
    por teclado el nombre del usuario.
    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine(); // Linea corregida, se reemplazo scanner.nextInt(); por scanner.nextLine();
        System.out.println("Hola, " + nombre);
    }
}
