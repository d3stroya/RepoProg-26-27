package tema06.ejercicio01;

/**
 *
 * @author d3stroya
 */
public class Potencia extends Calculadora {
    // ATRIBUTOS
    private int exponente;

    // CONSTRUCTORES
    public Potencia() {
        super();
        this.exponente = 0;
    }

    public Potencia(int exponente, int numero) {
        super(numero);
        this.exponente = exponente;
    }

    // GETTERS Y SETTERS
    public int getExponente() {
        return exponente;
    }

    public void setExponente(int exponente) {
        this.exponente = exponente;
    }


    // MÉTODOS
    @Override
    public void realizarOperacion() {
        System.out.println("La potencia de " + super.getNumero() + " elevado a " + this.exponente + " es: " +
                Math.pow(getNumero(), exponente));
    }    

    // TO STRING
    @Override
    public String toString() {
        return super.toString() + " y el exponente  es " + exponente;
    }


}
