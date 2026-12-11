package tema06.ejercicio01;

/**
 *
 * @author d3stroya
 */
public class Suma extends Calculadora {
    // ATRIBUTOS
    private int sumando;


    // CONSTRUCTORES    
    public Suma() {
        super();
        this.sumando = 0;
    }
    
    public Suma(int sumando, int numero) {
        super(numero);
        this.sumando = sumando;
    }


    // GETTERS Y SETTERS
    public int getSumando() {
        return sumando;
    }

    public void setSumando(int sumando) {
        this.sumando = sumando;
    }


    // MÉTODOS
    @Override    
    public void realizarOperacion() {
        int resultado = getNumero() + this.sumando;
        System.out.println("La suma de " + super.getNumero() + " y " + this.sumando + " es: " +
                resultado);
    }

    // TO STRING
    @Override
    public String toString() {
        return super.toString() + "y el sumando es " + sumando;
    }



    
}
