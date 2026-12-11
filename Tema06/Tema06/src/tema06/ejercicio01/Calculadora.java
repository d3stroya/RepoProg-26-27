package tema06.ejercicio01;

/**
 *
 * @author d3stroya
 */
public abstract class Calculadora {
    // ATRIBUTOS
    private int numero;

    // CONSTRUCTORES
    public Calculadora() {
        this.numero = 0;
    }
    
    public Calculadora(int numero) {
        this.numero = numero;
    }

    // GETTERS Y SETTERS
    public int getNumero() {
        return numero;
    }
    
    public void setNumero(int numero) {
        this.numero = numero;
    }

    // MÉTODOS
    public abstract void realizarOperacion();


    // TO STRING
    @Override
    public String toString() {
        return "El número es " + numero;
    }
}
