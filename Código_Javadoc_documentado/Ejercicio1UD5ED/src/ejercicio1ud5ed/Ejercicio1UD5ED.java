package ejercicio1ud5ed;

/**
 * Clase principal del proyecto.
 * <p>
 * En este ejercicio se crean instancias de {@link Perro} y {@link Gato} (que implementan
 * {@link Animal}) y se muestran por consola algunos de sus datos y comportamientos.
 * </p>
 *
 * @author violi
 * @version 1.0
 * @since 1.0
 * @see Animal
 */
public class Ejercicio1UD5ED {

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos (no se utilizan en este ejercicio).
     */
    public static void main(String[] args) {
        // Crear un perro
        Perro perro = new Perro("Fido");
        perro.setEnfadado(true);

        // Crear un gato
        Gato gato = new Gato("Garfield");

        // Mostrar información sobre el perro
        System.out.println("Nombre del perro: " + perro.getNombre());
        System.out.println("Sonido del perro: " + perro.hacerSonido());
        System.out.println("¿Está ladrando? " + perro.isLadrando());

        // Mostrar información sobre el gato
        System.out.println("Nombre del gato: " + gato.getNombre());
        System.out.println("Sonido del gato: " + gato.hacerSonido());
        System.out.println("¿Está ronroneando? " + gato.isRonroneando());
    }

}
