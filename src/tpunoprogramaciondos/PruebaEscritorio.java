package tpunoprogramaciondos;


public class PruebaEscritorio {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        int resultado = a / b;
        System.out.println("Resultado: " + resultado);
        /**
        El valor de la variable resultado al finalizar la ejecución del código es 2, 
        ya que la división entre dos números almacenados en una variable de tipo entero es otro entero. 
        La variable resultado utiliza una operación de división entera para almacenar un valor, descartando 
        la parte decimal. Si los valores almacenados en las variables a y b fuesen de tipo double (decimales), 
        entonces el resultado de la división seria 2.5 (ya que ahí si se almacena el resultado completo.
         */
    }
}
