package ejercicio1ud5ed;

/**
 * Interfaz que define el comportamiento básico de un animal dentro del ejercicio.
 * <p>
 * Cualquier clase que implemente esta interfaz debe proporcionar:
 * </p>
 * <ul>
 *   <li>Un nombre identificativo.</li>
 *   <li>Un sonido característico.</li>
 * </ul>
 *
 * @author violi
 * @version 1.0
 * @since 1.0
 * @see Perro
 * @see Gato
 */
public interface Animal {

    /**
     * Devuelve el nombre del animal.
     *
     * @return nombre del animal.
     */
    String getNombre();

    /**
     * Devuelve el sonido que hace el animal.
     *
     * @return sonido del animal (por ejemplo, {@code "Guau guau"} o {@code "Miau"}).
     */
    String hacerSonido();
}
