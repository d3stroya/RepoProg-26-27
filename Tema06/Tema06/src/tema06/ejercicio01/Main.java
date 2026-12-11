package tema06.ejercicio01;


/**
 *
 * @author d3stroya
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // No se pueden instanciar objetos de clases abstractas
//        Calculadora calculadora = new Calculadora();

        // Creamos objetos de las subclases
        Suma suma = new Suma(3, 6);
        suma.realizarOperacion();
        
        Multiplicacion multiplicacion = new Multiplicacion(3, 6);
        multiplicacion.realizarOperacion();
        
        Potencia potencia = new Potencia(3, 6);
        potencia.realizarOperacion();
        
        // Aplicamos polimorfimso
        System.out.println("\nPOLIMORFISMO");
        Calculadora calculadora;
        calculadora = new Suma(2, 2);
        calculadora.realizarOperacion();
        
        calculadora = new Multiplicacion(3, 2);
        calculadora.realizarOperacion();
        
        calculadora = new Potencia(2, 3);
        calculadora.realizarOperacion();
    }    

}
