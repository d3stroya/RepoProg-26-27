package tema05;


/**
 *
 * @author d3stroya
 */
public class Recursividad {
    /**
     * Método que calcula el factorial
     * de un número pasado por parámetro.
     * 
     * @param num
     * @return el factorial del número.
     */
    public static int factorial(int num) {
        if(num == 0) {
            return 1;
        } else {
            System.out.println(num);
            return num * factorial(num - 1);
        }
    }

    /**
     * Método que suma dos números pasados
     * por parámetro de forma recursiva.
     * 
     * @param num1
     * @param num2
     * @return la suma.
     */
    public static int sumar(int num1, int num2) {
        if(num2 == 0) {
            return num1;
        }
        
        return 1 + sumar(num1, num2 - 1);
    }
    
    /**
     * Método que suma los dígitos de un número.
     * 
     * @param num
     * @return la suma de los dígitos del número.
     */
    public static int sumarDigitos(int num) {
        // Caso base para salir del bucle
        if(num == 0) {
            return 0;
        }
        
        // Separamos el último número y lo sumamos
        return num % 10 + sumarDigitos(num / 10);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int num = 5;
        int resultado = factorial(num);
        System.out.println("El factorial de " + num + " es: " + resultado);
        
        int num1 = 538;
        System.out.println("La suma de los dígitos de " + num1 + " es: " + sumarDigitos(num1));
        
        int num2 = 20;
        System.out.println("La suma de " + num1 + " + " + num2 + " es: " + sumar(num1, num2));
    }    
    

}
