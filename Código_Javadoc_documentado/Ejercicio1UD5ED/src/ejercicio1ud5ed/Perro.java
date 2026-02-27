package ejercicio1ud5ed;

/**
 * Implementación de {@link Animal} que representa un perro.
 * <p>
 * Un perro tiene un {@link #nombre} y un estado {@link #enfadado}. En este ejercicio,
 * se considera que el perro "ladra" cuando está enfadado.
 * </p>
 *
 * @author violi
 * @version 1.0
 * @since 1.0
 * @see Animal
 */
public class Perro implements Animal {

    /**
     * Nombre del perro.
     */
    private String nombre;

    /**
     * Indica si el perro está enfadado.
     */
    private boolean enfadado;

    /**
     * Talla del perro.
     *
     * @deprecated Este atributo no se utiliza en el ejercicio y se mantuvo solo a modo de ejemplo.
     *             En versiones futuras puede eliminarse.
     * @see #getTalla()
     * @see #setTalla(String)
     */
    @Deprecated
    private String talla;

    /**
     * Crea un nuevo perro con el nombre indicado.
     *
     * @param nombre nombre del perro.
     */
    public Perro(String nombre) {
        this.nombre = nombre;
        this.enfadado = false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getNombre() {
        return nombre;
    }

    /**
     * Indica si el perro está enfadado.
     *
     * @return {@code true} si está enfadado; {@code false} en caso contrario.
     * @see #setEnfadado(boolean)
     */
    public boolean isEnfadado() {
        return enfadado;
    }

    /**
     * Cambia el estado de enfado del perro.
     *
     * @param enfadado {@code true} para marcar al perro como enfadado; {@code false} en caso contrario.
     * @see #isEnfadado()
     */
    public void setEnfadado(boolean enfadado) {
        this.enfadado = enfadado;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String hacerSonido() {
        return "Guau guau";
    }

    /**
     * Indica si el perro está ladrando.
     * <p>
     * En este ejercicio, se interpreta que el perro ladra cuando está {@link #enfadado}.
     * </p>
     *
     * @return {@code true} si está ladrando; {@code false} en caso contrario.
     * @see #setEnfadado(boolean)
     */
    public boolean isLadrando() {
        return this.enfadado;
    }

   
    @Deprecated
    public String getTalla() {
        return this.talla;
    }

    /**
     * Establece una nueva talla para el perro.
     *
     * @param nuevaTalla nueva talla del perro.
     * @deprecated Método no usado en el ejercicio. Puede eliminarse en versiones futuras.
     */
    @Deprecated
    public void setTalla(String nuevaTalla) {
        this.talla = nuevaTalla;
    }
}
