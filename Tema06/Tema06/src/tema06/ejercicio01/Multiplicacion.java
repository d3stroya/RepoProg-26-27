package tema06.ejercicio01;

/**
 *
 * @author d3stroya
 */
public class Multiplicacion extends Calculadora {
    // ATRIBUTOS
    private int multiplicador;


    // CONSTRUCTORES
    public Multiplicacion() {
        super();
        this.multiplicador = 0;
    }

    public Multiplicacion(int multiplicador, int numero) {
        super(numero);
        this.multiplicador = multiplicador;
    }

    // GETTERS Y SETTERS
    public int getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(int multiplicador) {
        this.multiplicador = multiplicador;
    }


    // MÉTODOS
    @Override
    public void realizarOperacion() {
        System.out.println("La multiplicación de " + super.getNumero() + " y " + this.multiplicador + " es: " +
                getNumero() * this.multiplicador);
    }
    


    // TO STRING
    @Override
    public String toString() {
        return super.toString() + " y el multiplicador es " + multiplicador;
    }


}
