package ejercicio1ud5ed;

/**
 * Implementación de {@link Animal} que representa un gato.
 * <p>
 * Un gato tiene un {@link #nombre} y un estado que indica si está ronroneando.
 * </p>
 *
 * @author violi
 * @version 1.0
 * @since 1.0
 * @see Animal
 */
public class Gato implements Animal {

    /**
     * Nombre del gato.
     */
    private String nombre;

    /**
     * Indica si el gato está ronroneando.
     */
    private boolean ronronea;

    /**
     * Crea un nuevo gato con el nombre indicado.
     *
     * @param nombre nombre del gato.
     */
    public Gato(String nombre) {
        this.nombre = nombre;
        this.ronronea = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el estado de ronroneo del gato.
     *
     * @param ronronea {@code true} si el gato debe ronronear; {@code false} en caso contrario.
     * @see #isRonroneando()
     */
    public void setRonronea(boolean ronronea) {
        this.ronronea = ronronea;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String hacerSonido() {
        return "Miau";
    }

    /**
     * Indica si el gato está ronroneando actualmente.
     *
     * @return {@code true} si está ronroneando; {@code false} si no lo está.
     * @see #setRonronea(boolean)
     */
    public boolean isRonroneando() {
        return this.ronronea;
    }
}
